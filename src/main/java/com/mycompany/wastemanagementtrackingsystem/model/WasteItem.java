/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.wastemanagementtrackingsystem.model;

import com.mycompany.wastemanagementtrackingsystem.myInterface.EcoCalculable;

public class WasteItem implements EcoCalculable {

    // Instance variables
    private String itemName;
    private WasteType wasteType;
    private double weightKG;
    private Household household;

    // Constructor
    public WasteItem(String itemName, WasteType wasteType, double weightKG, Household household) {
        this.itemName = itemName;
        this.wasteType = wasteType;
        this.weightKG = weightKG;
        this.household = household;
    }

    // Getters
    public String getItemName() {
        return itemName;
    }

    public WasteType getWasteType() {
        return wasteType;
    }

    public double getWeightKG() {
        return weightKG;
    }
    
    public Household getHousehold(){
        return household;
    }

    // Setters
    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public void setWasteType(WasteType wasteType) {
        this.wasteType = wasteType;
    }

    public void setWeightKG(double weightKG) {
        this.weightKG = weightKG;
    }

    // Calculate eco-impact score
  @Override
public double calculateImpact() {

    double multiplier = 1;

    switch (wasteType) {

        case SOLID:
            multiplier = 1.2;
            break;

        case ORGANIC:
            multiplier = 1.0;
            break;

        case RECYCLABLE:
            multiplier = 2.0;
            break;

        case LIQUID:
            multiplier = 1.1;
            break;

        case HAZARDOUS:
            multiplier = 3.0;
            break;
    }

    return weightKG * multiplier;
}
}