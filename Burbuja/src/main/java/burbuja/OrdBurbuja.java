/*
 
 */
package burbuja;

import java.util.Random;

public class OrdBurbuja {
    
    private int comp, inter, mediana;
    private String scomp, sinter, smediana;
    private String ar,ao;
    private final int[] arrayrdm = new int[1500];
    private int[] arrayord = new int[1500];
    
    public OrdBurbuja() {
        
        comp = 0;
        inter = 0;
        mediana = 0;
        
        setArray();
        orderArray();
        
    }
    
    Random rdm = new Random();
    
    private void setArray(){
        
        for (int i = 0; i < arrayrdm.length; i++) {
            
            arrayrdm[i] = rdm.nextInt(1500);
            
        }
        
        int w = 0;
        ar = "    ";
        
        for (int i = 0; i < arrayrdm.length; i++) {
                
            ar = ar + String.valueOf(arrayrdm[i]) + ", ";
            
            if (w == 20) {
                
                ar = ar + "\n" + "    ";
                w = 0;
                
            }
            
            w++;
            
        }
        
    }
    
    private void orderArray(){
        
        arrayord = arrayrdm;
        int xd =0;
        
        for (int i = 0; i < (arrayord.length-1); i++) {
            for (int j = 0; j < (arrayrdm.length-1); j++) {
                
                if (arrayord[j] < arrayord[1+j]) {
                    
                    xd = arrayord[j];
                    arrayord[j] = arrayord[j+1];                    
                    arrayord[j+1] = xd;
                    inter++;
                   
                }
                
                comp++;
                
            }
        }
        
        int w =0;
        ao = "    ";
        
        for (int i = 0; i < arrayord.length; i++) {
            
            ao = ao + String.valueOf(arrayord[i]) + ", ";
            
            if (w == 15) {
                
                ao = ao + "\n" + "    ";
                w = 0;
                
            }
            
            w++;
            
        }
        
        scomp = String.valueOf(comp);
        
        sinter = String.valueOf(inter);
        
        mediana = arrayord[arrayord.length/2];
        smediana = String.valueOf(mediana);
        
    }

    public int[] getArrayrdm() {
        return arrayrdm;
    }

    public int[] getArrayord() {
        return arrayord;
    }

    public String getAr() {
        return ar;
    }

    public String getAo() {
        return ao;
    }

    public String getComp() {
        return scomp;
    }

    public String getInter() {
        return sinter;
    }

    public String getMediana() {
        return smediana;
    }
    
}
