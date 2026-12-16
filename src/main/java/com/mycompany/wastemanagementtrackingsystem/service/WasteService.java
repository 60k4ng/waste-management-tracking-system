/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.wastemanagementtrackingsystem.service;

import com.mycompany.wastemanagementtrackingsystem.model.Household;
import com.mycompany.wastemanagementtrackingsystem.model.WasteItem;
import java.util.ArrayList;

public class WasteService {

    private final ArrayList<WasteItem> wasteList;

    public WasteService() {
        wasteList = new ArrayList<>();
    }

    // Add a new waste submission
    public void addWaste(WasteItem waste) {
        wasteList.add(waste);
        System.out.println("Waste submitted successfully!");
        System.out.println("Eco-Impact Score: " + waste.calculateImpact() + " GSP");
    }

    // View all waste submissions
    public void viewAllWaste() {
        if (wasteList.isEmpty()) {
            System.out.println("No waste submissions yet.");
            return;
        }

        for (WasteItem w : wasteList) {
            System.out.println("Item: " + w.getItemName());
            System.out.println("Type: " + w.getWasteType());
            System.out.println("Weight: " + w.getWeightKG() + " kg");
            System.out.println("Impact: " + w.calculateImpact() + " GSP");
            System.out.println("-------------------");
        }
    }

    // Get the list
    public ArrayList<WasteItem> getWasteList() {
        return wasteList;
    }

    public void addWasteToHousehold(Household household, WasteItem waste) {
    wasteList.add(waste);

    System.out.println("Waste submitted successfully!");
    System.out.println("Eco-Impact Score: " + waste.calculateImpact() + " GSP");
}

   public void viewHouseholdWaste(Household selectedHousehold) {

    for (WasteItem w : wasteList) {

        if (w.getHousehold() == selectedHousehold) {

            System.out.println("Item: " + w.getItemName());
            System.out.println("Type: " + w.getWasteType());
            System.out.println("Weight: " + w.getWeightKG() + " kg");
            System.out.println("Impact: " + w.calculateImpact() + " GSP");
        }
    }
}
    
    
}
