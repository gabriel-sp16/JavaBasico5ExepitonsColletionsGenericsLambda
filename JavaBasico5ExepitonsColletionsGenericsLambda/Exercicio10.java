package JavaBasico5ExepitonsColletionsGenericsLambda;

public class Exercicio10 {
    public class Main {
        @FunctionalInterface
        interface Saudacao {
            void saudar(String nome);
        }

        public static void main(String[] args) {
            Saudacao mensagem = nome -> System.out.println("Olá, " + nome + "!");
            mensagem.saudar("Gabriel");
        }
    }

}
