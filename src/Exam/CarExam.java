/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exam;
import Model.Student;
import Vehicles.Car;
/**
 *
 * @author muham
 */
public class CarExam implements Exam{
     Car vehicle = new Car();
     
     public void startExam(Student student){
         System.out.println("Student: "+ student.getStudentsName());
         System.out.println("Vehicle Exam: "+ vehicle.getVehicleType());
         
            if (student.isEligibleForExam()) {
            System.out.println("Status: Allowed to take exam");
        } else {
            System.out.println("Status: Not eligible for exam");
        }

        System.out.println();
     }
}
