package com.funcionarios.entity;

public class Funcionario {

    private String cargo;
    private int matricula;
    private String nome;
    private double salario;

    public Funcionario(String cargo, int matricula, String nome, double salario) {
        this.cargo = cargo;
        this.matricula = matricula;
        this.nome = nome;
        this.salario = salario;
    }

    public String getCargo() {
        return cargo;
    }

    public int getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    public double getSalario() {
        return salario;
    }

    // exibe o objeto em formato XML
    public String toXML() {
        return "<funcionario>\n" +
                "  <matricula>" + matricula + "</matricula>\n" +
                "  <nome>" + nome + "</nome>\n" +
                "  <cargo>" + cargo + "</cargo>\n" +
                "  <salario>" + salario + "</salario>\n" +
                "</funcionario>";
    }
}