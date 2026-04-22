package org.example;

public class Professor extends Pessoa {
    private String disciplina;
    private double salario;

    public Professor(String nome, String cpf, String disciplina, double salario) {
        super(nome, cpf);
        this.disciplina = disciplina;
        this.salario = salario;
    }

    @Override
    public void exibirDados() {
        System.out.println("Professor: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Disciplina: " + disciplina);
        System.out.println("Salário: R$ " + salario);
        System.out.println("----------------------");
    }
}