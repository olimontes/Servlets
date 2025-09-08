package io.github.frank.frankmontesapp1;

/**
 * Classe para a lógica de conversão de unidades.
 * Suporta conversão de Temperatura (Celsius para Fahrenheit e vice-versa)
 * e Distância (metros para centímetros e vice-versa).
 */
public class Conversor {

    private double valor;
    private String unidadeOrigem;
    private String unidadeDestino;

    public Conversor(double valor, String unidadeOrigem, String unidadeDestino) {
        this.valor = valor;
        this.unidadeOrigem = unidadeOrigem;
        this.unidadeDestino = unidadeDestino;
    }

    /**
     * Realiza a conversão com base nas unidades fornecidas.
     * @return O valor convertido.
     * @throws IllegalArgumentException se as unidades forem incompatíveis ou inválidas.
     */
    public double converter() {
        // Conversão de Temperatura
        if (unidadeOrigem.equals("celsius") && unidadeDestino.equals("fahrenheit")) {
            return (valor * 9/5) + 32;
        }
        if (unidadeOrigem.equals("fahrenheit") && unidadeDestino.equals("celsius")) {
            return (valor - 32) * 5/9;
        }
        
        // Conversão de Distância
        if (unidadeOrigem.equals("metros") && unidadeDestino.equals("centimetros")) {
            return valor * 100;
        }
        if (unidadeOrigem.equals("centimetros") && unidadeDestino.equals("metros")) {
            return valor / 100;
        }

        throw new IllegalArgumentException("Conversão de unidades inválida ou incompatível.");
    }
}