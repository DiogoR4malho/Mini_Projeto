//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import util.Consola;

public class Main {
    public static void main(String[] args) {
        int opcao, subopcao;


        do {
            opcao = Menu_Principal();
            switch (opcao) {
                case 1:
                    System.out.println("1 - Gestão de equipas");
                    do {
                        subopcao = Menu_GestaoEquipas();
                        switch (subopcao) {
                            case 1:
                                System.out.println("1 - Inserir equipa");
                                break;
                            case 2:
                                System.out.println("2 - Consultar todas as equipas");
                                break;
                            case 0:
                                System.out.println("0 - Voltar ao menu principal");
                        }
                        if (subopcao != 0) {
                            Consola.sc.nextLine();
                        }
                    } while (subopcao != 0);
                    break;
                case 2:
                    System.out.println("2 - Gestão de pessoas");
                    do {
                        subopcao = Menu_GestaoPessoas();
                        switch (subopcao) {
                            case 1:
                                System.out.println("1 - Inserir Pessoa");
                                break;
                            case 2:
                                System.out.println("2 - Consultar todas as pessoas");
                                break;
                            case 3:
                                System.out.println("3 - Consultar por numero");
                                break;
                            case 0:
                                System.out.println("0 - Voltar ao menu principal");
                        }
                        if (subopcao != 0) {
                            Consola.sc.nextLine();
                        }
                    } while (subopcao != 0);
                    break;
                case 3:
                    System.out.println("3 - Gestão de eventos");
                    do {
                        subopcao = Menu_GestaoEventos();
                        switch (subopcao) {
                            case 1:
                                System.out.println("1 - Inserir Evento");
                                break;
                            case 2:
                                System.out.println("2 - Inserir Provas individuais");
                                break;
                            case 3:
                                System.out.println("3 - Consultar por Modalidade");
                                break;
                            case 0:
                                System.out.println("0 - Voltar ao menu principal");
                        }
                        if (subopcao != 0) {
                            Consola.sc.nextLine();
                        }
                    } while (subopcao != 0);
                    break;
                case 4:
                    System.out.println("4 - Associar participantes a eventos");
                    do {
                        subopcao = Menu_AssociarResultados();
                        switch (subopcao) {
                            case 1:
                                System.out.println("1 - Inserir Resultados");
                                break;
                            case 2:
                                System.out.println("2 - Consultar por nome do evento desportivo");
                                break;
                            case 0:
                                System.out.println("0 - Voltar ao menu principal");
                        }
                        if (subopcao != 0) {
                            Consola.sc.nextLine();
                        }
                    } while (subopcao != 0);
                    break;
                case 5:
                    System.out.println("5 - Gestão de resultados");
                    break;
                case 6:
                    System.out.println("6 - Estatísticas");
                    do {
                        subopcao = Menu_Estatistica();
                        switch (subopcao) {
                            case 1:
                                System.out.println("1 - Consultar o número total de atletas por equipa");
                                break;
                            case 2:
                                System.out.println("2 - Listar os vencedores de cada torneio");
                                break;
                            case 3:
                                System.out.println("3 - Calcular a média de pontuações por atleta e por modalidade");
                                break;
                            case 4:
                                System.out.println("4 - Listar os 5 atletas com melhor média geral");
                                break;
                            case 5:
                                System.out.println("5 - Mostrar o número total de eventos realizados por árbitro");
                                break;
                            case 0:
                                System.out.println("0 - Voltar ao menu principal");
                        }
                        if (subopcao != 0) {
                            Consola.sc.nextLine();
                        }
                    } while (subopcao != 0);
                    break;
            }

            if (opcao != 0) {
                Consola.sc.nextLine();
            }
        } while (opcao != 0);

        System.out.println("Programa finalizado. Foram gravados todos os dados.");
    }

    private static int Menu_Principal() {
        System.out.println("Menu Principal");
        System.out.println("1. Gestão de equipas");
        System.out.println("2. Gestão de pessoas");
        System.out.println("3. Gestão de eventos");
        System.out.println("4. Associar participantes a eventos");
        System.out.println("5. Gestão de resultados");
        System.out.println("6. Estatísticas");
        System.out.println("0. Sair");
        return Consola.lerInt("Escolha uma opção: ", 0, 6);
    }

    private static int Menu_GestaoEquipas() {
        System.out.println("Menu Gestão de Equipas");
        System.out.println("1. Inserir equipa");
        System.out.println("2. Consultar todas as equipas");
        System.out.println("0. Voltar ao menu principal");
        return Consola.lerInt("Escolha uma opção: ", 0, 2);
    }

    private static int Menu_GestaoPessoas() {
        System.out.println("Menu Gestão de Pessoas");
        System.out.println("1. Inserir Pessoa");
        System.out.println("2. Consultar todas as pessoas");
        System.out.println("3. Consultar por numero");
        System.out.println("0. Voltar ao menu principal");
        return Consola.lerInt("Escolha uma opção: ", 0, 3);
    }

    private static int Menu_GestaoEventos() {
        System.out.println("Menu Gestão de Eventos");
        System.out.println("1. Inserir Evento");
        System.out.println("2. Inserir Provas individuais");
        System.out.println("3. Consultar por Modalidade");
        System.out.println("0. Voltar ao menu principal");
        return Consola.lerInt("Escolha uma opção: ", 0, 3);
    }

    private static int Menu_AssociarResultados() {
        System.out.println("Menu Associar participantes a eventos");
        System.out.println("1. Inserir Resultados");
        System.out.println("2. Consultar por nome do evento desportivo");
        System.out.println("0. Voltar ao menu principal");
        return Consola.lerInt("Escolha uma opção: ", 0, 2);
    }

    private static int Menu_Estatistica() {
        System.out.println("Menu Associar participantes a eventos");
        System.out.println("1. Consultar o número total de atletas por equipa");
        System.out.println("2. Listar os vencedores de cada torneio");
        System.out.println("3. Calcular a média de pontuações por atleta e por modalidade");
        System.out.println("4. Listar os 5 atletas com melhor média geral");
        System.out.println("5. Mostrar o número total de eventos realizados por árbitro");
        System.out.println("0. Voltar ao menu principal");
        return Consola.lerInt("Escolha uma opção: ", 0, 5);
    }
}