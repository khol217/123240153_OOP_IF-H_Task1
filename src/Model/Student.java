/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author muham
 */
public class Student {
    private String name;
    private String NIK;
    private int trainingSessions;
    private boolean examClearance;
    
    public Student(String name,String NIK){
        this.name=name;
        this.NIK=NIK;
        this.trainingSessions=0;
        this.examClearance=false;
    }
    
    public void addTrainingSession(){
        trainingSessions++;
    }
    
    public boolean isEligibleForExam(){
        if(trainingSessions>=3 || examClearance){
            return true;
        }
        return false;
    }
    
    public  String getStudentsName(){
        return name;
    }
//    klo get harus gk make void karena dia harus ngembaliin nilai (return)
    
    public int getTrainingSession(){
        return trainingSessions;
    }  
    
    public void setExamClearance(boolean examClearance){
        this.examClearance=examClearance;
    }
//    harus make set karena nanti kan instruktur mau ngasih izin karena dia di luar class makanya harus make setter
    
    public boolean getExamClearance(){
        return examClearance;
    }
//    getter=ngambil data
//    setter=ngubah data
}
