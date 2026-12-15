/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package central_de_entregas;

public abstract class Entrega {
    protected double pesoMax;
    protected int prazoMin;
 
    public Entrega (double pesoMax, int prazoMin){
        this.pesoMax= pesoMax;
        this.prazoMin= prazoMin;
    }
    
    public void verificarPeso (double  peso) throws PesoInvalidoException{
      
        if(peso>pesoMax){
            throw new PesoInvalidoException("Peso acima do limite permitido.");
        }
    }
    public abstract double calculaFrete(double  peso);
}
