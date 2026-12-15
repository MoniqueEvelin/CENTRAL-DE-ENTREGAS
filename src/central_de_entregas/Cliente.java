/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package central_de_entregas;

public abstract class Cliente {
    private int codigo;
    protected String nome;
    private String telefone;
    private String endereco;
    public static int cont=0;
    
   public Cliente(int codigo, String nome, String tel, String end){
       this.codigo= codigo;
       this.nome= nome;
       this.telefone= tel;
       this.endereco= end;
       cont++;
   }
   
   public abstract double calculaDesconto(Pedido pedido);
   
   public int getCodigo(){
       return this.codigo;
   }
   
    public String getNome(){
       return this.nome;
   }
   public String getTelefone(){
       return this.telefone;
   }
   
   public String getEndereco(){
       return this.endereco;
   }
   
   public static int getCont(){
       return cont;
   }
}
