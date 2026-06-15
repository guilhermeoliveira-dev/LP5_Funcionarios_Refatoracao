package com.example.funcionarios;

public abstract class Funcionario {

    private String nome;
    private String matricula;
    private RegulamentoValeTransporte regulamento;

    public float calculaValeTransporte(float pQtdeVales) {

        if (pQtdeVales * regulamento.getPrecoValeTransporte() > calcularSalario() * regulamento.getPercentualSalario()) {
            return pQtdeVales * regulamento.getPrecoValeTransporte();
        } else {
            return calcularSalario() * regulamento.getPercentualSalario();
        }
    }

    public abstract float calcularSalario();

    public String getMatricula() {
        return matricula;
    }
    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public RegulamentoValeTransporte getRegulamento() {
        return regulamento;
    }
    public void setRegulamento(RegulamentoValeTransporte regulamento) {
        this.regulamento = regulamento;
    }
}
