/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.project;

import java.io.*;

class kasusarray { 
    public static void main(String[] args) throws IOException {
        InputStreamReader Keyreader = new InputStreamReader(System.in);
        BufferedReader input = new BufferedReader(Keyreader);

        int i, j;
        double total = 0;
        String[] jenis, ukuran, nama;
        int[] jumbel;
        double[] harga, jumhar, pajak, tobar;

        // Inisialisasi Array dengan panjang 11 agar aman menggunakan indeks 1-10
        jenis = new String[11];
        ukuran = new String[11];
        jumbel = new int[11];
        harga = new double[11];
        jumhar = new double[11];
        pajak = new double[11];
        tobar = new double[11];
        nama = new String[11];

        System.out.print("Masukkan Jumlah Data : ");
        j = Integer.parseInt(input.readLine());

        for (i = 1; i <= j; i++) {
            System.out.println("Data ke - " + i);
            System.out.print("Merk Helm [KYT/BMC] : ");
            jenis[i] = input.readLine();
            System.out.print("Jumlah Beli         : ");
            jumbel[i] = Integer.parseInt(input.readLine());
            System.out.print("Ukuran [S/M/L]      : ");
            ukuran[i] = input.readLine();
            System.out.println("");

            // Logika Penentuan Merk (Ganti "1" sesuai kebutuhan inputmu nanti)
            if (jenis[i].equalsIgnoreCase("KYT") || jenis[i].equals("1")) {
                nama[i] = "KYT";
                if (ukuran[i].equalsIgnoreCase("S")) {
                    harga[i] = 80000;
                } else if (ukuran[i].equalsIgnoreCase("M")) {
                    harga[i] = 70000;
                } else {
                    harga[i] = 60000;
                }
            } else {
                nama[i] = "BMC";
                if (ukuran[i].equalsIgnoreCase("S")) {
                    harga[i] = 90000;
                } else if (ukuran[i].equalsIgnoreCase("M")) {
                    harga[i] = 85000;
                } else {
                    harga[i] = 75000;
                }
            }

            // Perhitungan
            jumhar[i] = harga[i] * jumbel[i];
            pajak[i] = jumhar[i] * 0.1;
            tobar[i] = jumhar[i] + pajak[i];
            total = total + tobar[i];
        }

        // Tampilkan Output
        System.out.println("\nTOKO HELM XXX");
        System.out.println("----------------------------------");

        for (i = 1; i <= j; i++) {
            System.out.println("Data ke - " + i);
            System.out.println("Jenis Helm   : " + nama[i]);
            System.out.println("Ukuran       : " + ukuran[i]);
            System.out.println("Harga        : " + harga[i]);
            System.out.println("Jumlah Beli  : " + jumbel[i]);
            System.out.println("Pajak        : " + pajak[i]);
            System.out.println("Total Bayar  : " + tobar[i]);
            System.out.println("");
        }

        System.out.println("Harga Semuanya adalah " + total);
    }
}