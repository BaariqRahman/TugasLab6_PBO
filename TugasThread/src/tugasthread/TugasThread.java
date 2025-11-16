
package tugasthread;

public class TugasThread {
    
    public static void main(String[] args) {
        MyThread t1 = new MyThread("T-1");
        MyThread t2 = new MyThread("T-2");

        t1.start(); 
        t2.start();

        System.out.println("Main thread selesai (tetap menunggu kedua thread berjalan).");
    }
}

class MyThread extends Thread {
    private String name;
    MyThread(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("[" + name + "] iterasi ke-" + i);
            try {
                Thread.sleep(500);
            }catch (InterruptedException e){
                System.out.println(name + " terganggu");
            }
        }
        System.out.println(name + " selesai");
    }
}
    
    
