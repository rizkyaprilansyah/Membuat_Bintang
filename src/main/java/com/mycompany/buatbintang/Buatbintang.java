/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.buatbintang;
import java.util.Scanner;
/**
 *
 * @author rizkydani
 */
public class Buatbintang {

    public static void main(String[] args) {
         int i, j, tinggi;
        
        Scanner scan = new Scanner(System.in);
        System.out.println("tinggi segitiga: ");
        tinggi = scan.nextInt();
        for ( i = 1; i <= tinggi; i++){
            for( j = tinggi; j >= i; j--)
                System.out.print("*");
                System.out.println();
            }
        }
}
