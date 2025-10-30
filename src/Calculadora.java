/**
 * Classe essencial que encapsula a lógica de negócio.
 * Responsável por realizar as operações matemáticas básicas.
 */
public class Calculadora {

    /**
     * Realiza a operação de adição entre dois operandos.
     * @param valor1 O primeiro operando.
     * @param valor2 O segundo operando.
     * @return A soma dos dois valores.
     */
    public double somar(double valor1, double valor2) {
        return valor1 + valor2;
    }

    /**
     * Realiza a operação de subtração entre dois operandos.
     * @param valor1 O valor do qual se subtrai.
     * @param valor2 O valor a ser subtraído.
     * @return A diferença entre os dois valores.
     */
    public double subtrair(double valor1, double valor2) {
        return valor1 - valor2;
    }

    /**
     * Realiza a operação de multiplicação entre dois operandos.
     * @param valor1 O primeiro fator.
     * @param valor2 O segundo fator.
     * @return O produto dos dois fatores.
     */
    public double multiplicar(double valor1, double valor2) {
        return valor1 * valor2;
    }

    /**
     * Realiza a operação de divisão. Inclui uma verificação crítica.
     * @param valor1 O dividendo.
     * @param valor2 O divisor.
     * @return O quociente da divisão.
     * @throws ArithmeticException Se o divisor for zero, prevenindo uma falha.
     */
    public double dividir(double valor1, double valor2) throws ArithmeticException {
        // Validação de segurança para divisões matemáticas.
        if (valor2 == 0.0) {
            throw new ArithmeticException("Tentativa de Divisão por Zero. Operação Indefinida.");
        }
        return valor1 / valor2;
    }

    /**
     * Calcula o valor da porcentagem.
     * @param valor O valor atual no display.
     * @return O valor dividido por 100.
     */
    public double calcularPorcentagem(double valor) {
        return valor / 100.0;
    }

}