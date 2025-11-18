package org.example;



//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Gherkin
        //Given(Dado) When(Quando) Then(Então)
        System.out.println("Teste 1 : Deve ligar o carro corretamente");

        //Given
        Carro carroT1 = new Carro();

        //When
        carroT1.Ligar();

        //Then
        System.out.println(carroT1.getLigado());

        System.out.println("-----------");

        System.out.println("Teste 2 : Deve acelerar o carro corretamente");

        //Given
        Carro carroT2 = new Carro();
        carroT2.Ligar();

        //When
        carroT2.acelerar();

        //Then
        System.out.println(carroT2.getVelocidadeAtual()== 10);

        System.out.println("-----------");
        System.out.println("Teste 3 : Carro deve começar desligado");

        //Given
        Carro carroT3 = new Carro();
        carroT3.Ligar();

        //When


        //Then
        System.out.println(carroT3.getLigado()== false);

        System.out.println("-----------");


        // Gherkin
        // Given (Dado) - When (Quando) - Then (Entao)
        System.out.println("Teste 5 - Deve desligar corretamente");
        // Given
        Carro carroT5 = new Carro();
        carroT5.Ligar();

        // When
        carroT5.desligar();

        // Then
        System.out.println(carroT5.getLigado() == false);

        System.out.println("-----------");


    }



    }
