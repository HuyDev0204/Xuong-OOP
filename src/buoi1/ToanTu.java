/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buoi1;

/**
 *
 */
public class ToanTu {

    public static void main(String[] args) {
//Toán Tử Gán : = , += , -=, *= , ...
        int soA = 7;
         soA += 1 ;
        System.out.println(soA);
        
// Toán tử sổ học : + , - , * , / , %

        int soB = 2 ; 
        int tong = soA + soB ;
        System.out.println(tong );
        
// Toans tu so sanh : > , < , >= , <= , == , != ,...

        System.out.println(1 == 1);// tra ve (true) 
// Toan tu logic : && (And), ||(Or) , !(reject , Phủ định ) , ..

//Toan tu 3 ngoi 
int diemToan = 10 ; 
int diemVan = 10 ;
System.out.println( (diemToan == 10 && diemVan == 10) ? "HSG" : "COOK" );
       

    }
}
