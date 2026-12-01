/// Atividade 1 - Conta Bancária
public class Main {

    public static void main(String[] args) {

        
        ContaBancaria minhaConta = new ContaBancaria();

        minhaConta.titular = "Fernanda Ramos";
        minhaConta.numeroConta = "2026-01";
        minhaConta.saldo = 1500.00;

        System.out.println("Titular: " + minhaConta.titular);
        System.out.println("Conta: " + minhaConta.numeroConta);

        minhaConta.exibirSaldo();
        minhaConta.depositar(750.00);
        minhaConta.sacar(320.00);
        minhaConta.exibirSaldo();
    



///Atividade 2 — Cadastro de Alunos

        Aluno aluno1 = new Aluno();

        aluno1.nome = "Fernanda Ramos";
        aluno1.idade = 22;
        aluno1.curso = "Análise e Desenvolvimento de Sistemas";
        aluno1.matricula = "2026001";

        // Cadastro do segundo aluno
        Aluno aluno2 = new Aluno();

        aluno2.nome = "Icaro Silva";
        aluno2.idade = 24;
        aluno2.curso = "Ciência da Computação";
        aluno2.matricula = "2026002";

        // Cadastro do terceiro aluno
        Aluno aluno3 = new Aluno();

        aluno3.nome = "Laura Anna";
        aluno3.idade = 20;
        aluno3.curso = "Inteligência Artificial";
        aluno3.matricula = "2026003";

        // Exibição dos dados
        aluno1.exibirDados();
        aluno2.exibirDados();
        aluno3.exibirDados();
    



/// Atividade 3 - Cadastro de Veículos

        Carro carro1 = new Carro();

        carro1.modelo = "911 GT3 RS";
        carro1.marca = "Porsche";
        carro1.ano = 2025;

        Carro carro2 = new Carro();

        carro2.modelo = "M4 Competition";
        carro2.marca = "BMW";
        carro2.ano = 2026;

        // Operações do primeiro carro
        carro1.exibirInformacoes();
        carro1.ligar();
        carro1.ligar();
        carro1.desligar();
        carro1.exibirInformacoes();

        // Operações do segundo carro
        carro2.exibirInformacoes();
        carro2.ligar();
        carro2.ligar();
        carro2.desligar();
        carro2.exibirInformacoes();




/// Atividade 4 - Sistema de Produtos

        Produto produto1 = new Produto("MacBook Pro", 15000.00, 5);
        Produto produto2 = new Produto("iPhone 16", 5500.00, 10);
        Produto produto3 = new Produto("AirPods Pro", 1800.00, 15);

        // Exibição dos produtos
        produto1.exibirProduto();
        produto2.exibirProduto();
        produto3.exibirProduto();

        // Aplicação dos descontos
        produto1.aplicarDesconto(10);
        produto1.exibirProduto();

        produto2.aplicarDesconto(15);
        produto2.exibirProduto();

        produto3.aplicarDesconto(20);
        produto3.exibirProduto();




/// Atividade 5 - Cadastro de Celulares

        Celular celular1 = new Celular();

        celular1.marca = "Apple";
        celular1.modelo = "iPhone 17 Pro Max";
        celular1.bateria = 25;

        Celular celular2 = new Celular();

        celular2.marca = "Samsung";
        celular2.modelo = "Galaxy S26 Ultra";
        celular2.bateria = 40;

        // Exibição das informações
        celular1.exibirInformacoes();
        celular2.exibirInformacoes();

        // Ligando os aparelhos
        celular1.ligar();
        celular2.ligar();

        // Carregamento das baterias
        celular1.carregarBateria();
        celular2.carregarBateria();

        // Exibição das informações atualizadas
        celular1.exibirInformacoes();
        celular2.exibirInformacoes();




/// Atividade 6 - Cadastro de Animais

        Cachorro cachorro1 = new Cachorro();

        cachorro1.nome = "Kaya";
        cachorro1.raca = "Husky Siberiano";
        cachorro1.idade = 2;

        Cachorro cachorro2 = new Cachorro();

        cachorro2.nome = "Apolo";
        cachorro2.raca = "Pastor Alemão";
        cachorro2.idade = 4;

        Cachorro cachorro3 = new Cachorro();

        cachorro3.nome = "Athena";
        cachorro3.raca = "Golden Retriever";
        cachorro3.idade = 3;

        // Execução dos métodos
        cachorro1.exibirDados();
        cachorro1.latir();
        cachorro1.brincar();

        cachorro2.exibirDados();
        cachorro2.latir();
        cachorro2.brincar();

        cachorro3.exibirDados();
        cachorro3.latir();
        cachorro3.brincar();




/// Atividade 7 - Alunos e Notas

        Aluno estudante1 = new Aluno();

        estudante1.nome = "Fernanda Ramos";
        estudante1.nota1 = 9.5;
        estudante1.nota2 = 10.0;

        Aluno estudante2 = new Aluno();

        estudante2.nome = "Icaro Silva";
        estudante2.nota1 = 5.5;
        estudante2.nota2 = 7.0;

        // Exibição dos resultados
        estudante1.exibirResultado();
        estudante2.exibirResultado();




/// Atividade 8 - Lâmpada Inteligente

        Lampada lampada1 = new Lampada();

        lampada1.cor = "Azul";
        lampada1.potencia = 12;

        Lampada lampada2 = new Lampada();

        lampada2.cor = "Branco quente";
        lampada2.potencia = 15;

        // Configuração das lâmpadas
        lampada1.ligar();
        lampada2.desligar();

        // Exibição dos estados
        lampada1.mostrarEstado();
        lampada2.mostrarEstado();




/// Atividade 9 - Cadastro de Livros

        Livro livro1 = new Livro();

        livro1.titulo = "1984";
        livro1.autor = "George Orwell";
        livro1.numeroPaginas = 328;

        Livro livro2 = new Livro();

        livro2.titulo = "O Universo numa Casca de Noz";
        livro2.autor = "Stephen Hawking";
        livro2.numeroPaginas = 216;

        Livro livro3 = new Livro();

        livro3.titulo = "O Retrato de Dorian Gray";
        livro3.autor = "Oscar Wilde";
        livro3.numeroPaginas = 256;

        // Execução dos métodos
        livro1.mostrarDetalhes();
        livro1.abrirLivro();
        livro1.fecharLivro();

        livro2.mostrarDetalhes();
        livro2.abrirLivro();
        livro2.fecharLivro();

        livro3.mostrarDetalhes();
        livro3.abrirLivro();
        livro3.fecharLivro();




/// Atividade 10 - Calculadora

        Calculadora calculadora = new Calculadora();

        System.out.println("Soma: " + calculadora.somar(25, 5));
        System.out.println("Subtração: " + calculadora.subtrair(25, 5));
        System.out.println("Multiplicação: " + calculadora.multiplicar(25, 5));
        System.out.println("Divisão: " + calculadora.dividir(25, 5));

        // Teste de divisão por zero
        try {
            System.out.println(calculadora.dividir(25, 0));
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }




/// Atividade 11 - Controle de Televisão

        Televisao televisao = new Televisao();

        televisao.marca = "Samsung";
        televisao.volume = 35;
        televisao.canal = 10;

        // Informações iniciais
        televisao.exibirInformacoes();

        // Alterações no volume e canal
        televisao.aumentarVolume();
        televisao.aumentarVolume();
        televisao.diminuirVolume();
        televisao.mudarCanal(25);

        // Informações atualizadas
        televisao.exibirInformacoes();




/// Atividade 12 - Controle de Estoque

        Produto notebook = new Produto("Lenovo IdeaPad", 3500.00, 15);
        Produto headset = new Produto("Headset Fuxi H3", 150.00, 30);

        // Estoque inicial
        notebook.mostrarEstoque();
        headset.mostrarEstoque();

        // Entrada e saída de notebooks
        notebook.adicionarEstoque(10);
        notebook.retirarEstoque(5);

        // Entrada e saída de headsets
        headset.adicionarEstoque(20);
        headset.retirarEstoque(12);

        // Teste de retirada superior ao estoque
        notebook.retirarEstoque(50);

        // Estoque atualizado
        notebook.mostrarEstoque();
        headset.mostrarEstoque();




/// Atividade 13 - Controle de Temperatura

        ArCondicionado ar = new ArCondicionado();

        ar.marca = "LG Dual Inverter";
        ar.temperatura = 22;
        ar.ligado = false;

        System.out.println("Marca: " + ar.marca);
        System.out.println("Temperatura inicial: " + ar.temperatura + " °C");

        // Ligando o aparelho
        ar.ligar();

        // Alterações na temperatura
        ar.diminuirTemperatura();
        ar.diminuirTemperatura();
        ar.aumentarTemperatura();

        // Desligando o aparelho
        ar.desligar();
    }
}