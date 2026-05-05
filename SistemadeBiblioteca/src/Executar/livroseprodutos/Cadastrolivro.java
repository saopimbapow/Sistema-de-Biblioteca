package Executar.livroseprodutos;
import java.util.Scanner;

public class Cadastrolivro {
    public void cadastrodelivro(livros Livros) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o Título do livro: ");
        String titulo = scanner.nextLine();
        System.out.println("Digite o nome do Autor: ");
        String autor = scanner.nextLine();
        System.out.println("Digite o ano: ");
        int ano = scanner.nextInt();

        Livros.titulo = titulo;
        Livros.autor = autor;
        Livros.anoPublicacao = ano;
        Livros.disponivel = true;
    }
}