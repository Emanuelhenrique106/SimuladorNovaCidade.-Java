package RevisaoDivertidamente;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
  VERSAO MELHORADA DA VIDA_NA_NOVA_CIDADE".
  AUTOR DA APRIMORAÇAO: EMANUEL HENRIQUE SIGARI
 */
public class SimuladorNovaCidade{

    // CONTANTES DE PONTUAÇAO(TABELA DE PESOS)
    private static final int PTS_POR_AMIGO = 10;
    private static final int PTS_FALTA_AMIZADE = 30;
    private static final int PTS_PROVA_APROVADA = 50;
    private static final int PTS_PROVA_REPROVADA = 50;
    private static final int PTS_EXERCICIO_FEITO = 10;
    private static final int PTS_EXERCICIO_NAO_FEITO = -5; //PENALIDADE SE NAO FAZER AS ATIVIDADES
    private static final int PTS_ENTREVISTA_SUCESSO = 40;
    private static final int PTS_ENTREVISTA_FALHA = 20;
    private static final int PTS_FAMILIA_VISITA = 30;
    private static final int PTS_SONO_BOM = 20;
    private static final int PTS_SONO_RUIM = -15;
    private static final int PTS_ATIVIDADE_FISICA = 10;
    private static final int PTS_DOENCA = -40;
    private static final int PTS_EVENTO_SOCIAL = 15;
    private static final int PTS_CLIMA_RUIM = -5;
    private static final int PTS_FINANCAS_ESTAVEIS = 25;
    private static final int PTS_FINANCAS_DIFICULDADE = -25;
    private static final int MAX_PONTOS = 1000; //PARA LIMITAR OS VALORES ABSURDOS

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=====  VIDA NA NOVA CIDADE (VERSÃO APRIMORADA)  ======");

        int postoAlegria = 0;
        int postoTristeza = 0;

        // 1) AMIZADES
        System.out.print("Ele fez novas amizades na nova cidade? [sim/nao]: ");
        if (readYesNo(sc)) {
            int amigos = readIntInRange(sc, "Quantos amigos ele fez? (0-50): ", 0, 50);
            postoAlegria += amigos * PTS_POR_AMIGO;
            System.out.println("-> Amigos adicionaram " + (amigos * PTS_POR_AMIGO) + " pontos de alegria.");
        } else {
            postoTristeza += PTS_FALTA_AMIZADE;
            System.out.println("-> Falta de novos amigos: +" + PTS_FALTA_AMIZADE + " pontos de tristeza.");
        }

        // 2) MEDIA DAS TRES PROVAS
        System.out.println("\nDigite as três notas das avaliações de Emanuel (0.0 - 10.0):");
        double n1 = readDoubleInRange(sc, "Nota 1: ", 0.0, 10.0);
        double n2 = readDoubleInRange(sc, "Nota 2: ", 0.0, 10.0);
        double n3 = readDoubleInRange(sc, "Nota 3: ", 0.0, 10.0);
        double media = (n1 + n2 + n3) / 3.0;
        System.out.printf("-> Média calculada: %.2f%n", media);
        if (media >= 7.0) {
            postoAlegria += PTS_PROVA_APROVADA;
            System.out.println("-> Aprovado nas provas: +" + PTS_PROVA_APROVADA + " alegria.");
        } else if (media >= 5.0) {
        	
        	
            // REPROVAÇAO >>> MISTURA DE EMOÇOES
            postoAlegria += 10;
            postoTristeza += 20;
            System.out.println("-> Em recuperação: +10 alegria, +20 tristeza (motivação e preocupação).");
        } else {
            postoTristeza += PTS_PROVA_REPROVADA;
            System.out.println("-> Reprovado nas provas: +" + PTS_PROVA_REPROVADA + " tristeza.");
        }

        // 3) EXERCICIOS DE PROGRAMAÇAO (1 A 10)
        
        int totalAtividades = 10;
        int feitas = readIntInRange(sc, "Quantos exercícios de programação ele conseguiu fazer com sucesso? (0-10): ", 0, totalAtividades);
        postoAlegria += feitas * PTS_EXERCICIO_FEITO;
        int naoFeitas = totalAtividades - feitas;
        postoTristeza += naoFeitas * Math.abs(PTS_EXERCICIO_NAO_FEITO); // CONTAMOS COMO TRISTEZA>> PENALIDADE 
        System.out.println("-> Exercícios: +" + (feitas * PTS_EXERCICIO_FEITO) + " alegria, +" + (naoFeitas * Math.abs(PTS_EXERCICIO_NAO_FEITO)) + " tristeza.");

        // 4) ENTREVISTA DE EMPREGO NA AREA
        
        
        System.out.print("\nTeve entrevista de emprego/estágio? [sim/nao]: ");
        if (readYesNo(sc)) {
            System.out.print("Entrevista foi bem-sucedida? [sim/nao]: ");
            if (readYesNo(sc)) {
                postoAlegria += PTS_ENTREVISTA_SUCESSO;
                System.out.println("-> Entrevista aprovada: +" + PTS_ENTREVISTA_SUCESSO + " alegria.");
            } else {
                postoTristeza += PTS_ENTREVISTA_FALHA;
                System.out.println("-> Entrevista não deu certo: +" + PTS_ENTREVISTA_FALHA + " tristeza.");
            }
        } else {
            System.out.println("-> Sem entrevistas por enquanto.");
        }

        // 5) FINALÇAS
        
        System.out.print("\nComo estão as finanças de Emanuel? [estaveis/dificuldade]: ");
        String fin = sc.next();
        if (fin.equalsIgnoreCase("estaveis")) {
            postoAlegria += PTS_FINANCAS_ESTAVEIS;
            System.out.println("-> Finanças estáveis: +" + PTS_FINANCAS_ESTAVEIS + " alegria.");
        } else {
            postoTristeza += PTS_FINANCAS_DIFICULDADE;
            System.out.println("-> Dificuldade financeira: +" + Math.abs(PTS_FINANCAS_DIFICULDADE) + " tristeza.");
        }

        // 6) SONO
        
        System.out.print("\nComo está o sono dele? (horas por noite, ex: 7): ");
        int horasSono = readIntInRange(sc, "Horas de sono: ", 0, 24);
        if (horasSono >= 7 && horasSono <= 9) {
            postoAlegria += PTS_SONO_BOM;
            System.out.println("-> Boa qualidade de sono: +" + PTS_SONO_BOM + " alegria.");
        } else {
            postoTristeza += Math.abs(PTS_SONO_RUIM);
            System.out.println("-> Sono fora do ideal: +" + Math.abs(PTS_SONO_RUIM) + " tristeza.");
        }

        // 7) SAUDE >> DOENÇA
        
        System.out.print("\nEle apresentou algum problema de saúde recentemente? [sim/nao]: ");
        if (readYesNo(sc)) {
            postoTristeza += Math.abs(PTS_DOENCA);
            System.out.println("-> Problema de saúde: +" + Math.abs(PTS_DOENCA) + " tristeza.");
        } else {
            System.out.println("-> Saúde ok (sem problemas relatados).");
        }

        // 8) ATIVIDADE FISICA
        
        
        System.out.print("\nPratica atividade física regularmente? [sim/nao]: ");
        if (readYesNo(sc)) {
            int vezesSemana = readIntInRange(sc, "Quantas vezes por semana? (0-7): ", 0, 7);
            postoAlegria += vezesSemana * PTS_ATIVIDADE_FISICA;
            System.out.println("-> Exercícios semanais: +" + (vezesSemana * PTS_ATIVIDADE_FISICA) + " alegria.");
        } else {
            System.out.println("-> Sem atividade física regular.");
        }

        // 9) EVENTOS SOCIAIS
        
        System.out.print("\nParticipou de eventos sociais ou comunitários recentemente? [sim/nao]: ");
        if (readYesNo(sc)) {
            int eventos = readIntInRange(sc, "Quantos eventos nos últimos 30 dias? (0-20): ", 0, 20);
            postoAlegria += eventos * PTS_EVENTO_SOCIAL;
            System.out.println("-> Eventos sociais: +" + (eventos * PTS_EVENTO_SOCIAL) + " alegria.");
        } else {
            System.out.println("-> Pouca vida social registrada.");
        }

        // 10) VISITA DE FAMILIA
        
        System.out.print("\nAlgum familiar esteve em visita? [sim/nao]: ");
        if (readYesNo(sc)) {
            postoAlegria += PTS_FAMILIA_VISITA;
            System.out.println("-> Visita da família: +" + PTS_FAMILIA_VISITA + " alegria.");
        }

        // 11) CLIMA (CONSIDERAÇOES)
        
        System.out.print("\nO clima tem sido agradável? [sim/nao]: ");
        if (readYesNo(sc)) {
            System.out.println("-> Clima favorável. Sem penalidades climáticas.");
        } else {
            postoTristeza += Math.abs(PTS_CLIMA_RUIM);
            System.out.println("-> Clima ruim: +" + Math.abs(PTS_CLIMA_RUIM) + " tristeza.");
        }

        // 12) INPREVISTOS NA NOVA CIDADE
        
        System.out.print("\nHouve algum imprevisto negativo recentemente? [sim/nao]: ");
        if (readYesNo(sc)) {
            int impacto = readIntInRange(sc, "Avalie o impacto do imprevisto (1 baixo - 5 alto): ", 1, 5);
            
            
            int penalidade = impacto * 12; 
            postoTristeza += penalidade;
            System.out.println("-> Imprevisto com impacto " + impacto + ": +" + penalidade + " tristeza.");
        }

        // 13) LIMITAÇOES DE PONTUAÇAO
        
        
        postoAlegria = clamp(postoAlegria, 0, MAX_PONTOS);
        postoTristeza = clamp(postoTristeza, 0, MAX_PONTOS);

        // 14) RELATORIO FINAL
        
        
        System.out.println("\n===== RESULTADO FINAL =====");
        System.out.println("Pontuação Alegria: " + postoAlegria);
        System.out.println("Pontuação Tristeza: " + postoTristeza);

        if (postoAlegria > postoTristeza) {
            System.out.println("\n=> Conclusão: A mudança foi positiva! ");
            System.out.println("Mensagem: A mudança para a nova cidade está sendo uma experiência incrível para Emanuel.");
        } else if (postoTristeza > postoAlegria) {
            System.out.println("\n=> Conclusão: A mudança foi difícil. ");
            System.out.println("Mensagem: A mudança apresentou desafios — é importante focar em suporte, rotina e hábitos saudáveis.");
        } else {
            System.out.println("\n=> Conclusão: Resultado equilibrado. ");
            System.out.println("Mensagem: Situação mista — há pontos positivos e negativos, trabalhar nas áreas frágeis ajuda melhorar.");
        }

        // SUGESTOES PARA UM MELHOR DESENPENHO
        
        
        System.out.println("\n=== Sugestões para Emanuel ===");
        if (postoTristeza > postoAlegria) {
            System.out.println("- Priorize sono e saúde (horas de sono, consulta médica se necessário).");
            System.out.println("- Busque atividades sociais e hobbies para aumentar conexões.");
            System.out.println("- Revise finanças e procure alternativas (bicos, bolsas, estágio).");
        } else {
            System.out.println("- Mantenha a rotina de estudos e atividade física.");
            System.out.println("- Fortaleça as amizades e participe de eventos para consolidar rede.");
            System.out.println("- Invista em projetos práticos (portfólio) e aproveite oportunidades de trabalho.");
        }

        sc.close();
    }

    // -------------------- MÉTODOS AUXILIARES --------------------

    // 
    private static boolean readYesNo(Scanner sc) {
        String resp = sc.next();
        return resp.equalsIgnoreCase("sim") || resp.equalsIgnoreCase("s") || resp.equalsIgnoreCase("yes") || resp.equalsIgnoreCase("y");
    }

    
    private static int readIntInRange(Scanner sc, String prompt, int min, int max) {
        int valor = min - 1;
        while (true) {
            try {
                System.out.print(prompt);
                valor = sc.nextInt();
                if (valor < min || valor > max) {
                    System.out.printf("Valor inválido! Digite um número entre %d e %d.%n", min, max);
                    continue;
                }
                break;
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida! Digite um número inteiro.");
                sc.next(); 
            }
        }
        return valor;
    }

    
    private static double readDoubleInRange(Scanner sc, String prompt, double min, double max) {
        double valor = min - 1.0;
        while (true) {
            try {
                System.out.print(prompt);
                valor = sc.nextDouble();
                if (valor < min || valor > max) {
                    System.out.printf("Valor inválido! Digite um número entre %.2f e %.2f.%n", min, max);
                    continue;
                }
                break;
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida! Digite um número decimal (ex: 7.5).");
                sc.next(); // CONSOME TOKEN INVALIDO
            }
        }
        return valor;
    }

    // LIMITA OS VALORE DE MINIMO E MAX 
    private static int clamp(int val, int min, int max) {
        if (val < min) return min;
        if (val > max) return max;
        return val;
    }
}