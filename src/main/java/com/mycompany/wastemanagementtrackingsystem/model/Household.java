/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.wastemanagementtrackingsystem.model;
import java.util.ArrayList;
/**
 *
 * @author User
 */
    public class Household {
    private final int houseID;
    private String houseHeadName;
    private String contactNum;
    private String physicalAddress;
    private final ArrayList<WasteItem> wasteItems = new ArrayList<>();

//constructor
public Household(int houseID, String houseHeadName, String contactNum, String physicalAddress)
    {
        this.houseID = houseID;
        this.houseHeadName = houseHeadName;
        this.contactNum = contactNum;
        this.physicalAddress = physicalAddress;
        
    }

//getters
//allow us to print, read and use these vales somewhere else
public int getHouseID(){
    return houseID;
}
public String getHouseHeadName(){
    return houseHeadName;
}
public String getContactNum(){
    return contactNum;
}
public String getPhysicalAddress(){
    return physicalAddress;
}
public ArrayList<WasteItem> getWasteItems() {
    return wasteItems;
}


//setters
//allow us to change the value after the object has been created
//did not include ID since it must not change
public void setHouseHeadName(String houseHeadName){
    this.houseHeadName = houseHeadName;
}

public void setContactNum(String contactNum){
    this.contactNum = contactNum;
}

public void setPhysicalAddress(String physicalAddress){
    this.physicalAddress = physicalAddress;
}

    public String getHeadName() {
    return houseHeadName;
}

    public double calculateTotalImpact(ArrayList<WasteItem> wasteList) {

    double total = 0;

    for (WasteItem w : wasteList) {
        if (w.getHousehold() == this) {
            total += w.calculateImpact();
        }
    }

    return total;
}
   
    public void addWasteItem(WasteItem waste) {
    wasteItems.add(waste);
}

}

