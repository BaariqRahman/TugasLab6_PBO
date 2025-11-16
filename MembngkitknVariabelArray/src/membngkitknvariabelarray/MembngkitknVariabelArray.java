
package membngkitknvariabelarray;

import java.util.Arrays;
import java.util.Scanner;

public class MembngkitknVariabelArray {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukan jumlah elemen Array : ");
        int a = input.nextInt();
        
        int[] e_array = new int[a];
        
        for(int i = 0; i < a; i++){
            System.out.print("Masukan elemen ke-" + i + ":");
            e_array[i] = input.nextInt();
        }
        
        int nilai_terbesar = e_array[0];
        int nilai_terkecil = e_array[0];
        int terbesar =0;
        int terkecil =0;
        
        for(int i = 0; i < a; i++){
            if(e_array[i] > nilai_terbesar){
                nilai_terbesar = e_array[i];
                terkecil = i;
            }
            if(e_array[i] < nilai_terkecil){
                nilai_terkecil = e_array[i];
                terkecil = i;
            }
        }
        
        System.out.println("Nilai terbesar" + nilai_terbesar + " pada indexs ke-" +  terbesar);
        System.out.println("Nilai terkecil : " + nilai_terkecil + " pada indexs ke-" +  terkecil);
        
        int total = 0;
        for(int i = 0; i < a; i++){
            total += e_array[i];
        }
        
        double rata = (double) total / a;
        
        System.out.println("Total nilai : " + total);
        System.out.println("Rata - rata nilai : " + rata);
        
        int jmlh_ganjil = 0;
        for(int i = 0; i < a; i++){
            if(e_array[i] % 2 != 0) jmlh_ganjil++;
        }
            System.out.println("jumlah elemen ganjil : " + jmlh_ganjil);
         
            int jmlh_genap = 0;
        for(int i = 0; i < a; i++){
            if(e_array[i] % 2 == 0) jmlh_genap++;
        }
            System.out.println("jumlah elemen genap : " + jmlh_genap);
         
          if(total % 2 == 0)
              System.out.println("Total adalah genap");
          else System.out.println("Total adalah ganjil");
          
          Arrays.sort(e_array);
          System.out.println("\n Array setelah diurutkan : " + Arrays.toString(e_array));
    }
    
}
