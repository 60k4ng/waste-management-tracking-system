/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.wastemanagementtrackingsystem;

import com.mycompany.wastemanagementtrackingsystem.model.Household;
import com.mycompany.wastemanagementtrackingsystem.model.WasteType;
import com.mycompany.wastemanagementtrackingsystem.model.WasteItem;
import com.mycompany.wastemanagementtrackingsystem.service.HouseholdService;
import com.mycompany.wastemanagementtrackingsystem.service.WasteService;

import java.util.Scanner;
import java.util.ArrayList;
import com.mycompany.wastemanagementtrackingsystem.model.Collector;

public class WasteManagementTrackingSystem {

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {

            // Create service objects that manage households and waste
            HouseholdService householdService = new HouseholdService();
            WasteService wasteService = new WasteService();
            ArrayList<Collector> collectorList = new ArrayList<>();
            int userChoice;

            do {

                // Main menu
                System.out.println("\n*** MENU ***");
                System.out.println("1. Register a new household");
                System.out.println("2. Register a waste collector");
                System.out.println("3. Submit waste entries");
                System.out.println("4. View all waste submissions");
                System.out.println("5. Calculate eco-impact");
                System.out.println("6. View System Report");
                System.out.println("7. Exit");
                System.out.print("Choose option (1-7): ");

                while (!scanner.hasNextInt()) {
                    System.out.println("Invalid input. Enter a number between 1 and 7.");
                    scanner.nextLine();
                }

                userChoice = scanner.nextInt();
                scanner.nextLine();

                switch (userChoice) {

                    case 1:
                        // Register a household
                        householdService.registerHousehold();
                        break;

                    case 2:
                         System.out.print("Enter collector name: ");
                         String collectorName = scanner.nextLine();
                         
                         System.out.print("Enter service area: ");
                         String serviceArea = scanner.nextLine();
                         
                         Collector newCollector = new Collector(collectorList.size() + 1, collectorName, serviceArea);
                         
                        // add collector to list
                         collectorList.add(newCollector);
                         
                         System.out.println("Collector registered successfully!");
                         break;

                    case 3:
                        // Submit waste entry

                        if (householdService.getHouseholds().isEmpty()) {
                            System.out.println("No households registered yet.");
                            break;
                        }

                        // Select household
                        System.out.println("Select household to submit waste:");
                        for (int i = 0; i < householdService.getHouseholds().size(); i++) {
                            System.out.println((i + 1) + ". " + householdService.getHouseholds().get(i).getHeadName());
                        }

                        int hChoice = scanner.nextInt();
                        scanner.nextLine();

                        if (hChoice < 1 || hChoice > householdService.getHouseholds().size()) {
                            System.out.println("Invalid household selection.");
                            break;
                        }

                        Household selectedHousehold = householdService.getHouseholds().get(hChoice - 1);

                        // Item name
                        String itemName;

                        do {
                            System.out.print("Enter item name: ");
                            itemName = scanner.nextLine();

                            if (itemName.trim().isEmpty()) {
                                System.out.println("Item name cannot be empty. Please enter a valid name.");
                            }

                        } while (itemName.trim().isEmpty());
                        

                        // Waste type validation
                        WasteType wasteType = null;
                        int typeChoice;

                        while (wasteType == null) {

                            System.out.println("Select waste type:");
                            System.out.println("1. Solid");
                            System.out.println("2. Organic");
                            System.out.println("3. Hazardous");
                            System.out.println("4. Recyclable");
                            System.out.println("5. Liquid");
                            System.out.print("Choose type (1-5): ");

                            typeChoice = scanner.nextInt();
                            scanner.nextLine();

                            switch (typeChoice) {
                                case 1 -> wasteType = WasteType.SOLID;
                                case 2 -> wasteType = WasteType.ORGANIC;
                                case 3 -> wasteType = WasteType.HAZARDOUS;
                                case 4 -> wasteType = WasteType.RECYCLABLE;
                                case 5 -> wasteType = WasteType.LIQUID;
                                default -> System.out.println("Invalid waste type. Please choose 1 - 5.");
                            }
                        }

                        // Weight validation
                        // Get weight safely
                    double weight = -1;
                    boolean valid = false;

                    while (!valid) {
                        System.out.print("Enter weight in kg: ");
                        if (scanner.hasNextDouble()) {
                            weight = scanner.nextDouble();
                            scanner.nextLine(); // clear buffer
                            if (weight > 0) {
                                valid = true;
                            } else {
                                System.out.println("Weight must be positive!");
                            }
                        } else {
                            System.out.println("Invalid input. Please enter a number.");
                            scanner.nextLine(); // clear invalid input
                        }
                    }

                        // Create waste item
                        WasteItem waste = new WasteItem(itemName, wasteType, weight, selectedHousehold);
                        wasteService.addWasteToHousehold(selectedHousehold, waste);

                        break;

                    case 4:
                        // View waste submissions for a household

                        if (householdService.getHouseholds().isEmpty()) {
                            System.out.println("No households registered yet.");
                            break;
                        }

                        System.out.println("Select household to view:");

                        for (int i = 0; i < householdService.getHouseholds().size(); i++) {
                            System.out.println((i + 1) + ". " + householdService.getHouseholds().get(i).getHeadName());
                        }

                        int choice = scanner.nextInt();
                        scanner.nextLine();

                        if (choice >= 1 && choice <= householdService.getHouseholds().size()) {

                            selectedHousehold = householdService.getHouseholds().get(choice - 1);

                            // Display waste for that household
                            wasteService.viewHouseholdWaste(selectedHousehold);

                        } else {
                            System.out.println("Invalid selection.");
                        }

                        break;

                    case 5:
                        // Calculate eco-impact for all households

                        double grandTotal = 0;

                        for (Household h : householdService.getHouseholds()) {

                            double householdTotal = h.calculateTotalImpact(wasteService.getWasteList());

                            System.out.println(h.getHeadName() + " Total GSP: " + householdTotal);

                            grandTotal += householdTotal;
                        }

                        System.out.println("Grand Total Eco-Impact: " + grandTotal + " GSP");

                        break;

                    case 6:

                        // WEIGHT TOTALS 
                        double solidWeight = 0;
                        double organicWeight = 0;
                        double recyclableWeight = 0;
                        double liquidWeight = 0;
                        double hazardousWeight = 0;

                        //ECO IMPACT TOTALS
                        double solidImpact = 0;
                        double organicImpact = 0;
                        double recyclableImpact = 0;
                        double liquidImpact = 0;
                        double hazardousImpact = 0;

                        // LOOP THROUGH ALL WASTE ITEMS
for (WasteItem w : wasteService.getWasteList()) 
{

                                switch (w.getWasteType()) {

                                    case SOLID:
                                        solidWeight += w.getWeightKG();
                                        solidImpact += w.calculateImpact();
                                        break;

                                    case ORGANIC:
                                        organicWeight += w.getWeightKG();
                                        organicImpact += w.calculateImpact();
                                        break;

                                    case RECYCLABLE:
                                        recyclableWeight += w.getWeightKG();
                                        recyclableImpact += w.calculateImpact();
                                        break;

                                    case LIQUID:
                                        liquidWeight += w.getWeightKG();
                                        liquidImpact += w.calculateImpact();
                                        break;

                                    case HAZARDOUS:
                                        hazardousWeight += w.getWeightKG();
                                        hazardousImpact += w.calculateImpact();
                                        break;
                                }
                            
                        }

                        //CONVERT KG TO TONS
                        double solidTons = solidWeight / 1000;
                        double organicTons = organicWeight / 1000;
                        double recyclableTons = recyclableWeight / 1000;
                        double liquidTons = liquidWeight / 1000;
                        double hazardousTons = hazardousWeight / 1000;

                        //PRINT REPORT
                        System.out.println("\n--- SYSTEM REPORT ---");

                        System.out.println("Total Registered Households: " + householdService.getHouseholds().size());
                        System.out.println("Total Registered Collectors: " + collectorList.size());

                        System.out.println("\nWaste Submitted by Category:");
                        System.out.println("Solid: " + solidWeight + " kg (" + solidTons + " tons)");
                        System.out.println("Organic: " + organicWeight + " kg (" + organicTons + " tons)");
                        System.out.println("Recyclable: " + recyclableWeight + " kg (" + recyclableTons + " tons)");
                        System.out.println("Liquid: " + liquidWeight + " kg (" + liquidTons + " tons)");
                        System.out.println("Hazardous: " + hazardousWeight + " kg (" + hazardousTons + " tons)");

                        System.out.println("\nEco Impact by Category (GSP):");
                        System.out.println("Solid: " + solidImpact);
                        System.out.println("Organic: " + organicImpact);
                        System.out.println("Recyclable: " + recyclableImpact);
                        System.out.println("Liquid: " + liquidImpact);
                        System.out.println("Hazardous: " + hazardousImpact);

                        break;



                    case 7:
                        // Exit program
                        System.out.println("Exiting system...");
                        break;

                    default:
                        System.out.println("Invalid choice. Choose 1 - 7.");
                }

            } while (userChoice != 7);
        }
    }
}