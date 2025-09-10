package services;

import entities.Conteudo;
import entities.Jogo;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class JogoService {

    public final String  MENU_JOGOS ="""
                        ----Escolha uma opção:----
                        1 - Adicionar jogo
                        2 - Remover jogo
                        3 - Listar jogos
                        0 - Voltar
                        ---------------------------
                        """;

    public void AdicionarJogo(Scanner scan, List<Conteudo> colecao){
        System.out.println("Digite o nome do jogo:");
        var nome = scan.nextLine();
        System.out.println("Digite a plataforma do jogo:");
        var plataforma = scan.nextLine();
        System.out.println("Digite a data de lançamento do jogo (YYYY-MM-DD)");
        var dataLancamento = scan.nextLine();

        var jogo = new Jogo();
        jogo.nome = nome;
        jogo.plataforma = plataforma;
        jogo.dataLancamento = LocalDate.parse(dataLancamento);

        colecao.add(jogo);
    }
    public void RemoverJogo(Scanner scan, List<Conteudo> colecao){
        System.out.println("Digite o numero do jogo a ser removido:");
        var index = scan.nextInt();
        if (index >= 0 && index < colecao.size())
            colecao.remove(index);
        else
            System.out.println("Índice inválido!");
    }
    public void ListarJogos(List<Conteudo> colecao){
        System.out.println("Jogos cadastrados: ");
        var index = 0;
        for (var jogo : colecao)
            System.out.println((index++) + " - " + jogo);
    }
}