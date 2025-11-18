package org.example;

import org.junit.Assert;
import org.junit.Test;


public class CarroTest {


    @Test
    public void deveLigarCorretamente() {
// Given
    Carro CarroT1 = new Carro();

//When
CarroT1.Ligar();

//Then
Assert.assertTrue(CarroT1.getLigado());
    }
}
