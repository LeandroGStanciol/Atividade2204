package org.example;

import java.util.ArrayList;

public class Turma {
    private String codigo;
    private String nomeTurma;
    private ArrayList<Aluno> alunos;
    private Professor professor;

    public Turma(String codigo, String nomeTurma, Professor professor) {
        this.codigo = codigo;
        this.nomeTurma = nomeTurma;
        this.professor = professor;
        this.alunos = new ArrayList<>();
    }

    public void adicionarAluno(Aluno aluno) {
        alunos.add(aluno);
    }

    public void exibirDados() {
        System.out.println("Turma: " + nomeTurma);
        System.out.println("Código: " + codigo);

        System.out.println("\nProfessor:");
        professor.exibirDados();

        System.out.println("Alunos:");
        for (Aluno aluno : alunos) {
            aluno.exibirDados();
        }
    }
}