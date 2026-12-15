/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package central_de_entregas;

public class PessoaFisica extends Cliente {
    private String cpf;
    
    public PessoaFisica(int codigo, String nome, String tel, String end, String cpf){
        super (codigo, nome, tel, end);
        this.cpf= cpf;
    }
    
    public String getCpf(){
        return cpf;
    }
    
    @Override
    public double calculaDesconto (Pedido pedido){
        return 0;
    }
}
