package Executar.livroseprodutos;

public class livros {
    public String titulo;
    public String autor;
    public int anoPublicacao;
    public Boolean disponivel = false;


    public  void Exibirinfo() {

        System.out.println(titulo  + "("  + autor + "," + anoPublicacao + ")");
    }
}
