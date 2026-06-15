package com.example.funcionarios;

public class RegulamentoValeTransporte {

    float precoValeTransporte = 1.55F;
    float percentualSalario = 0.06F;

    public RegulamentoValeTransporte(float precoValeTransporte, float percentualSalario){
        this.percentualSalario = percentualSalario;
        this.precoValeTransporte = precoValeTransporte;
    }

    public float getPrecoValeTransporte() {
        return precoValeTransporte;
    }

    public float getPercentualSalario() {
        return percentualSalario;
    }
}
