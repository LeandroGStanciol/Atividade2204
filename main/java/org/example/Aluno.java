package org.example;

public class Aluno extends Pessoa {
    private int matricula;
    private double[] notas = new double[3];

    public Aluno(String nome, String cpf, int matricula, double n1, double n2, double n3) {
        super(nome, cpf);
        this.matricula = matricula;

        notas[0] = n1;
        notas[1] = n2;
        notas[2] = n3;
    }

    public double calcularMedia() {
        return (notas[0] + notas[1] + notas[2]) / 3;
    }

    public String getSituacao() {
        double media = calcularMedia();

        if (media >= 7) {
            return "Aprovado";
        } else if (media >= 5) {
            return "Recuperação";
        } else {
            return "Reprovado";
        }
    }

    @Override
    public void exibirDados() {
        System.out.println("Aluno: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Média: " + calcularMedia());
        System.out.println("Situação: " + getSituacao());
        System.out.println("----------------------");
    }
}