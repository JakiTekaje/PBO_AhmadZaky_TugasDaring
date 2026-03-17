/*
Nama    : Ahmad Zaky, NIM  : 2501082008
Desk    : Membuat program mencari nomor misi yang bisa membuka portal rahasia (kelipatan 3 yang juga kelipatan 4)
 */
package TugasPertemuan4daring;

import java.util.Scanner;

public class PortalRahasia {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int awal, akhir, i;
        System.out.print("Masukan Angka Awal = ");
        awal = input.nextInt();
        System.out.print("Masukan Angka Akhir = ");
        akhir = input.nextInt();
        System.out.println("Nomor Misi Untuk Membuka Portal:");
        for(i=awal; i<=akhir; i++){
            if(i % 3 == 0 && i % 4 == 0){
                System.out.print(i+" ");
            }
        }
    }
}
