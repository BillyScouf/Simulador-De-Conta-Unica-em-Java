package com.simulador.controller;

import com.simulador.metodos.ContaInterface;

public class ContaController implements ContaInterface {

    private double conta = 100000;
    private String titular = "Andersio Lopes";

    @Override
    public void depositar(double valor) {
        if (valor>0){
            this.conta += valor;
            System.out.println("Deposito realizado com sucesso");
        }else System.out.println("O saldo nao pode ser negativo");

    }

    @Override
    public void sacar(double valor) {
        if (valor<=0 || valor > conta){
            System.out.println("Impossivel realizar saque");
        }else {
            this.conta -= valor;
            System.out.println("Saque realizado com sucesso");
        };
    }

    @Override
    public String consultar() {
        return "Titular: " + titular + " | Saldo: " + conta + " Kz";
    }

}
