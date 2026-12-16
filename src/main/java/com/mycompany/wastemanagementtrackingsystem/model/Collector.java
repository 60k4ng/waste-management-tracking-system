/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.wastemanagementtrackingsystem.model;

/**
 *
 * @author User
 */
public class Collector {
    private int collectorID;
    private String collectorName;
    private String serviceArea;
    
    //constructor
    public Collector(int collectorID, String collectorName, String serviceArea)
    {
        this.collectorID = collectorID;
        this.collectorName = collectorName;
        this.serviceArea = serviceArea;
    }
    
    //getters
    public int getCollectorID(){
        return collectorID;
    }
    
    public String getCollectorName(){
        return collectorName;
    }
    
    public String getServiceArea(){
        return serviceArea;
    }
    
    //setters
    //did not include ID since it must not change
    public void setCollectorName(String collectorName){
        this.collectorName = collectorName;
    }
    
    public void setServiceArea(String serviceArea){
        this.serviceArea = serviceArea;
    }
}
