package com.example.funcionarios;

public class FuncionarioMensalista extends Funcionario{

    private int valorMes;

    public void setValorMes(int valorMes) {
        this.valorMes = valorMes;
    }

    public float calcularSalario() {
        return valorMes;
    }

}
