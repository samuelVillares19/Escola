package EscolaCadastro;

public class Aluno {


    private String escola;
    private String serie;
    private String materia;
    private String nome;
    private int idade;

    // Matriz: [bimestre][prova]
    private double[][] notas = new double[4][4];

    // construtor vazio
    public Aluno() {
    }

    // Construtor com todos os elementos
    public Aluno(String escola, String serie, String materia, String nome, int idade) {
        this.escola = escola;
        this.serie = serie;
        this.materia = materia;
        this.nome = nome;
        this.idade = idade;
    }

    public void setNota(int bimestre, int prova, double valor) {
        this.notas[bimestre][prova] = valor;
    }

    public double calcularMediaBimestre(int bimestre) {
        double soma = 0;
        for (int i = 0; i < 4; i++) {
            soma += notas[bimestre][i];
        }
        return soma / 4;
    }

    public String obterSituacao(double media) {
        if (media >= 6) return "APROVADO";
        else if (media >= 4) return "RECUPERAÇÂO";
        else return "REPROVADO";

    }

    public void exibirDadosAlunos() {
        System.out.println("\n--------------------");
        System.out.printf("Aluno: %-15s | Escola: %-15s\n", nome, escola);
        System.out.printf("Série: %-15s | Matéria: %-15s\n", serie, materia);

        for (int b = 0; b < 4; b++) {
            double media = calcularMediaBimestre(b);
            System.out.printf("Bimestre %d - Média: %.2f (%s)\n", (b + 1), media, obterSituacao(media));
        }
    }

    public String getNome() {
        return nome;

    }
}

