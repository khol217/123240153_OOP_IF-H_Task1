/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vehicles;

/**
 *
 * @author muham
 */
public class Bus extends Vehicle{

    public Bus(){
        vehicleType="Bus";
    }
    
    @Override
    public void manyTire() {
        System.out.println("Bus Roda 4");
    }
    
}
