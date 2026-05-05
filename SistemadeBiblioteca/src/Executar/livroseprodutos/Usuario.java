package Executar.livroseprodutos;

import java.util.ArrayList;

public class Usuario {
    public String nome;
    public int idade;
    public boolean usuarioverificar ;
    public ArrayList<String> livrosEmprestados = new ArrayList<>();

    public void exibirusuario() {
        System.out.println("Dados do usuário:");
        System.out.println("Nome: " + nome + " | Idade: " + idade);
        if (livrosEmprestados.isEmpty()) {
            System.out.println("Nenhum livro emprestado.");
        } else {
            System.out.println("Livros emprestados:");
            for (int i = 0; i < livrosEmprestados.size(); i++) {
                System.out.println("- " + livrosEmprestados.get(i));
            }
        }
    }
}