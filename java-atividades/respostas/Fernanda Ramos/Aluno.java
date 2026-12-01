public class Aluno {

    String nome;
    int idade;
    String curso;
    String matricula;
    double nota1;
    double nota2;


/// Método da atividade 2
    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Curso: " + curso);
        System.out.println("Matrícula: " + matricula);
        System.out.println("----------------------------");
    }

    
/// Métodos da atividade 7
    public double calcularMedia() {
        return (nota1 + nota2) / 2;
    }

    public void exibirResultado() {
        double media = calcularMedia();

        System.out.println("Aluno: " + nome);
        System.out.printf("Média: %.2f%n", media);

        if (media >= 7.0) {
            System.out.println("Situação: Aprovado");
        } else {
            System.out.println("Situação: Reprovado");
        }

        System.out.println("----------------------------");
    }
}