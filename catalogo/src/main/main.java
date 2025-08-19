import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("📖 Bem-vindo ao Literalura!");
        System.out.println("Digite o nome de um livro:");
        String nomeLivro = scanner.nextLine();

        System.out.println("Digite o autor do livro:");
        String autor = scanner.nextLine();

        System.out.println("Digite o idioma do livro:");
        String idioma = scanner.nextLine();

        System.out.println("\n📘 Livro cadastrado com sucesso!");
        System.out.println("Título: " + nomeLivro);
        System.out.println("Autor: " + autor);
        System.out.println("Idioma: " + idioma);

        scanner.close();
    }
}
