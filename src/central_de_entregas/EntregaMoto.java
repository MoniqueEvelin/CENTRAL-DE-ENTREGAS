/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package central_de_entregas;

public class EntregaMoto extends Entrega implements Entregavel{
    
    public EntregaMoto (double pesoMax, int prazoMin){
        
        super (pesoMax, prazoMin);  
    }
    
    @Override
    public double  calculaFrete (double peso){
        double freteFinal= 7 + peso * 2;
        return freteFinal;
    }
    
    @Override
    public void realizarEntrega(){
        System.out.println("Entrega realizada de moto.");
    }  
}
