package JavaBasico5ExepitonsColletionsGenericsLambda;

import java.util.ArrayDeque;
import java.util.Deque;

public class Exercicio26 {
    public static void main(String[] args) {
        Deque<String> historico = new ArrayDeque<>();
        historico.push("Escreveu título");
        historico.push("Adicionou parágrafo");
        historico.push("Formatou código");

        while (!historico.isEmpty()) {
            System.out.println("Desfazendo: " + historico.pop());
        }
    }
}

