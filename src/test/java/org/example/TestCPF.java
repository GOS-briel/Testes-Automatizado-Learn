package org.example;

import org.junit.Test;

public class TestCPF {

    @Test

       public void validarCPF() {

        Pessoa pessoa = new Pessoa();
        boolean resultado = pessoa.validarCPF("1234567890123");

        assert true == resultado;


    }

    @Test
    public void validarCPF_falha() {
        Pessoa pessoa1 = new Pessoa();

        boolean resultado = pessoa1.validarCPF("123");

        assert false == resultado;
    }

}
class Pessoa {
    public boolean validarCPF(String cpf) {
        return cpf.length() == 11;
    }
}
