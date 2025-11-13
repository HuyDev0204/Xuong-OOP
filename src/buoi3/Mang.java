/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buoi3;

import java.util.Scanner;

/**
 *
 */
public class Mang {

    public static int tongCacChuSo(int so) {
        int tong = 0;
        while (so > 0) {
            tong += so % 10;
            so /= 10;
        }
        return tong;
    }

    public static void main(String[] args) {
//        int mang[] = {1,2,3,4,5,6,7,8,9,0};
//        for (int i : mang) {
//            System.out.println(i);
//            
//        }
        //Nhap vao N so nguyen , tinh tong cac so chan 
//        System.out.println("Nhap do rong cua mang");
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt() ;
//        int[] mang = new int[n];
//        for (int i = 0; i < n; i++) {
//            System.out.println("Nhap phan tu thu " + (i + 1) + ":");
//            mang[i] = sc.nextInt();
//            
//        }
//        int max = mang [0];
//        for (int i : mang) {
//            if (max<i){
//            max = i ;
//            }
//        }
//        System.out.println("So lon nhat la : "+max);

        //Nhap N so , sap xep mang tang dan 
//        System.out.println("Nhap do rong cua mang");
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt() ;
//        int[] mang = new int[n];
//        for (int i = 0; i < n; i++) {
//            System.out.println("Nhap phan tu thu " + (i + 1) + ":");
//            mang[i] = sc.nextInt();
//            
//        }
        //viet chuong trinh  nhap vao 1 mang so nguyen n phan tu , sau do dem xem co bnhiu phan tu co tang la so chan
        //vd 2,15, 12,14,20 \
//        System.out.println("Nhap do rong cua mang");
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        int[] mang = new int[n];
//        for (int i = 0; i < n; i++) {
//            System.out.println("Nhap phan tu thu " + (i + 1) + ":");
//            mang[i] = sc.nextInt();
//        }
//        int dem = 0;
//        
//
//        for (int i : mang) {
//            if (tongCacChuSo(i) % 2 == 0 ) {
//                dem ++;
//                
//            }
//        }
        // viet chuong trinh nhap vao mang so nguyen N phan tu , sau do kiem tra 
        //xem mang co phai tang dan khong ?
//        System.out.println("Nhap do rong cua mang");
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        int[] mang = new int[n];
//        for (int i = 0; i < n; i++) {
//            System.out.println("Nhap phan tu thu " + (i + 1) + ":");
//            mang[i] = sc.nextInt();
//        }
//        boolean laTangDan = true;
//        for (int i = 0; i < n - 1; i++) {
//            if (mang[i] >= mang[i + 1]) {
//                laTangDan = false;
//                break;
//            }
//        }
//
//        if (laTangDan) {
//            System.out.println("La mang tang dan.");
//        } else {
//            System.out.println("Khong phai mang tang dan.");
//        }
        //viet chuong trinh nhap vao mang so nguyen co n phan tu , in phan tu dau tien chi xuat 
        //hien 1 lan , neu k co in ra -1 
        System.out.println("Nhap do rong cua mang");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] mang = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Nhap phan tu thu " + (i + 1) + ":");
            mang[i] = sc.nextInt();
        }

        boolean found = false;
        for (int i = 0; i < n; i++) {
            int check = 0;
            for (int j = 0; j < n; j++) {
                if (mang[i] == mang[j]) {
                    check++;
                }
            }
            if (check == 1) {
                System.out.println("so duoc tim thay chi xuat hien 1 lan la :" + mang[i]);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("-1");
        }
    }
}
