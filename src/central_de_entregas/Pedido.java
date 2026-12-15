/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package central_de_entregas;

public class Pedido {
    private int codigo;
    private String descricao;
    private double peso;
    private String endOrigem;
    private String endDestino;
    private Entrega tipoEntrega;
    private String status;
    private Cliente cliente;
    private Entregador entregador;
    private static int cont=0;
   
    public Pedido (int codigo, String descricao, double peso, String origem, String destino, Entrega tipoEntrega, 
        Cliente cliente){
        
        this.codigo= codigo;
        this.descricao= descricao;
        this.peso= peso;
        this.endOrigem= origem;
        this.endDestino= destino;
        this.tipoEntrega= tipoEntrega;
        this.status= "Pendente";
        this.cliente= cliente;
        this.entregador = null;
        cont++;
    }
    
    public static void decrementarCont() {
        cont--;
    }
    
    public double getFrete() {
        return this.tipoEntrega.calculaFrete(this.peso);
    }
    
    public Entregador getEntregador() {
        return this.entregador;
    }

    public void setEntregador(Entregador entregador) {
        this.entregador = entregador;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    public int getCodigo(){
        return this.codigo;
    }

    
    public String getDescricao(){
        return this.descricao;
    }
    
    public double getPeso(){
        return this.peso; 
    }
    
    public String getOrigem(){
        return this.endOrigem;
    }
    
    public String getDestino(){
        return this.endDestino;
    }
    
    public Entrega getTipoEntrega(){
        return this.tipoEntrega;
    }
    
    public String getStatus(){
        return this.status;
    }
    
    public Cliente getCliente(){
        return this.cliente;
    }
    
    public static int getCont(){
        return cont;
    }
}
