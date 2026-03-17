/*
Nama    : Ahmad Zaky, NIM  : 2501082008
Desk    : Membuat program membuat teks dies natalis atau dekade pnp ke-
 */
package TugasPertemuan4daring;

import java.util.Scanner;

public class PNP {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n, dekade;
        System.out.print("Masukan Umur PNP = ");
        n = input.nextInt();
        if(n % 10 == 0){
            dekade = n / 10;
            System.out.println("Dekade PNP Ke-"+dekade);
        }
        else {
            System.out.println("Dies Natalis PNP Ke-"+n);
        }
    }
}
