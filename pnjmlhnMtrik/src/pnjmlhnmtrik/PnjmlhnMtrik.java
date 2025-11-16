package pnjmlhnmtrik;

import java.util.Scanner;

public class PnjmlhnMtrik {            
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan jumlah baris : ");
        int bris = sc.nextInt();
        System.out.print("Masukkan jumlah kolom : ");
        int klom = sc.nextInt();

        int[][] A = new int[bris][klom];
        int[][] B = new int[bris][klom];
        int[][] C = new int[bris][klom];

        System.out.println("\nInput matriks A:");
        for (int i = 0; i < bris; i++) {
            for (int j = 0; j < klom; j++) {
                System.out.printf("A[%d][%d] : ", i, j);
                A[i][j] = sc.nextInt();
            }
        }

        System.out.println("\nInput matriks B:");
        for (int i = 0; i < bris; i++) {
            for (int j = 0; j < klom; j++) {
                System.out.printf("B[%d][%d] : ", i, j);
                B[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < bris; i++) {
            for (int j = 0; j < klom; j++) {
                C[i][j] = A[i][j] + B[i][j];
            }
        }

        System.out.println("\nHasil A + B  ");
        for (int i = 0; i < bris; i++) {
            for (int j = 0; j < klom; j++) {
                System.out.printf("%d\t", C[i][j]);
            }
            System.out.println();
        }
    }
}
    
    

