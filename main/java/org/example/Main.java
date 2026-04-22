package org.example;
public class Main {
    public static void main(String[] args) {
        
        Aluno a1 = new Aluno("João", "12345678900", 1001, 8.0, 7.5, 9.0);
        Aluno a2 = new Aluno("Maria", "98765432100", 1002, 5.0, 6.0, 5.5);

        Professor prof = new Professor("Carlos", "11122233344", "Matemática", 5000);

        Turma turma = new Turma("T01", "Turma A", prof);

        turma.adicionarAluno(a1);
        turma.adicionarAluno(a2);

        turma.exibirDados();
    }
}