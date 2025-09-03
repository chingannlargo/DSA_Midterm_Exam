/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dsa_midterm_exam;

/**
 *
 * @author User
 */
public class Laptop {
public String name;
    public String brand;
    public double price;
    public double storage;
    
    public Laptop (String name, String brand, double price, double storage){
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.storage = storage;
    }
    public Laptop (){
}
    @Override 
    public String toString(){
        String info = String.format(
         "NAME: %-15s BRAND: %-15s PRICE: %.2f" ,
        name, brand, price
       );
       return info;
}
}
   
        
    

