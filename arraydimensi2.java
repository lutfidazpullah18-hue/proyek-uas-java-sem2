/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.project;

/**
 *
 * @author user
 */
import java.util.Scanner;
public class arraydimensi2 {
    public static void main(String[] args) {
        int i, j;
        int[][] data_jual;
        data_jual = new int[2][3];
        
        Scanner input = new Scanner(System.in);
        
        // Proses Input Data ke dalam Array
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 3; j++) {
                System.out.print("Masukkan Data Jual ke [" + i + "][" + j + "] = ");
                data_jual[i][j] = input.nextInt();
            }
            System.out.println();
        }
        
        // Proses Menampilkan Data yang Diinput
        System.out.println("\n\nData Jual Yang Diinput ke Elemen Array \n");
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 3; j++) {
                System.out.print("Nilai Data Jual [" + i + "][" + j + "] ");
                System.out.println("= " + data_jual[i][j]);
            }
            System.out.println();
        }
    }
}
