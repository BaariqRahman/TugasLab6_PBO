
package prulngnlaiarry;


public class PrulngNlaiArry {
    public static void main(String[] args) {

        int[] array = {12, 4, 5, 2, 6};

        // 1. Perulangan for biasa (pakai index)
        System.out.println("Loop 1: menggunakan for");
        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }

        // 2. Perulangan for-each
        System.out.println("\nLoop 2: menggunakan for-each");
        for (int a : array) {
            System.out.println(a);
        }
    }
}
    
