/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bonificacionpc1;
import java.util.Scanner;
public class Problema1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int h,m,s;
        
        System.out.println("Ingrese las horas (0-23):");
        h=sc.nextInt();
        System.out.println("Ingrese los minutos (0-59):");
        m=sc.nextInt();
        System.out.println("Ingrese los segundos (0-59)");
        s=sc.nextInt();
        
        if(h>=0 && h<=23 && m>=0 && m<=59 && s>=0 && s<=59){
            System.out.printf("Entrada: %02d:%02d:%02d\n",h,m,s);
            s++;
            if (s==60){
                s=0;
                m++;
                if (m==60){
                    m=0;
                    h++;
                    if (h==24){
                        h=0;
                    }
                }
            }
            System.out.printf("Salida: %02d:%02d:%02d\n",h,m,s);
        } else {
            System.out.println("ERROR: Los valores ingresados son incorrectos.");
        }
    }
}
