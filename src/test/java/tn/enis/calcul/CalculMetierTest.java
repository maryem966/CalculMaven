package tn.enis.calcul;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculMetierTest {

    private final CalculMetier cm = new CalculMetier();

    @Test
    public void testAddition() {
        assertEquals(15.0, cm.addition(5, 10));
    }

    @Test
    public void testProduit() {
        assertEquals(50.0, cm.multiplication(5, 10));
    }
}
