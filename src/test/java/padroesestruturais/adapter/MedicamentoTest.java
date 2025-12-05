package padroesestruturais.adapter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MedicamentoTest {

    @Test
    void deveRetornarCategoriaMedicamento() {
        Medicamento medicamento = new Medicamento();
        medicamento.setCategoria("Tarja Preta");

        assertEquals("Tarja Preta", medicamento.getCategoria());
    }

    @Test
    void deveRetornarNivelDeRisco() {
        Medicamento medicamento = new Medicamento();
        medicamento.setCategoria("Tarja Preta");

        assertEquals(9.0f, medicamento.getNivelRisco());
    }
}
