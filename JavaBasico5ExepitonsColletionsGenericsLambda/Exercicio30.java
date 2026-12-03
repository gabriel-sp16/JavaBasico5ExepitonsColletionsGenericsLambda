package JavaBasico5ExepitonsColletionsGenericsLambda;

import java.util.List;

public class Exercicio30 {
    static double somar(List<? extends Number> valores) {
        double soma = 0.0;
        for (Number numero : valores) {
            soma += numero.doubleValue();
        }
        return soma;
    }

    public static void main(String[] args) {
        System.out.println(somar(List.of(10, 20, 30)));
        System.out.println(somar(List.of(2.5, 4.5, 3.0)));
    }
}

