/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bonificacionpc1;
import java.util.Scanner;
public class Problema2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        double prom, montoB, montoD, montoF, descuento, bono;
        int pagoContado, porcDescuento;
        
        System.out.println("Ingrese la pension base: ");
        montoB=sc.nextDouble();
        System.out.println("Ingrese el promedio ponderado: ");
        prom=sc.nextDouble();
        System.out.println("Pagara al contado? (1:Si / 2:No)");
        pagoContado=sc.nextInt();
        
        if(prom>=18 && prom<=20){
            descuento=0.2;
        } else if (prom>=15 && prom<18){
            descuento=0.1;
        } else if (prom>=13 && prom<15){
            descuento=0.05;
        } else {
            descuento=0;
        }
        
        montoD=montoB*descuento;
        bono=(pagoContado==1)?50:0;
        montoF=montoB-montoD-bono;
        
        porcDescuento=(int)(descuento*100);
        System.out.println("---DESGLOSE DE MATRICULA---");
        System.out.printf("Pension Base: S/ %.2f\n",montoB);
        System.out.printf("Descuento Promedio (%d%%): S/ %.2f\n", porcDescuento,montoD);
        System.out.printf("Bono pago al contado: S/ %.2f\n",bono);    
        System.out.printf("Monto final a pagar: S/ %.2f\n", montoF);
        System.out.println("---------------------------");
    }
}
