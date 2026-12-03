package JavaBasico5ExepitonsColletionsGenericsLambda;

import java.util.Comparator;
import java.util.List;

public class Exercicio40 {
    record Produto(String nome, double preco, int estoque) {
    }

    public static void main(String[] args) {
        List<Produto> catalogo = List.of(
                new Produto("Webcam", 220.0, 5),
                new Produto("Cadeira", 1200.0, 0),
                new Produto("Mousepad", 55.0, 12),
                new Produto("Headset", 310.0, 3)
        );

        List<String> nomesDisponiveisOrdenados = catalogo.stream()
                .filter(p -> p.estoque() > 0)
                .sorted(Comparator.comparingDouble(Produto::preco))
                .map(Produto::nome)
                .toList();

        System.out.println(nomesDisponiveisOrdenados);
    }
}

