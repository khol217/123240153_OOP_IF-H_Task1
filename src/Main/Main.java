/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Main;
import Model.Student;
import Model.Instructor;

import Exam.MotorcycleExam;
import Exam.Exam;
import Exam.BusExam;
import Exam.CarExam;
/**
 *
 * @author muham
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //scenario 1
        Student andi = new Student("Andi","11111");
        
        andi.addTrainingSession();
        andi.addTrainingSession();
        andi.addTrainingSession();
        
       Exam andiexam = new CarExam();
       andiexam.startExam(andi);
       
       //scenario 2
       Student rusdi = new Student("Rusdi","22222");
       
       Exam rusdiexam= new BusExam();
       rusdiexam.startExam(rusdi);
       
       //scenario 3
       Student wowo = new Student("Wowo","33333");
       
       Instructor owi = new Instructor("Owi");
       
       owi.giveExamClearance(wowo);
       
       Exam wowoexam = new MotorcycleExam();
       wowoexam.startExam(wowo);
    } 
}
