package sbnykmngknthread;

import java.util.Scanner;

class MyThread extends Thread {
    private int id;

    MyThread(int id) {
        this.id = id;
    }

    @Override
    public void run() {
        System.out.println("Thread " + id + " sedang berjalan...");
    }
}
public class Sbnykmngknthread {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah thread yang ingin dibuat :");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            MyThread t = new MyThread(i);
            t.start();
        }

        System.out.println("Thread utama selesai membuat " + n + " thread");
    }
}    
    

