package org.example;


public class Carro {

    private String cor;
    private String marca;
    private Boolean ligado;
    private Integer velocidadeAtual;
    private Integer velocidadeMax;

    public Carro() {
        this.ligado = false;
        this.velocidadeMax = 100;
        this.velocidadeAtual = 0;
    }

    public String getCor() {
        return cor;
    }
    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public Boolean getLigado() {
        return ligado;
    }


    public void Ligar() {
        this.ligado = true;
    }
    public void desligar() {
        this.ligado = false;
    }

    public int getVelocidadeAtual() {
        return velocidadeAtual;
    }

    public void acelerar() {
        this.velocidadeAtual += 10;
    }
    public void frear() {
        this.velocidadeAtual -= 10;
    }

    public int getVelocidadeAtualMax() {
        return velocidadeMax;
    }


}
