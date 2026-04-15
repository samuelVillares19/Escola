package EscolaCadastro;

import java.util.Scanner;

public class Escola {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Seja Bem Vindo, Professor!! ");
        System.out.println("Quantos Alunos Deseja Cadastrar!!");

        //Vetor definido Pelo Professor

        int limiteAlunos = Integer.parseInt(teclado.nextLine());
        Aluno[] listaAlunos = new Aluno[limiteAlunos];

        int contador = 0;
        int opcaoMenu = 0;


        do{
            System.out.println("Menu de:  Cadastro Alunos: ");
            System.out.println("1 -> Cadastrar Alunos");
            System.out.println("2 -> Listar Alunos e Notas do Bimestre");
            System.out.println("3 -> Sair");
            System.out.println("Escolha Uma Opção!");
            opcaoMenu = teclado.nextInt();
            teclado.nextLine();

            switch (opcaoMenu) {

                case 1:
                    if (contador < limiteAlunos) {
                        System.out.println("Cadastro de Alunos: " + (contador + 1) + " : ");

                        System.out.println("Digite o Nome da Escola: ");
                        String nomeEScola = teclado.nextLine();

                        System.out.println("Digite a Série que você esta: ");
                        String serie = teclado.nextLine();

                        System.out.println("Digite o nome da Matéria: ");
                        String materia = teclado.nextLine();

                        System.out.println("Digite o seu Nome completo: ");
                        String nomeAluno = teclado.nextLine();

                        System.out.println("Digite a sua Idade: ");
                        int idade = teclado.nextInt();
                        teclado.nextLine();


                        // Criando Objeto Aluno
                        Aluno novoAluno = new Aluno(nomeEScola, serie, materia, nomeAluno, idade);

                        // Notas ( 4 bimestres x 4 Provas)

                        for (int b = 0; b < 4; b++) {
                            System.out.println(" -> Notas do " + (b + 1) + " Bimestre:");
                            for (int p = 0; p < 4; p++) {
                                double notaDigitada;

                                // DO - WHILE
                                do {
                                    System.out.print(" Digite a nota da prova: " + (p + 1) + " : ");
                                    notaDigitada = teclado.nextDouble();

                                    if (notaDigitada < 0 || notaDigitada > 10) {
                                        System.out.println(" [ERRO] Nota Inválida Digite valores entre 0 e 10.");
                                    }
                                } while (notaDigitada < 0 || notaDigitada > 10);
                                novoAluno.setNota(b, p, notaDigitada);

                            }
                        }
                        teclado.nextLine(); // Limpar buffer referente ao double

                        listaAlunos[contador] = novoAluno;
                        contador++;
                        System.out.println("Aluno Cadastrado com Sucesso!!");

                    } else {
                        System.out.println("\n [AVISO] A sala está cheia! Limite de: " + limiteAlunos + " atingido!!");
                    }
                    break;

                case 2:
                    if (contador == 0) {
                        System.out.println("\nMenhum aluno cadastrado no momento!");

                    } else {
                        System.out.println("\n----RELATÒRO GERAL----");
                        for (int i = 0; i < contador; i++) {
                            listaAlunos[i].exibirDadosAlunos();
                        }
                        System.out.println("\nTotal de alunos preenchidos: " + contador + " de " + limiteAlunos);
                    }
                    break;
                case 3:
                    System.out.println("Encerrando o sistema!!!");
                    break;
                default:
                    System.out.println("Opção Invalida!");

            }
        }while (opcaoMenu !=3);

        teclado.close();

    }
}
