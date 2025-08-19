package com.seuprojeto.literalura.principal;

import com.seuproj0eto.literalura.model.Filme;
import com.seuprojeto.literalura.service.FilmeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class Principal implements CommandLineRunner {

    @Autowired
    private FilmeService service;

    @Override
    public void run(String... args) {
        Scanner scanner = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n--- Catálogo de Filmes ---");
            System.out.println("1 - Buscar filme por título");
            System.out.println("2 - Listar todos os filmes");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // consumir quebra de linha

            switch (opcao) {
                case 1:
                    System.out.print("Digite o título do filme: ");
                    String titulo = scanner.nextLine();
                    Filme filme = service.buscarFilme(titulo);
                    System.out.println("Filme salvo: " + filme.getTitulo());
                    break;
                case 2:
                    service.listarFilmes().forEach(f ->
                            System.out.println(f.getTitulo() + " (" + f.getAno() + ") - " + f.getNota())
                    );
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }
}
