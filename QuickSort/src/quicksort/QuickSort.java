/*
 
 */
package quicksort;

import java.util.Random;

public class QuickSort {
    
    private int comp, inter, mediana;
    private final int puntoi, puntod;
    private String scomp, sinter, smediana;
    private String ar,ao;
    private final int[] arrayrdm = new int[10000];
    private int[] arrayord = new int[10000];
    
    public QuickSort() {
        
        comp = 0;
        inter = 0;
        mediana = 0;
        puntoi = 0;
        puntod = arrayrdm.length-1;
        
        setArray();
        orderArray();
        
    }
    
    Random rdm = new Random();
    
    private void setArray(){
        
        for (int i = 0; i < arrayrdm.length; i++) {
            
            arrayrdm[i] = rdm.nextInt(30000);
            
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
        
        arrayord = quickSort(arrayrdm, puntoi, puntod);
        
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
    
    public int[] quickSort(int arrayord[],int puntoi, int puntod){
        
        if (puntoi >= puntod)
            return arrayord;
        
        int bi = puntoi, bd = puntod;
        
        if (puntoi != puntod) {
            
            int band = puntoi;
            int aux;
            
            while(puntoi != puntod){
                 
                while(arrayord[puntod] >= arrayord[band] && puntoi<puntod){
                    puntod--;
                    comp++;
                }
                comp++;
                
                while(arrayord[puntoi] < arrayord[band] && puntoi<puntod){
                    puntoi++;
                    comp++;
                }
                comp++;
                
                if (arrayord[puntod] < arrayord[band] && puntoi<puntod) {

                    aux = arrayord[puntoi];
                    arrayord[puntoi] = arrayord[puntod];
                    arrayord[puntod] = aux;
                    inter++;
                }
                
                if (arrayord[puntoi] > arrayord[band] && puntoi<puntod) {

                    aux = arrayord[puntod];
                    arrayord[puntod] = arrayord[puntoi];
                    arrayord[puntoi] = aux;
                    inter++;
                }
            }
            
            if (puntoi == puntod) {
                
                quickSort(arrayord, bi, puntoi-1);
                quickSort(arrayord, puntoi+1, bd);
            }
        }else
            return arrayord;
        
        return arrayord;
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
