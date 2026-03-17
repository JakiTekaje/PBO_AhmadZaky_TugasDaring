/*
Nama    : Ahmad Zaky, NIM  : 2501082008
Desk    : Membuat program untuk perulangan segitiga
 */
package TugasPertemuan4daring;

import java.util.Scanner;

public class PerulanganAngkaSegitiga {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n, i, j, k;
        
        System.out.print("Masukan Angka = ");
        n = input.nextInt();
        for(i=n; i>=1; i--){
            for(j=1; j<i; j++){
                System.out.print(" ");
            }
            for(k=i;k<=n; k++){
                System.out.print(k);
            }
            System.out.println();
        }
    } 
}
