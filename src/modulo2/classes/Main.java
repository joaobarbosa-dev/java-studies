package modulo2.classes;

public class Main {

    public static void main(String[] args) {

        Produto teclado = new Produto();
        Produto mouse = new Produto();

        teclado.codigo = 101;
        teclado.nome = "Teclado";
        teclado.preco = 150.0;
        teclado.estoque = 10;

        mouse.estoque = 5;

        teclado.estoque = 20;

        System.out.println(teclado.nome);
        System.out.println(teclado.preco);

    }
}
