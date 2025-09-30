/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicios;

import javax.swing.JOptionPane;

/**
 *
 * @author CSU22
 */
public class Ejercicios {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
        

 
            /*
            
            for (int i = 0; i < array.length; i++) {
                for (int j = 0; j < array[0].length; j++) {
                 
                    System.out.print(array[i][j] + "\t ");
                    
                }
                System.out.println();
            }
            System.out.println("");
            int temp= 0;
            for (int i = 0; i < array.length; i++) {
                for (int j = 0; j < array[0].length; j++) {
                    /*
                    if( j ==2 ){
                        
                        temp = array[i][j];
                        array[i][j]= array[i][j+1];
                        array [i][j+1]= temp; 
                    }
                    
                    
                    if(i==j){
                        array[i][j]=0;
                    }
                    System.out.print(array[i][j] + "\t ");
                    
                }
                System.out.println();
            }  
*/
            int array[][] = {{7, 27, 84, 12, 23},
                             {25, 77, 73, 15, 99},
                             {31, 44, 58, 100, 37},
                             {69, 3, 55, 11, 79}};
            int array2[][] = {{1, 28, 44, 42, 23},
                             {2, 47, 70, 95, 98},
                             {33, 74, 78, 10, 67},
                             {66, 39, 55, 16, 19}};
             for (int i = 0; i < array.length; i++) {
                for (int j = 0; j < array[0].length; j++) {
                 
                    System.out.print(array[i][j] + "\t ");
                    
                }
                System.out.println();
            }
            System.out.println("");
             for (int i = 0; i < array.length; i++) {
                for (int j = 0; j < array2[0].length; j++) {
                 
                    System.out.print(array2[i][j] + "\t ");
                    
                }
                System.out.println();
            }
            System.out.println("");
            
            
            int [][]suma = {{0, 0, 0, 0, 0},
                            {0, 0, 0, 0, 0},
                            {0, 0, 0, 0, 0},
                            {0, 0, 0, 0, 0}};
            
            for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                suma[i][j] = array[i][j] + array2[i][j];
            }
        }
        
        System.out.println("");
        
        for (int i = 0; i < suma.length; i++) {
            for (int j = 0; j < suma[i].length; j++) {
                System.out.print(suma[i][j] + "\t");
            }
            System.out.println();
        }


            
            
    }

}


