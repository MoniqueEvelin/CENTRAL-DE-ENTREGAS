/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package central_de_entregas;

public class EntregaBicicleta extends Entrega implements Entregavel {
    
    public EntregaBicicleta (double pesoMax, int prazoMin){
        super (pesoMax, prazoMin);
    }
    
    @Override
    public double calculaFrete (double peso){
        
            double freteFinal= 4 + peso * 1;
            return freteFinal;        
        }
    
    @Override
    public void realizarEntrega (){
        System.out.println("Entrega efetuada de  bicicleta.");
    }
}
