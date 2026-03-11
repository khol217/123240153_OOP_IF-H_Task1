/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exam;
import Model.Student;
import Vehicles.Bus;
/**
 *
 * @author muham
 */
public class BusExam implements Exam{
    Bus vehicle = new Bus();
    
    public void startExam(Student student){
        Bus vehicle = new Bus();
        
        System.out.println("Student: "+ student.getStudentsName());
        System.out.println("Vehicle Exam: "+vehicle.getVehicleType());
        
           if (student.isEligibleForExam()) {
            System.out.println("Status: Allowed to take exam");
        } else {
            System.out.println("Status: Not eligible for exam");
        }

        System.out.println();
    }
}
