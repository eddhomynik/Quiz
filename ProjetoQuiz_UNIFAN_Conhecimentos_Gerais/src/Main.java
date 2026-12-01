import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Questao> questoes = criarQuestoes();

        int acertos = 0;
        int erros = 0;

        System.out.println("==================================================");
        System.out.println("             QUIZ - CONHECIMENTOS GERAIS");
        System.out.println("==================================================");
        System.out.println("Aluno: Ed Dhomynik Baratto de França");
        System.out.println("Professor: Brenno Pimenta");
        System.out.println("Faculdade: Centro Universitário Alfredo Nasser (UNIFAN)");
        System.out.println("Disciplina: Algoritmos e Linguagem de Programação II");
        System.out.println("--------------------------------------------------");
        System.out.println("Responda às 15 questões escolhendo A, B, C ou D.");
        System.out.println();

        for (int i = 0; i < questoes.size(); i++) {
            Questao questao = questoes.get(i);
            System.out.println("Questão " + (i + 1) + ": " + questao.getEnunciado());

            List<String> alternativas = questao.getAlternativas();
            for (int j = 0; j < alternativas.size(); j++) {
                System.out.println((char) ('A' + j) + ") " + alternativas.get(j));
            }

            char resposta;
            while (true) {
                System.out.print("Sua resposta: ");
                String entrada = scanner.nextLine().trim().toUpperCase(Locale.ROOT);
                if (entrada.length() == 1 && entrada.charAt(0) >= 'A' && entrada.charAt(0) <= 'D') {
                    resposta = entrada.charAt(0);
                    break;
                }
                System.out.println("Resposta inválida! Digite apenas A, B, C ou D.");
            }

            if (questao.verificarResposta(resposta)) {
                System.out.println("Correto! Muito bem!");
                acertos++;
            } else {
                System.out.println("Resposta incorreta.");
                erros++;
            }
            System.out.println("--------------------------------------------------");
        }

        double percentual = (acertos * 100.0) / questoes.size();
        System.out.println();
        System.out.println("================ RESULTADO FINAL ================");
        System.out.println("Total de questões: " + questoes.size());
        System.out.println("Acertos: " + acertos);
        System.out.println("Erros: " + erros);
        System.out.printf(Locale.forLanguageTag("pt-BR"), "Aproveitamento: %.2f%%%n", percentual);
        System.out.println("==================================================");
        System.out.println("Obrigado por participar do Quiz de Conhecimentos Gerais!");
        System.out.println("Até a próxima!");
        scanner.close();
    }

    private static List<Questao> criarQuestoes() {
        List<Questao> questoes = new ArrayList<>();

        // Capitais do mundo
        questoes.add(new Questao("Qual é a capital do Japão?",
                Arrays.asList("Pequim", "Seul", "Tóquio", "Bangkok"), 'C'));
        questoes.add(new Questao("Qual é a capital da Austrália?",
                Arrays.asList("Sydney", "Camberra", "Melbourne", "Perth"), 'B'));
        questoes.add(new Questao("Qual é a capital do Canadá?",
                Arrays.asList("Toronto", "Vancouver", "Montreal", "Ottawa"), 'D'));

        // Bandeiras de países
        questoes.add(new Questao("Qual país tem uma bandeira com um círculo vermelho sobre fundo branco?",
                Arrays.asList("Japão", "China", "Turquia", "Coreia do Sul"), 'A'));
        questoes.add(new Questao("Qual país tem uma bandeira verde, branca e vermelha em faixas verticais?",
                Arrays.asList("Irlanda", "Itália", "México", "Hungria"), 'B'));
        questoes.add(new Questao("Qual país possui uma folha de bordo vermelha em sua bandeira?",
                Arrays.asList("Dinamarca", "Suíça", "Canadá", "Áustria"), 'C'));

        // Curiosidades sobre o planeta
        questoes.add(new Questao("Qual é o maior oceano da Terra?",
                Arrays.asList("Atlântico", "Índico", "Ártico", "Pacífico"), 'D'));
        questoes.add(new Questao("Qual é o maior continente em extensão territorial?",
                Arrays.asList("África", "Ásia", "Europa", "América do Sul"), 'B'));
        questoes.add(new Questao("Qual planeta é conhecido como Planeta Vermelho?",
                Arrays.asList("Vênus", "Júpiter", "Marte", "Mercúrio"), 'C'));

        // Eventos históricos importantes
        questoes.add(new Questao("Em que ano terminou a Segunda Guerra Mundial?",
                Arrays.asList("1939", "1942", "1945", "1950"), 'C'));
        questoes.add(new Questao("Em que ano ocorreu a chegada dos portugueses ao Brasil?",
                Arrays.asList("1492", "1500", "1530", "1822"), 'B'));
        questoes.add(new Questao("Qual muro caiu em 1989, simbolizando o fim da Guerra Fria?",
                Arrays.asList("Muro de Adriano", "Muro das Lamentações", "Muralha da China", "Muro de Berlim"), 'D'));

        // Invenções e descobertas
        questoes.add(new Questao("A quem é atribuída a invenção da imprensa de tipos móveis na Europa?",
                Arrays.asList("Johannes Gutenberg", "Isaac Newton", "Galileu Galilei", "Nikola Tesla"), 'A'));
        questoes.add(new Questao("Quem desenvolveu uma lâmpada incandescente prática e comercialmente viável?",
                Arrays.asList("Alexander Graham Bell", "Thomas Edison", "Louis Pasteur", "Charles Darwin"), 'B'));
        questoes.add(new Questao("Quem descobriu a penicilina em 1928?",
                Arrays.asList("Marie Curie", "Albert Einstein", "Alexander Fleming", "Santos Dumont"), 'C'));

        return questoes;
    }
}
