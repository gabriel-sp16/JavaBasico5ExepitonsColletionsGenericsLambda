package JavaBasico5ExepitonsColletionsGenericsLambda;

import java.util.HashSet;
import java.util.Set;

public class Exercicio05 {
    public static void main(String[] args) {
        Set<String> nomes = new HashSet<>();
        nomes.add("Ana");
        nomes.add("Ana");

        System.out.println("Tamanho do HashSet: " + nomes.size());
        System.out.println("Elementos: " + nomes);
    }
}
