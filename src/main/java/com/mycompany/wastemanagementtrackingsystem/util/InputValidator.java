/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.wastemanagementtrackingsystem.util;

public class InputValidator {
    public static boolean isValidWeight(double weight){
        if(weight <= 0){
            System.out.println("Weight must be positive!");
            return false;
        }
        return true;
    }
}
