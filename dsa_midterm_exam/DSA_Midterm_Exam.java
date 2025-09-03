/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dsa_midterm_exam;





/**
 *
 * @author User
 */
public class DSA_Midterm_Exam {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Laptop top1 = new Laptop("Laptop", "Huawie", 10000, 256);
        Laptop top2 = new Laptop("Laptop", "Lenovo", 15000, 128);
        Laptop top3 = new Laptop("Laptop", "Dell", 12000, 256);
       Laptop top4 = new Laptop("Laptop", "Acer", 14000, 128);
        
        Laptop [] Laptop = new Laptop [100];
        Array arr = new Array (Laptop);
        
        arr.addElement(top1);
        arr.addElement(top2);
        arr.addElement(top3);
        arr.addElement(top4);
        
        System.out.println("List of Loptops");
        arr.showElement();

    
    }
}
