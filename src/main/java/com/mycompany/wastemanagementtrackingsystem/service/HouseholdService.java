/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.wastemanagementtrackingsystem.service;

import com.mycompany.wastemanagementtrackingsystem.model.Household;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author User
 */
public class HouseholdService {
//    This class will 
//    - store a list of households
//    - register households
//    - find households
//    - display households
    private ArrayList<Household> households;
    public HouseholdService(){
        households = new ArrayList<>();
    }
    
    //Method to register household
     public void registerHousehold() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter household ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // clear buffer

        System.out.print("Enter head of household name: ");
        String name = scanner.nextLine();

        System.out.print("Enter contact number: ");
        String contact = scanner.nextLine();

        System.out.print("Enter physical address: ");
        String address = scanner.nextLine();

        Household household = new Household(id, name, contact, address);
        households.add(household);

        System.out.println("Household registered successfully!");
    }
     
     // Method to get all households
    public ArrayList<Household> getHouseholds() {
        return households;
    }
}
