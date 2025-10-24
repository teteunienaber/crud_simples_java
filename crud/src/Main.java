import util.Pessoas;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Pessoas> lista = new ArrayList<>();

        char opcao;

        while (true){
            System.out.println("Menu principal");
            System.out.println("1-Adicionar cadastro");
            System.out.println("2-Remover cadastro");
            System.out.println("3-Editar cadastro");
            System.out.println("4-sair");

            System.out.println("Digite a opção que deseja: ");
            int menu = sc.nextInt();
            sc.nextLine();

            if (menu == 1){
                do {
                    System.out.println("digite o nome: ");
                    String nome = sc.nextLine();
                    System.out.println("digite o cpf: ");
                    String cpf = sc.nextLine();
                    lista.add(new Pessoas(nome,cpf));

                    System.out.println("deseja adicionar outro cadastro? ");
                    opcao = sc.next().toLowerCase().charAt(0);

                } while (opcao == 's');
            } // fim if menu == 1

            else if (menu == 2) {
                do {
                    if (lista.isEmpty()) {
                        System.out.println("lista vazia");
                        break;
                    } else {
                        System.out.println("a lista tem elemento");
                    }

                    System.out.println("digite o numero do indice do cadastro que deseja remover: ");
                    int remover_cadastro = sc.nextInt();

                    if (remover_cadastro >= 0 && remover_cadastro < lista.size()) {
                        lista.remove(remover_cadastro);
                        System.out.println("cadastro removido com sucesso!");
                    } else {
                        System.out.println("indice digitado invalido");
                    }

                    System.out.println("deseja remover outro cadastro? ");
                    opcao = sc.next().toLowerCase().charAt(0);

                } while (opcao == 's');
            } // fim menu == 2

            else if (menu == 3){
                opcao = 'n';
                do {
                    if (lista.isEmpty()) {
                        System.out.println("lista vazia");
                        break;
                    }

                    System.out.println("digite qual opção deseja editar 1-nome 2-cpf: ");
                    int cadastro_editar = sc.nextInt();

                    System.out.println("digite indice do cadastro que deseja editar: ");
                    int indice_cadastro = sc.nextInt();
                    sc.nextLine(); // limpar buffer

                    if (cadastro_editar == 1) {
                        if (indice_cadastro >= 0 && indice_cadastro < lista.size()) {
                            System.out.println("digite o novo nome: ");
                            String novo_nome = sc.nextLine();
                            lista.get(indice_cadastro).setNome(novo_nome);
                            System.out.println("Nome atualizado!");
                        } else {
                            System.out.println("Índice inválido!");
                        }
                    }
                    else if (cadastro_editar == 2) {
                        if (indice_cadastro >= 0 && indice_cadastro < lista.size()) {
                            System.out.println("digite o novo CPF: ");
                            String novo_cpf = sc.nextLine();
                            lista.get(indice_cadastro).setCpf(novo_cpf);
                            System.out.println("CPF atualizado!");
                        } else {
                            System.out.println("Índice inválido!");
                        }
                    }
                    else {
                        System.out.println("Opção inválida! Digite 1 ou 2.");
                    }

                    System.out.println("deseja editar outro cadastro? ");
                    opcao = sc.next().toLowerCase().charAt(0);

                } while (opcao == 's');
            } // fim menu == 3

            else if (menu == 4){
                System.out.println("obrigado, volte sempre!");
                break;
            }
        }
    }
}
