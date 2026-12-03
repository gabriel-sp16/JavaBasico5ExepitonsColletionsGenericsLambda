package JavaBasico5ExepitonsColletionsGenericsLambda;

public class Exercicio02 {
    public static void main(String[] args) {
        String[] entradas = {"123", "abc"};

        for (String entrada : entradas) {
            try {
                int numero = Integer.parseInt(entrada);
                System.out.println("Convertido com sucesso: " + numero);
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido para inteiro: " + entrada);
            }
        }
    }
}
