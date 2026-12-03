package JavaBasico5ExepitonsColletionsGenericsLambda;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Exercicio18 {
    record Produto(String nome, double preco) {
    }

    public static void main(String[] args) {
        List<Produto> produtos = new ArrayList<>(List.of(
                new Produto("Monitor", 950.0),
                new Produto("Mouse", 79.9),
                new Produto("Teclado", 189.0)
        ));

        produtos.sort(Comparator.comparingDouble(Produto::preco));
        System.out.println(produtos);
    }
}

