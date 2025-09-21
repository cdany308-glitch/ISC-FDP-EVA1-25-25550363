/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva1_25c_bisiesto;

import java.util.Scanner;

/**
 *
 * @author acer
 */
public class EVA1_25c_BISIESTO {

    
    public static void main(String[] args) {
        Scanner captu = new Scanner(System.in);
        int year;
        
        System.out.println("introduce el año:");
        year =captu.nextInt();
        
        if (year % 4 !=0){
            System.out.println("no es un año bisiesto");
        }
        if ((year % 100==0)&&(year% 400!=0)){
            System.out.println("no es un año bisiesto");
        }
        
        if ((year % 100==0)&&(year% 400==0)){
            System.out.println(" es un año bisiesto");
            }
        if ((year % 4==0)&&(year% 100!=0)){
            System.out.println(" es un año bisiesto");
        }
        }
        
        }
        
        
    
    

