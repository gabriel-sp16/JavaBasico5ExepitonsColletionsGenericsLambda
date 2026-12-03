package JavaBasico5ExepitonsColletionsGenericsLambda;

import java.util.function.Predicate;

public class Exercicio20 {
    public static void main(String[] args) {
        Predicate<Integer> ehPositivo = numero -> numero > 0;

        System.out.println(ehPositivo.test(15));
        System.out.println(ehPositivo.test(0));
        System.out.println(ehPositivo.test(-4));
    }
}

