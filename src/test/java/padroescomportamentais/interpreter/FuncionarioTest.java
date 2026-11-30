package padroescomportamentais.interpreter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FuncionarioTest {

    @Test
    void deveCalcularExpressaoComFormula() {
        Funcionario funcionario = new Funcionario();
        funcionario.setSalarioBase(500.00);
        funcionario.setDiasTrabalhados(5);
        funcionario.setDiaria(50.00);
        assertEquals(750, funcionario.calcularSalario());
    }

}




