
package mengubahindexssuzuki;


public class MengubahIndexsSuzuki {

    
    public static void main(String[] args) {
        
        System.out.println("---SEBELUM DIUBAH----");
        
        String[] mobil = new String[5]; 
        mobil[0] = "Tesla";                
        mobil[1] = "Suzuki";                
        mobil[2] = "Civic";                
        mobil[3] = "Mazda";                
        mobil[4] = "BMW";        
        
        for(int i = 0; i < mobil.length; i++){
            System.out.println("Indexs ke-" + i + " : " + mobil[i]);
        }
        
        System.out.println("---SESUDAH DIUBAH---");
        
        for(int i = 0; i < mobil.length; i++){
            if(mobil[i].equals("Suzuki")){
                mobil[i] = "Toyota";
            }
        }
        for(int i = 0; i < mobil.length; i++){
            System.out.println("indexs ke-" + i + " : " + mobil[i]);
        }
                
        
    }
    
}
