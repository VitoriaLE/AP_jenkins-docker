package br.com.projeto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ConversorTemperaturaTest {

    private ConversorTemperatura conversor;

    @BeforeEach
    void setUp() {
        conversor = new ConversorTemperatura();
    }

    @Test
    @DisplayName("Caso de Teste 1: Converter 32°F (ponto de fusão) e 212°F (ponto de ebulição) para Celsius")
    void deveConverterFahrenheitParaCelsiusComSucesso() {
        assertEquals(0.0, conversor.fahrenheitParaCelsius(32.0), 0.001, "32°F deve corresponder a 0°C");
        assertEquals(100.0, conversor.fahrenheitParaCelsius(212.0), 0.001, "212°F deve corresponder a 100°C");
    }

    @Test
    @DisplayName("Caso de Teste 2: Converter 0°C (ponto de fusão) e 100°C (ponto de ebulição) para Fahrenheit")
    void deveConverterCelsiusParaFahrenheitComSucesso() {
        assertEquals(32.0, conversor.celsiusParaFahrenheit(0.0), 0.001, "0°C deve corresponder a 32°F");
        assertEquals(212.0, conversor.celsiusParaFahrenheit(100.0), 0.001, "100°C deve corresponder a 212°F");
    }

    @Test
    @DisplayName("Caso de Teste 3: Converter -40°F e -40°C (ponto de equivalência das escalas)")
    void deveConverterTemperaturaNegativaEquivalente() {
        assertEquals(-40.0, conversor.fahrenheitParaCelsius(-40.0), 0.001, "-40°F deve corresponder a -40°C");
        assertEquals(-40.0, conversor.celsiusParaFahrenheit(-40.0), 0.001, "-40°C deve corresponder a -40°F");
    }
}