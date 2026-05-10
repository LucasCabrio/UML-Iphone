package br.com.dio.iphone;

public class Main {
    public static void main(String[] args) {
        IPhone iphone = new IPhone();

        System.out.println("=== Reprodutor Musical ===");
        iphone.selecionarMusica("Imagine - John Lennon");
        iphone.tocar();
        iphone.pausar();

        System.out.println();
        System.out.println("=== Aparelho Telefonico ===");
        iphone.ligar("(11) 99999-9999");
        iphone.atender();
        iphone.iniciarCorreioVoz();

        System.out.println();
        System.out.println("=== Navegador na Internet ===");
        iphone.exibirPagina("https://www.dio.me");
        iphone.adicionarNovaAba();
        iphone.atualizarPagina();
    }
}
