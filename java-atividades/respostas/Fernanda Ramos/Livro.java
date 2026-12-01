public class Livro {

    String titulo;
    String autor;
    int numeroPaginas;

    public void abrirLivro() {
        System.out.println("O livro " + titulo + " foi aberto.");
    }

    public void fecharLivro() {
        System.out.println("O livro " + titulo + " foi fechado.");
    }

    public void mostrarDetalhes() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Número de páginas: " + numeroPaginas);
        System.out.println("----------------------------");
    }
}