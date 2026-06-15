package com.example.funcionarios;

public class FuncionarioHorista extends Funcionario {

    private int numHorasDia;
    private int numDias;
    private int valorHora;

    public void setNumHorasDia(int numHorasDia) {
        this.numHorasDia = numHorasDia;
    }

    public void setNumDias(int numDias) {
        this.numDias = numDias;
    }

    public void setValorHora(int valorHora) {
        this.valorHora = valorHora;
    }

    @Override
    public float calcularSalario() {
        return numHorasDia * numDias * valorHora;
    }

    public int getNumHorasDia() {
        return numHorasDia;
    }
}