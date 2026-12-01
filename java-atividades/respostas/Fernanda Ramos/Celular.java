public class Celular {
    
    String marca;
    String modelo;
    int bateria;

    public void ligar() {
        if (bateria > 0) {
            System.out.println(modelo + " foi ligado.");
        } else {
            System.out.println("Bateria descarregada.");
        }
    }

    public void carregarBateria() {
        bateria = 100;
        System.out.println(modelo + " está totalmente carregado.");
    }

    public void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Bateria: " + bateria + "%");
        System.out.println("----------------------------");
    }
}
