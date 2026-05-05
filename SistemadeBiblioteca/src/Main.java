import Executar.livroseprodutos.Usuario;
import Executar.livroseprodutos.livros;
import Executar.livroseprodutos.Cadastrolivro;

import java.util.Scanner;
import java.util.ArrayList;

 public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Usuario usuario = new Usuario();
        Cadastrolivro cadastrolivro = new Cadastrolivro();
        ArrayList<livros> LIVROS = new ArrayList<>();

        while (true) {
            System.out.println("0 - Livros Disponíveis  1 - Usuário  2 - pegar um livro  3 - devolver livro"
                    + "  4 - cadastro de ivro  5 - sair ");
            int opcao = scanner.nextInt();

            if (opcao == 0) {

                System.out.println("Livros disponíveis: ");
                for (int i = 0; i < LIVROS.size(); i++) {
                    if (LIVROS.get(i).disponivel == true) {
                        LIVROS.get(i).Exibirinfo();
                    }

                }

            } else if (opcao == 1) {
                System.out.println("0 - cadastro  1 - dados do usuario  2 - voltar");
                int opcao2 = scanner.nextInt();
                scanner.nextLine();
                if (opcao2 == 0) {
                    System.out.println("Seu Nome: ");
                    String nome = scanner.nextLine();
                    System.out.println("Seu Idade: ");
                    int idade = scanner.nextInt();
                    usuario.nome = nome;
                    usuario.idade = idade;
                    usuario.usuarioverificar = true;
                } else if (opcao2 == 1) {
                    if(usuario.usuarioverificar == true)  {
                        usuario.exibirusuario();
                    }
                    else{
                        System.out.println("Crie o seu cadastro primeiro.");
                    }
                }else if (opcao2 == 2) {
                    continue;
                }

            } else if (opcao == 2) {
                if (usuario.usuarioverificar == true) {
                    System.out.println("usuário " + usuario.nome + " Escolha o livro que deseja pegar: ");
                    String escolhalivro = scanner.next();

                    for (int i = 0; i < LIVROS.size(); i++) {
                        if (escolhalivro.equals(LIVROS.get(i).titulo)) {
                            System.out.println(LIVROS.get(i).titulo + "(" + LIVROS.get(i).autor + "," + LIVROS.get(i).anoPublicacao + ")");
                            System.out.println("É este livro que deseja pegar: ");
                            String opcao3 = scanner.next();

                            if (opcao3.toLowerCase().equals("sim")) {
                                LIVROS.get(i).disponivel = false;
                                usuario.livrosEmprestados.add(LIVROS.get(i).titulo);
                                System.out.println("alugado com sucesso.");
                            } else {
                                continue;
                            }
                        }
                        else{
                            continue;
                        }
                    }
                } else {
                    System.out.println("faça o seu cadastro primeiro.");
                }

            } else if (opcao == 3) {
                if (usuario.usuarioverificar == true) {
                    System.out.println("usuário " + usuario.nome + " Escolha o livro que deseja devolver: ");
                    String escolhalivro2 = scanner.next();
                    for (int i = 0; i < LIVROS.size(); i++) {
                        if (escolhalivro2.equals(LIVROS.get(i).titulo)) {
                            System.out.println(LIVROS.get(i).titulo + "(" + LIVROS.get(i).autor + "," + LIVROS.get(i).anoPublicacao + ")");
                            System.out.println("É este livro que deseja devolver: ");
                            String opcao3 = scanner.next();

                            if (opcao3.toLowerCase().equals("sim")) {
                                LIVROS.get(i).disponivel = true;
                                usuario.livrosEmprestados.remove(LIVROS.get(i).titulo);
                                System.out.println("Devolvido com sucesso!");
                            } else {
                                continue;
                            }
                        }
                    }
                }
                else{
                    System.out.println("Crie o seu cadastro primeiro.");
                }


            } else if (opcao == 4) {

                livros novoLivros = new livros();
                cadastrolivro.cadastrodelivro(novoLivros);
                LIVROS.add(novoLivros);

            } else if (opcao == 5) {
                break;
            }
            else if(opcao > 5){
                System.out.println("digite uma opção existente.");
            }
        }
    }
 }