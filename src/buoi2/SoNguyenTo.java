/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buoi2;

/**
 *
 */
public class SoNguyenTo {

    public static boolean laSoNguyenTo(int so) {
        if (so == 0 || so == 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(so); i++) {
            if (so % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int so = 123321;
        int tong = 0;
        while (so != 0) {
            int du = so % 10;
            if (laSoNguyenTo(du)) {
                tong += du;
                System.out.println(du);
            }
            so /= 10;
        }
        System.out.println(tong);
    }
}
