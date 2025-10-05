package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ParametrosTest {

    @Test
    public void deveRetornarNomePetshop() {
        Parametros.getInstance().setNomePetshop("Petshop Koda");
        assertEquals("Petshop Koda", Parametros.getInstance().getNomePetshop());
    }

    @Test
    public void deveRetornarFuncionarioLogado() {
        Parametros.getInstance().setFuncionarioLogado("Alice");
        assertEquals("Alice", Parametros.getInstance().getFuncionarioLogado());
    }
}