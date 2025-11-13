/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buoi1;

/**
 *
 */
public class VongLap {

    public static void main(String[] args) {
//        //while 
//        int so = 1;
//        while (so <= 10) {
//            System.out.println(so);
//            so++;
//        }
//        //for 
//        for (int tam = 1; tam <= 10; tam++) {
//            System.out.println(tam);
//        }
        //nhap vao 1 so  in ra so giai thua 
//        int soIn = 10;
//        int i = 1;
//        while (i <= soIn) {
//            System.out.println(i);
//            i++;
//        }
        //Nhap vao so hien thi ra duoi dang dao nguoc 
        //chua bai 
        //input la so can nhap vao 
        //output la so dao nguoc 
        int so = 1234;
        int ketqua = 0;
        while (so > 0) {
            int du = so % 10; //se cat ra so cuoi cua day so 
            so /= 10; //bo di so cuoi 
            ketqua = ketqua * 10 + du; //lay so cuoi x10 roi cong voi so tiep theo vd 4*10 + 3 

        }
        System.out.println(ketqua);
    }
}
