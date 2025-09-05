import java.util.Scanner;

         // Programa Principal
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TabelaHash tabela = new TabelaHash(10);

        int opcao;
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Inserir pessoa");
            System.out.println("2 - Inserir 30 pessoas aleatorias");
            System.out.println("3 - Buscar por CPF");
            System.out.println("4 - Excluir pessoa");
            System.out.println("5 - Imprimir tabela");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("CPF: ");
                    String cpf = sc.nextLine();
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Idade: ");
                    int idade = sc.nextInt();
                    sc.nextLine();
                    tabela.inserir(new Pessoa(cpf, nome, idade));

                    System.out.println();
                    System.out.println("---------------------");

                    break;

                case 2:
                    tabela.inserirPessoasAutomaticamente();
                    System.out.println("---------------------");
                    break;

                case 3:
                    System.out.print("Digite CPF para busca: ");
                    cpf = sc.nextLine();
                    Pessoa p = tabela.buscar(cpf);
                    if (p != null) {
                        System.out.println(" Encontrado: " + p);
                    } else {
                        System.out.println("Não encontrado!");
                    }
                    break;

                case 4:
                            System.out.print("Digite CPF para exclusão: ");
                            cpf = sc.nextLine();
                            if (tabela.excluir(cpf)) {
                                System.out.println("Excluido com sucesso!");
                            } else {
                                System.out.println("CPF não encontrado!");
                            }

                            System.out.println();
                            System.out.println("---------------------");

                            break;

                        case 5:
                            tabela.imprimirTabela();

                            System.out.println();
                            System.out.println("---------------------");

                            break;

                        case 0:
                            System.out.println("Encerrando...");
                            break;

                        default:
                            System.out.println("Opção invalida!");

                    }
            }while (opcao != 0) ;
            sc.close();
    }
}