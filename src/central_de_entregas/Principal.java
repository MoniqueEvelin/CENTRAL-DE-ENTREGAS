/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package central_de_entregas;

import java.util.Scanner;

public class Principal {
     
    static Scanner entrada = new Scanner(System.in);

    static Cliente[] cliente = new Cliente[50];
    static Entregador[] entregador = new Entregador[50];
    static Pedido[] pedido = new Pedido[50];

    public static void main(String[] args) {

        int opcao;

        System.out.println("============ CENTRAL DE ENTREGAS ============");

        do {

            System.out.println("\n1 - Cadastrar cliente");
            System.out.println("2 - Cadastrar entregador");
            System.out.println("3 - Registrar pedido");
            System.out.println("4 - Atribuir pedido a entregador");
            System.out.println("5 - Atualizar status do pedido");
            System.out.println("6 - Consultar pedidos");
            System.out.println("7 - Consultar clientes");
            System.out.println("8 - Consultar entregadores");
            System.out.println("9 - Remover cadastro");
            System.out.println("10 - Relatorio");
            System.out.println("0 - Sair");

            System.out.println("\nEscolha uma opcao:");
            opcao = entrada.nextInt();

            switch (opcao) {

                case 1:
                    cadastrarCliente();
                    break;

                case 2:
                    cadastrarEntregador();
                    break;

                case 3:
                    registrarPedido();
                    break;

                case 4:
                    atribuirPedido();
                    break;

                case 5:
                    atualizarStatus();
                    break;

                case 6:
                    consultarPedido();
                    break;

                case 7:
                    consultarCliente();
                    break;

                case 8:
                    consultarEntregador();
                    break;

                case 9:
                    removerCadastro(pedido);
                    break;

                case 10:
                    gerarRelatorio();
                    break;

                case 0:
                    System.out.println("Sistema encerrado!");
                    break;

                default:
                    System.out.println("Opcao invalida! Informe uma opcao valida.");
            }

        } while (opcao != 0);

        entrada.close();
    }

    // CADASTRAR CLIENTE

    public static void cadastrarCliente() {

        if (Cliente.getCont() < cliente.length) {

            System.out.println("Digite o codigo do cliente:");
            int codigo = entrada.nextInt();
            entrada.nextLine();

            System.out.println("Digite o nome:");
            String nome = entrada.nextLine();

            System.out.println("Digite o telefone:");
            String telefone = entrada.nextLine();

            System.out.println("Digite o endereco:");
            String endereco = entrada.nextLine();

            System.out.println("Escolha o tipo de cliente:");
            System.out.println("1 - Pessoa fisica");
            System.out.println("2 - Empresa");

            int escolha = entrada.nextInt();
            entrada.nextLine();

            if (escolha == 1) {

                System.out.println("Digite o CPF:");
                String cpf = entrada.nextLine();

                cliente[Cliente.getCont()] =
                        new PessoaFisica(codigo, nome, telefone, endereco, cpf);

                System.out.println("Cliente cadastrado com sucesso!");

            } else if (escolha == 2) {

                System.out.println("Digite o CNPJ:");
                String cnpj = entrada.nextLine();

                cliente[Cliente.getCont()] =
                        new Empresa(codigo, nome, telefone, endereco, cnpj);

                System.out.println("Cliente cadastrado com sucesso!");

            } else {

                System.out.println("Tipo de cliente invalido!");
            }

        } else {

            System.out.println("Limite de clientes atingido!");
        }
    }

    // CONSULTAR CLIENTES

    public static void consultarCliente() {

        if (Cliente.getCont() == 0) {
            System.out.println("Nenhum cliente cadastrado!");
            return;
        }

        for (int i = 0; i < Cliente.getCont(); i++) {

            System.out.println("\nCodigo: " + cliente[i].getCodigo());
            System.out.println("Nome: " + cliente[i].getNome());
            System.out.println("Telefone: " + cliente[i].getTelefone());
            System.out.println("Endereco: " + cliente[i].getEndereco());

            if (cliente[i] instanceof PessoaFisica) {

                PessoaFisica pf = (PessoaFisica) cliente[i];

                System.out.println("CPF: " + pf.getCpf());

            } else if (cliente[i] instanceof Empresa) {

                Empresa pj = (Empresa) cliente[i];

                System.out.println("CNPJ: " + pj.getCnpj());
            }
        }
    }

    // CADASTRAR ENTREGADOR

    public static void cadastrarEntregador() {

        if (Entregador.getContador() < entregador.length) {

            System.out.println("Digite o codigo do entregador:");
            int codigo = entrada.nextInt();
            entrada.nextLine();

            System.out.println("Digite o nome:");
            String nome = entrada.nextLine();

            System.out.println("Digite o telefone:");
            String telefone = entrada.nextLine();

            boolean disponivel = true;
            Entrega tipoEntrega = null;

            System.out.println("\nEscolha a modalidade do entregador:");
            System.out.println("1 - Moto");
            System.out.println("2 - Bicicleta");
            System.out.println("3 - Expressa");
            System.out.println("4 - Programada");

            int escolha = entrada.nextInt();

            if (escolha == 1) {

                tipoEntrega = new EntregaMoto(30, 120);

            } else if (escolha == 2) {

                tipoEntrega = new EntregaBicicleta(10, 180);

            } else if (escolha == 3) {

                tipoEntrega = new EntregaExpressa(20, 60);

            } else if (escolha == 4) {

                tipoEntrega = new EntregaProgramada(30, 240);

            } else {

                System.out.println("Modalidade invalida!");
                return;
            }

            entregador[Entregador.getContador()] =
                    new Entregador(codigo, nome, telefone, disponivel, tipoEntrega);

            System.out.println("Entregador cadastrado com sucesso!");

        } else {

            System.out.println("Limite de entregadores atingido!");
        }
    }

    // CONSULTAR ENTREGADORES

    public static void consultarEntregador() {

        if (Entregador.getContador() == 0) {
            System.out.println("Nenhum entregador cadastrado!");
            return;
        }

        for (int i = 0; i < Entregador.getContador(); i++) {

            System.out.println("\nCodigo: " + entregador[i].getCodigo());
            System.out.println("Nome: " + entregador[i].getNome());
            System.out.println("Telefone: " + entregador[i].getTelefone());
            System.out.println("Modalidade: " + entregador[i].getNomeTipoEntrega());

            if (entregador[i].isDisponivel()) {

                System.out.println("Situacao: Disponivel");

            } else {

                System.out.println("Situacao: Ocupado");
            }
        }
    }

    // REGISTRAR PEDIDO

    public static void registrarPedido() {

        if (Pedido.getCont() < pedido.length) {

            System.out.println("Digite o codigo do pedido:");
            int codigo = entrada.nextInt();
            entrada.nextLine();

            System.out.println("Digite a descricao do produto:");
            String descricao = entrada.nextLine();

            System.out.println("Digite o peso do produto:");
            double peso = entrada.nextDouble();
            entrada.nextLine();

            System.out.println("Informe o endereco de origem:");
            String origem = entrada.nextLine();

            System.out.println("Informe o endereco de destino:");
            String destino = entrada.nextLine();

            // Localizar cliente

            if (Cliente.getCont() == 0) {
                System.out.println("Nenhum cliente cadastrado!");
                return;
            }

            System.out.println("Informe o codigo do cliente:");
            int codigoCliente = entrada.nextInt();

            Cliente clienteEncontrado = null;

            for (int i = 0; i < Cliente.getCont(); i++) {

                if (cliente[i].getCodigo() == codigoCliente) {

                    clienteEncontrado = cliente[i];
                    break;
                }
            }

            if (clienteEncontrado == null) {

                System.out.println("Cliente nao encontrado!");
                return;
            }

            // Escolher modalidade de entrega

            Entrega tipoEntrega = null;
            boolean disponivel = false;
            int opcao;

            do {

                System.out.println("\nEscolha o tipo de entrega:");
                System.out.println("1 - Moto");
                System.out.println("2 - Bicicleta");
                System.out.println("3 - Expressa");
                System.out.println("4 - Programada");
                System.out.println("0 - Cancelar cadastro");

                opcao = entrada.nextInt();

                if (opcao == 0) {

                    System.out.println("Cadastro cancelado!");
                    return;

                } else if (opcao == 1) {

                    tipoEntrega = new EntregaMoto(30, 120);

                } else if (opcao == 2) {

                    tipoEntrega = new EntregaBicicleta(10, 180);

                } else if (opcao == 3) {

                    tipoEntrega = new EntregaExpressa(20, 60);

                } else if (opcao == 4) {

                    tipoEntrega = new EntregaProgramada(30, 240);

                } else {

                    System.out.println("Tipo de entrega invalido!");
                    continue;
                }

                // Verificar entregador disponivel

                disponivel = false;

                for (int i = 0; i < Entregador.getContador(); i++) {

                    if (entregador[i].isDisponivel()) {

                        if (opcao == 1 && entregador[i].getTipoEntrega() instanceof EntregaMoto) {

                            disponivel = true;

                        } else if (opcao == 2 && entregador[i].getTipoEntrega() instanceof EntregaBicicleta) {

                            disponivel = true;

                        } else if (opcao == 3 && entregador[i].getTipoEntrega() instanceof EntregaExpressa) {

                            disponivel = true;

                        } else if (opcao == 4 && entregador[i].getTipoEntrega() instanceof EntregaProgramada) {

                            disponivel = true;
                        }
                    }
                }

                if (disponivel==false) {

                    System.out.println("Nao existe entregador disponivel para essa modalidade!");
                    System.out.println("Escolha outra modalidade.");
                }

            } while (disponivel!=true);

            // Verificar peso e cadastrar pedido

            try {

                tipoEntrega.verificarPeso(peso);

                Pedido novoPedido = new Pedido(
                        codigo, descricao, peso, origem, destino,
                        tipoEntrega, clienteEncontrado);

                pedido[Pedido.getCont() - 1] = novoPedido;

                System.out.println("Pedido cadastrado com sucesso!");
                System.out.println("Valor do frete: R$ " + novoPedido.getFrete());

            } catch (PesoInvalidoException e) {

                System.out.println("Erro: " + e.getMessage());
                System.out.println("O pedido nao foi cadastrado.");
            }

        } else {

            System.out.println("Limite de cadastro de entregas atingido!");
        }
    }

    // CONSULTAR PEDIDOS

    public static void consultarPedido() {

        if (Pedido.getCont() == 0) {
            System.out.println("Nenhum pedido cadastrado!");
            return;
        }

        for (int i = 0; i < Pedido.getCont(); i++) {

            System.out.println("\nCodigo: " + pedido[i].getCodigo());
            System.out.println("Descricao: " + pedido[i].getDescricao());
            System.out.println("Peso: " + pedido[i].getPeso());
            System.out.println("Origem: " + pedido[i].getOrigem());
            System.out.println("Destino: " + pedido[i].getDestino());
            System.out.println("Cliente: " + pedido[i].getCliente().getNome());
           
            if (pedido[i].getTipoEntrega() instanceof EntregaMoto) {
                System.out.println("Modalidade: Moto");

            } else if (pedido[i].getTipoEntrega() instanceof EntregaBicicleta) {
                System.out.println("Modalidade: Bicicleta");

            } else if (pedido[i].getTipoEntrega() instanceof EntregaExpressa) {
                System.out.println("Modalidade: Expressa");

            } else if (pedido[i].getTipoEntrega() instanceof EntregaProgramada) {
                System.out.println("Modalidade: Programada");
}
            System.out.println("Status: " + pedido[i].getStatus());
            
            double frete = pedido[i].getFrete();

            double desconto = pedido[i].getCliente().calculaDesconto(pedido[i]);

            double valorFinal = frete - desconto;

            System.out.println("Frete: R$ " + frete);
            System.out.println("Desconto: R$ " + desconto);
            System.out.println("Valor final: R$ " + valorFinal);

            if (pedido[i].getEntregador() != null) {

                System.out.println("Entregador: " + pedido[i].getEntregador().getNome());

            } else {

                System.out.println("Entregador: Ainda nao atribuido");
            }
        }
    }
    
    
    public static void atribuirPedido() {

        System.out.println("Informe o codigo do pedido:");
        int codigoPedido = entrada.nextInt();

        boolean existe = false;
        int posicaoPedido = -1;

        for (int i = 0; i < Pedido.getCont(); i++) {

                if (codigoPedido == pedido[i].getCodigo()) {

                        existe = true;
                        posicaoPedido = i;
                        break;
                }
        }

        if (existe == false) {
                System.out.println("Codigo do pedido nao existe!");
                return;
        }

        System.out.println("Codigo do pedido: " + pedido[posicaoPedido].getCodigo());

        if (pedido[posicaoPedido].getEntregador() != null) {
                System.out.println("Esse pedido ja possui um entregador!");
                return;
        }

        boolean disponivel = false;
        
        for (int j = 0; j < Entregador.getContador(); j++){
                
                if (entregador[j].isDisponivel()) {
                    
                        if(pedido[posicaoPedido].getTipoEntrega() instanceof EntregaMoto && entregador[j].getTipoEntrega() 
                        instanceof EntregaMoto){
              
                                System.out.println("Entregador compativel com a modalidade.");
                
                                disponivel= true;
               
                                pedido[posicaoPedido].setEntregador(entregador[j]);
                                entregador[j].setDisponivel(false);
                
                                System.out.println("Entregador atribuido com sucesso!");
                                System.out.println("Nome: " + entregador[j].getNome());
                                break;
                        }
                
                        if (pedido[posicaoPedido].getTipoEntrega() instanceof EntregaBicicleta && entregador[j].getTipoEntrega() 
                        instanceof EntregaBicicleta){
              
                                System.out.println("Entregador compativel com a modalidade.");
                
                                disponivel= true;
               
                                pedido[posicaoPedido].setEntregador(entregador[j]);
                                entregador[j].setDisponivel(false);
                
                                System.out.println("Entregador atribuido com sucesso!");
                                System.out.println("Nome: " + entregador[j].getNome());
                                break;
                        }
                
                        if (pedido[posicaoPedido].getTipoEntrega() instanceof EntregaExpressa && entregador[j].getTipoEntrega() 
                        instanceof EntregaExpressa){
              
                                System.out.println("Entregador compativel com a modalidade.");
                
                                disponivel= true;
               
                                pedido[posicaoPedido].setEntregador(entregador[j]);
                                entregador[j].setDisponivel(false);
                
                                System.out.println("Entregador atribuido com sucesso!");
                                System.out.println("Nome: " + entregador[j].getNome());
                                break;
                        }
                        
                        if (pedido[posicaoPedido].getTipoEntrega() instanceof EntregaProgramada && entregador[j].getTipoEntrega() 
                        instanceof EntregaProgramada){
              
                                System.out.println("Entregador compativel com a modalidade.");
                
                                disponivel= true;
               
                                pedido[posicaoPedido].setEntregador(entregador[j]);
                                entregador[j].setDisponivel(false);
                
                                System.out.println("Entregador atribuido com sucesso!");
                                System.out.println("Nome: " + entregador[j].getNome());
                                break;
                        }
                }
        }       
                if  (disponivel== false){
                        System.out.println("Nao existe entregador disponivel e compativel!");
                }
    }
    
    public static void atualizarStatus(){
        
        System.out.println("Informe o codigo do pedido: ");
        int codigoPedido= entrada.nextInt();
         int posicaoPedido = -1;
         
               for (int i=0; i<Pedido.getCont(); i++){
                              
                        if (codigoPedido== pedido[i].getCodigo()){
                                
                                posicaoPedido = i; 
                                if (pedido[posicaoPedido].getStatus().equals("Pendente")  && pedido[posicaoPedido].getEntregador()==null){
                                        System.out.println("Não é permitido mudar o status, pois ainda não tem um entegador para o envio.");
                                }
                
                                else if (pedido[posicaoPedido].getStatus().equals("Pendente") && pedido[posicaoPedido].getEntregador()!=null){
                                        pedido[posicaoPedido].setStatus("Pedido em transito");
                                        
                                        System.out.println("Status atualizado para 'Em Transito'");
                                }
                                
                                else if(pedido[posicaoPedido].getStatus().equals("Pedido em transito")){
                                    pedido[posicaoPedido].setStatus("Pedido entregue");
                                    pedido[posicaoPedido].getEntregador().setDisponivel(true);  
                                    
                                    System.out.println("Status atualizado para pedido entregue");
                                }
                        }
                }
               
                if (posicaoPedido == -1) {
                        System.out.println("Codigo do pedido nao encontrado!");
                }
        }
    
    public static void removerCadastro (Pedido pedidos[]){
        
        if (Pedido.getCont() == 0) {
                System.out.println("Nenhum pedido cadastrado!");
                return;
        }

        System.out.println("Informe o codigo do pedido que deseja remover: ");
         int opcao = entrada.nextInt();

        boolean removido = false;
        int posicao = -1;
        int cont = Pedido.getCont();

        // Procurando o pedido pelo codigo
        for (int i = 0; i < cont; i++) {

                if (opcao == pedidos[i].getCodigo()) {
                        posicao = i;
                        removido = true;
                        break;
                }
        }

        // Verificando se o pedido foi encontrado
        if (removido == false) {
                System.out.println("Pedido nao encontrado!");
                return;
        }

         // Verificando se o pedido esta em transito
        if (pedidos[posicao].getStatus().equals("Pedido em transito")) {
            System.out.println("Nao e permitido remover um pedido em transito!");
            return;
        }

        // Liberando o entregador, caso exista um associado ao pedido
        if (pedidos[posicao].getEntregador() != null) {
                pedidos[posicao].getEntregador().setDisponivel(true);
        }

        // Reorganizando o vetor
        for (int j = posicao; j < cont - 1; j++) {

                pedidos[j] = pedidos[j + 1];
    }

        // Limpando a ultima posicao ocupada
        pedidos[cont - 1] = null;

        // Atualizando o contador
        Pedido.decrementarCont();

        System.out.println("Pedido removido com sucesso!");
    }
    
    public static void gerarRelatorio(){
        
        int pendentes = 0;
        int emTransito = 0;
        int entregues = 0;
        double totalFretes = 0;

        for (int i = 0; i < Pedido.getCont(); i++) {

                if (pedido[i].getStatus().equals("Pendente")) {
                        pendentes++;
                }
                
                else if (pedido[i].getStatus().equals("Pedido em transito")) {
                        emTransito++;
                }
        
                else if (pedido[i].getStatus().equals("Pedido entregue")) {
                        entregues++;
                }

        double frete = pedido[i].getFrete();
        double desconto = pedido[i].getCliente().calculaDesconto(pedido[i]);

        totalFretes += frete - desconto;
    }

        System.out.println("\n========== RELATORIO DE ENTREGAS ==========");
        System.out.println("Pedidos pendentes: " + pendentes);
        System.out.println("Pedidos em transito: " + emTransito);
        System.out.println("Pedidos entregues: " + entregues);
        System.out.println("Total de fretes: R$ " + totalFretes);
        System.out.println("===========================================");

    }
}