/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package central_de_entregas;

public class Entregador {
    private int codigo;
    private String nome;
    private String telefone;
    private boolean disponivel;
    private Entrega tipoEntrega;
    private String nomeTipoEntrega;
    private static int cont=0;
    
    public Entregador (int codigo, String nome, String tel, boolean disponivel, Entrega tipoEntrega){
        this.codigo= codigo;
        this.nome= nome;
        this.telefone= tel;
        this.disponivel= disponivel;
        this.tipoEntrega= tipoEntrega;
        
        if (tipoEntrega instanceof EntregaMoto) {
                this.nomeTipoEntrega = "Moto";
                        
        } else if (tipoEntrega instanceof EntregaBicicleta) {
                this.nomeTipoEntrega = "Bicicleta";
                        
        } else if (tipoEntrega instanceof EntregaExpressa) {
                this.nomeTipoEntrega = "Expressa";
                        
        } else if (tipoEntrega instanceof EntregaProgramada) {
                this.nomeTipoEntrega = "Programada";
        }

        cont++;
    }        
    
    public String getNomeTipoEntrega() {
        return nomeTipoEntrega;
    }
    
    public int getCodigo(){
        return this.codigo;
    }
    
    public String getNome(){
        return this.nome;
    }
    
    public String getTelefone(){
        return this.telefone;
    }
    
    public boolean isDisponivel(){
        return this.disponivel;
    }
    
    public Entrega getTipoEntrega(){
        return tipoEntrega;
    }
    
    public void setNome(String nome){
        this.nome= nome;
    }
  
    public void setTelefone(String tel){
        this.telefone= tel;
    }
    
    public void setDisponivel(boolean disponivel){
        this.disponivel= disponivel;
    }
    
    public static int getContador(){
        return cont;
    }
}
