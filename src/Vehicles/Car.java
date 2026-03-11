/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vehicles;

/**
 *
 * @author muham
 */
public class Car extends Vehicle{

    public Car(){
        vehicleType="Car";
    }
    
    @Override
    public void manyTire() {
        System.out.println("Mobil Roda 4");
    }
    
}
