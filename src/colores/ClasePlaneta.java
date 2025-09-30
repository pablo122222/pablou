/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package colores;

/**
 *
 * @author CSU22
 */
public class ClasePlaneta {
    //A
    String nombre = "Tierra";
    int atmosfera = 101;
    String habitats = "Selva";
    int clima = 16;
    int habitantes = 8000000;
    
    //C
    public ClasePlaneta(){
    }
    //ME
    public int getAtm(){
        return atmosfera; 
    }
    public void setAtm(int atmosfera){
        this.atmosfera=atmosfera;
    }
    
    public String getName(){
        return nombre;
    }
    public void setName(String nombre){
        this.nombre=nombre; 
    
    }
    public String getHab(){
        return habitats;
    }
    public void setHab(String habitats){
        this.habitats = habitats;  
        
    }
    public int getCli(){
        return clima; 
    }
    public void setCli(int clima){
        this.clima=clima;
    }
     public int getHat(){
        return habitantes; 
    }
    public void setHat(int habitantes){
        this.habitantes=habitantes;
    }
    
    
    public void Girar(){
        System.out.println("Girando ando");
    }
    public void enfriar(){
        System.out.println("Enfriandome estoy");
    }
    public void calentar(){
        System.out.println("Calentandome estoy");
    }
    public void presion (){
        System.out.println("Aumentando la presion");
    }
    public void Día (){
        System.out.println("mostrando el sol");
    }
}
