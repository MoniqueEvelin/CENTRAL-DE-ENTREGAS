/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package central_de_entregas;

public class Empresa extends Cliente {
    private String cnpj;
    
    public Empresa (int codigo, String nome, String tel, String end, String cnpj){
        super (codigo, nome, tel, end);
        
        this.cnpj= cnpj;
       }
    
    public String getCnpj(){
        return this.cnpj;
    }
    
    @Override
    public double calculaDesconto(Pedido pedido){
        return pedido.getFrete() * 10/100;
    }
}
