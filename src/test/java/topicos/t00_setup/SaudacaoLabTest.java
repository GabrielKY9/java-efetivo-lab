package topicos.t00_setup;

import Topicos.t00_setup.SaudacaoLab;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class SaudacaoLabTest {
    @Test
    void deveRetornarMensagemFormatada() throws IllegalAccessException {
        String resultado = SaudacaoLab.mensagem(" Gabriel Kleyton");
        assertEquals("Lab ativo para Gabriel Kleyton!", resultado);
    }

    @Test
    void deveRejeitarNomeVazio() {
        assertThrows(IllegalAccessException.class, () -> SaudacaoLab.mensagem(" "));
    }
}
