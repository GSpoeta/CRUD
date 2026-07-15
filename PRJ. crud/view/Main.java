package view;

import java.util.ArrayList;
import java.util.Scanner;
import controller.CarroController;
import model.Carro;
import util.BancoUtils;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BancoUtils.criarTabela();

        CarroController controller = new CarroController();

        int opcao;

        do {

            System.out.println("\n================================");
            System.out.println("  VELOZES E FURIOSOS - TOKYO DRIFT");
            System.out.println("       SISTEMA DE CARROS");
            System.out.println("================================");

            System.out.println("1 - Cadastrar carro");
            System.out.println("2 - Atualizar cadastro");
            System.out.println("3 - Remover carro");
            System.out.println("4 - Listar carros");
            System.out.println("5 - Corrida");
            System.out.println("0 - Sair");

            System.out.print("\nEscolha: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch(opcao){

                case 1:
                    
                    System.out.print("ID do carro: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Modelo do carro: ");
                    String modelo = sc.nextLine();

                    System.out.print("Piloto: ");
                    String piloto = sc.nextLine();


                    System.out.print("Ano: ");
                    int ano = sc.nextInt();
                    sc.nextLine();


                    System.out.print("Quantidade de CV: ");
                    int cavalos = sc.nextInt();
                    sc.nextLine();


                    System.out.print("Motor: ");
                    String motor = sc.nextLine();


                    System.out.print("Cor: ");
                    String cor = sc.nextLine();


                    controller.cadastrarCarro(
                          id,
                          modelo,
                          piloto,
                          ano,
                          cavalos,
                          motor,
                          cor
                    );
                    break;

               case 2:

              System.out.print("ID atual do carro: ");
                  int idAtualizar = sc.nextInt();
                  sc.nextLine();

                  System.out.print("Novo ID: ");
                  int novoId = sc.nextInt();
                  sc.nextLine();


                  System.out.print("Novo modelo: ");
                  String novoModelo = sc.nextLine();


                  System.out.print("Novo piloto: ");
                  String novoPiloto = sc.nextLine();


                   System.out.print("Novo ano: ");
                   int novoAno = sc.nextInt();
                     sc.nextLine();


                  System.out.print("Nova quantidade de CV: ");
                   int novosCavalos = sc.nextInt();
                  sc.nextLine();


                    System.out.print("Novo motor: ");
                    String novoMotor = sc.nextLine();


                    System.out.print("Nova cor: ");
                    String novaCor = sc.nextLine();



                      controller.atualizarCarro(
                      idAtualizar,
                      novoId,
                      novoModelo,
                      novoPiloto,
                      novoAno,
                      novosCavalos,
                      novoMotor,
                      novaCor
                );


    break;

               case 3:

                       System.out.print(
                               "ID do carro para remover: "
                        );

                       int idRemover = sc.nextInt();
                       sc.nextLine();

                       controller.removerCarro(idRemover);

                      break;
                case 4:

                    ArrayList<Carro> carros =
                            controller.listarCarros();

                    System.out.println(
                            "\n===== CARROS CADASTRADOS ====="
                    );

                    if(carros.isEmpty()){

                        System.out.println(
                                "Nenhum carro cadastrado."
                        );

                    }else{

                        for(Carro c : carros){

                            System.out.println(c);
                            System.out.println("--------------------");
                        }
                    }
                    break;

                case 5:

                    ArrayList<Carro> lista =
                            controller.listarCarros();

                    if(lista.size() < 2){

                        System.out.println(
                                "É necessário ter pelo menos 2 carros cadastrados!"
                        );
                        break;
                    }
                    ArrayList<Carro> participantes =
                            new ArrayList<>();

                    System.out.println(
                            "\n===== CORRIDA TOKYO DRIFT ====="
                    );

                    System.out.println(
                            "Digite o nome dos carros participantes."
                    );

                    System.out.println(
                            "Digite 'fim' para iniciar a corrida."
                    );

                    while(true){

                        System.out.print(
                                "Carro: "
                        );
                        String nome =
                                sc.nextLine();

                        if(nome.equalsIgnoreCase("fim")){

                            break;

                        }

                        boolean encontrado = false;

                        for(Carro c : lista){

                            if(c.getModelo()
                                    .equalsIgnoreCase(nome)){

                                participantes.add(c);

                                encontrado = true;

                                System.out.println(
                                        c.getModelo()
                                        + " entrou na corrida!"
                                );

                                break;
                            }
                        }
                        if(!encontrado){

                            System.out.println(
                                    "Carro não encontrado!"
                            );
                        }
                    }

                    if(participantes.size() < 2){

                        System.out.println(
                                "Escolha pelo menos 2 carros!"
                        );

                        break;

                    }

                    Carro vencedor =
                            participantes.get(0);

                    System.out.println(
                            "\n🏁 CORRIDA INICIADA!"
                    );

                    for(Carro c : participantes){

                        System.out.println(
                                c.getModelo()
                                + " - "
                                + c.getCavalos()
                                + " CV"
                        );

                        if(c.getCavalos()
                                > vencedor.getCavalos()){

                            vencedor = c;
                        }
                    }

                    System.out.println(
                            "\n🏆 VENCEDOR:"
                    );

                    System.out.println(
                            vencedor.getModelo()
                            + " venceu com "
                            + vencedor.getCavalos()
                            + " CV!"
                    );

                    break;

                case 0:

                    System.out.println(
                            "Encerrando sistema..."
                    );

                    break;

                default:

                    System.out.println(
                            "Opção inválida!"
                    );
            }
        }while(opcao != 0);
        sc.close();
    }
}