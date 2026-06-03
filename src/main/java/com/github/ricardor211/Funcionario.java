package com.github.ricardor211;

public class Funcionario {
    private String nome;
    //Deixei sem private pois 2) b) permite a modificação direta deles
    String cpf;
    String numRG;
    private int matricula;
    private double salario;
    private String dataContratacao;
    private double salarioBase;
    private double horasTrabalhadas;
    private static int geraMatricula = 0;

    public Funcionario(String nome, double salarioBase, double horasTrabalhadas) {
        this.nome = nome;
        this.salarioBase = salarioBase;
        this.horasTrabalhadas = horasTrabalhadas;

        //e.
        this.dataContratacao = "2026";
        geraMatricula++;
        this.matricula = geraMatricula;

    }

    //d.
    public void calculaSalario() {
        Calculo calculadora = new Calculo();

        calculadora.calculaSalario(this.salarioBase, this.horasTrabalhadas);

        this.salario = calculadora.getTotalSalario();
    }

    //f.
    public double getSalario() {
        return this.salario;
    }

    //h.
    public void imprimeDados() {
        System.out.println("--- Dados do Funcionário ---");
        System.out.println("Nome: " + this.nome);
        System.out.println("CPF: " + this.cpf);
        System.out.println("RG: " + this.numRG);
        System.out.println("Matrícula: " + this.matricula);
        System.out.println("Data de Contratação: " + this.dataContratacao);
        System.out.println("Salário Base: R$ " + this.salarioBase);
        System.out.println("Horas Trabalhadas: " + this.horasTrabalhadas);
        System.out.println("Salário Final: R$ " + this.salario);
    }

}



















