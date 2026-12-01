public class Carro {
     String modelo;
    String marca;
    int ano;
    boolean ligado = false;

    public void ligar() {
        if (ligado) {
            System.out.println(modelo + " já está ligado.");
        } else {
            ligado = true;
            System.out.println(modelo + " foi ligado.");
        }
    }

    public void desligar() {
        if (ligado) {
            ligado = false;
            System.out.println(modelo + " foi desligado.");
        } else {
            System.out.println(modelo + " já está desligado.");
        }
    }

    public void exibirInformacoes() {
        System.out.println("Modelo: " + modelo);
        System.out.println("Marca: " + marca);
        System.out.println("Ano: " + ano);
        System.out.println("Status: " + (ligado ? "Ligado" : "Desligado"));
        System.out.println("----------------------------");
    }
}
