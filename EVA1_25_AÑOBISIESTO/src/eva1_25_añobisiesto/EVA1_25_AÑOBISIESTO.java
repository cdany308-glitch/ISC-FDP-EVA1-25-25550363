/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva1_25_añobisiesto;

import java.util.Scanner;

/**
 *
 * @author acer
 */
public class EVA1_25_AÑOBISIESTO {

   
    public static void main(String[] args) {
        int val1 = 7, val2= 2;
        int resu;
        resu= val1/val2;
        System.out.println("1/3=");
        System.out.println(resu);
        
        double v1 =7, v2= 2;
        double res;
        res= v1/v2;
        System.out.println("7/3=");
        System.out.println(res);
        
        int num1 =2024, num2 =4;
        int res1;
        res1 = num1%num2;
        System.out.println("residuo de 2024%4 =");
        System.out.println(res1);
        if (res1==0)
            System.out.println("puede que sea bisiesto");
        
    }
    
}
