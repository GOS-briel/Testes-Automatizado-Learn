package org.example;

import org.junit.Assert;
import org.junit.Test;

public class BonusTest {


    @Test
    public void deveReceber5PorcentoDeBonus() {
        Bonus bonus = new Bonus();
        double bonusRecebido = bonus.calcularBonus(21,6,1000);
        Assert.assertEquals(bonusRecebido,50,0);
    }

    @Test
    public void deveReceber10PorcentoDeBonus() {
        Bonus bonus = new Bonus();
        double bonusRecebido = bonus.calcularBonus(31,12,1000);
        Assert.assertEquals(bonusRecebido,1000.1, 0);
    }
    @Test
    public void deveReceber0PorcentoDeBonus() {
        Bonus bonus = new Bonus();
        double bonusRecebido = bonus.calcularBonus(10,1,1000);
        Assert.assertEquals(0, bonusRecebido, 0);
    }
}
