
package jmlhmhswa;
import java.util.Scanner;
import java.util.ArrayList;

class mhsiswa {
    String nama;
    int nilai;
    String status;
    mhsiswa(String nama, int nilai){
        this.nama = nama;
        this.nilai = nilai;
        this.status = (nilai <= 50) ? "Tidak lulus" : "lulus";
    }
}
public class JmlhMhswa {
 public static void main(String[] args) {
     
     Scanner input  = new Scanner(System.in);
     
     System.out.print("Masukan jumlah mahasiswa : ");
     int mahasiswa = input.nextInt();
     input.nextLine();
     
     ArrayList<mhsiswa> list = new ArrayList<>();
     
     for(int i = 0; i < mahasiswa; i++){
         System.out.println("Mahasiwa ke-" + (i+1));
         System.out.print("Nama : ");
         String nama = input.nextLine();
         System.out.print("Nilai : ");
         int nilai = input.nextInt();
         input.nextLine();
         
         list.add(new mhsiswa(nama, nilai));
     }
      
        System.out.println("\nDaftar nilai mahasiswa:");
    for(int i = 0; i < list.size(); i++){
        mhsiswa m = list.get(i);

        String status;
        if(m.nilai >= 60){
        status = "Lulus";
        }else {
        status = "Tidak Lulus";
    }

      System.out.println("Mahasiswa ke-" + (i+1));
      System.out.println("Nama   : " + m.nama);
      System.out.println("Nilai  : " + m.nilai);
      System.out.println("Status : " + status);
      System.out.println("-------------------------");
}

}

        
    
    
}
