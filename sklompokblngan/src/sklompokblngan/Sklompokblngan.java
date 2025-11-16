package sklompokblngan;

import java.util.ArrayList;
import java.util.Scanner;

public class Sklompokblngan {
   public static void main(String[] args) {
       
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> angka = new ArrayList<>();

        System.out.println("Masukkan bilangan satu per satu. Ketik 'done' jika ingin program selesai");

        while (true) {
            System.out.print("Input : ");
            String line = sc.nextLine().trim();
            if (line.equalsIgnoreCase("done")) break;

            try {
                double val = Double.parseDouble(line);
                angka.add(val);
            } catch (NumberFormatException e) {
                System.out.println("Input bukan angka! Silakan masukkan angka atau ketik 'done' untuk selesai.");
            }
        }

        if (angka.isEmpty()) {
            System.out.println("Tidak ada angka yang dimasukkan");
        } else {
            double total = 0;
            for (double v : angka) total += v;
            double rata = total / angka.size();
            System.out.println("Jumlah elemen :" + angka.size());
            System.out.println("Total :" + total);
            System.out.println("Rata-rata :" + rata);
        }
    }
}
    
    

