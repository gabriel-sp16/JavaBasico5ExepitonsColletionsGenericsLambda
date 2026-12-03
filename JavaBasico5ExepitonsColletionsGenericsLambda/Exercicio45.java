package JavaBasico5ExepitonsColletionsGenericsLambda;

import java.util.*;

public class Exercicio45 {
    record Documento(int id, String texto) {
    }

    public static void main(String[] args) {
        List<Documento> documentos = List.of(
                new Documento(1, "java colecoes e streams"),
                new Documento(2, "java excecoes e generics"),
                new Documento(3, "streams e colecoes em java")
        );

        Map<String, Set<Integer>> indiceInvertido = new HashMap<>();

        for (Documento doc : documentos) {
            for (String palavra : doc.texto().toLowerCase().split("\\s+")) {
                indiceInvertido
                        .computeIfAbsent(palavra, k -> new HashSet<>())
                        .add(doc.id());
            }
        }

        System.out.println(indiceInvertido);
    }
}
