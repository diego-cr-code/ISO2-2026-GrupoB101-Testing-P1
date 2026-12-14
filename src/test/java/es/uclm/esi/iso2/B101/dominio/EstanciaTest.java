package es.uclm.esi.iso2.B101.dominio;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

/** Pareja 3: casos del documento teórico P1, apartados 6 a 9. */
class EstanciaTest {
    private static LocalDateTime fecha(String texto) {
        return "NULL".equals(texto) ? null : LocalDateTime.parse(texto);
    }

    private void comprobarEstancia(String entrada, String salida, String esperado) throws Exception {
        LocalDateTime e = fecha(entrada), s = fecha(salida);
        switch (esperado) {
            case "NULA" -> assertThrows(FechaNulaException.class, () -> new Estancia(e, s));
            case "ANTERIOR" -> assertThrows(SalidaAnteriorException.class, () -> new Estancia(e, s));
            default -> {
                Estancia estancia = new Estancia(e, s);
                assertEquals(e, estancia.getEntrada());
                assertEquals(s, estancia.getSalida());
                assertEquals(new BigDecimal(esperado), estancia.calcularCoste());
            }
        }
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource({
        "CP-EU1-01, NULL, NULL, NULA",
        "CP-EU1-02, 2026-03-10T09:00, 2026-03-10T08:59, ANTERIOR",
        "CP-EU1-03, NULL, 2026-03-10T08:59:59.999999999, NULA",
        "CP-EU1-04, 2026-03-10T09:00, 2026-03-10T09:00, 0.00",
        "CP-EU1-05, NULL, 2026-03-10T09:00:00.000000001, NULA",
        "CP-EU1-06, 2026-03-10T09:00, 2026-03-10T11:00, 4.50"
    })
    void eachUseConstructor(String id, String entrada, String salida, String esperado) throws Exception {
        comprobarEstancia(entrada, salida, esperado);
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource({
        "CP-PW1-01, NULL, NULL, NULA",
        "CP-PW1-02, NULL, 2026-03-10T08:59, NULA",
        "CP-PW1-03, NULL, 2026-03-10T08:59:59.999999999, NULA",
        "CP-PW1-04, NULL, 2026-03-10T09:00, NULA",
        "CP-PW1-05, NULL, 2026-03-10T09:00:00.000000001, NULA",
        "CP-PW1-06, NULL, 2026-03-10T11:00, NULA",
        "CP-PW1-07, 2026-03-10T09:00, NULL, NULA",
        "CP-PW1-08, 2026-03-10T09:00, 2026-03-10T08:59, ANTERIOR",
        "CP-PW1-09, 2026-03-10T09:00, 2026-03-10T08:59:59.999999999, ANTERIOR",
        "CP-PW1-10, 2026-03-10T09:00, 2026-03-10T09:00, 0.00",
        "CP-PW1-11, 2026-03-10T09:00, 2026-03-10T09:00:00.000000001, 0.00",
        "CP-PW1-12, 2026-03-10T09:00, 2026-03-10T11:00, 4.50"
    })
    void pairwiseConstructor(String id, String entrada, String salida, String esperado) throws Exception {
        comprobarEstancia(entrada, salida, esperado);
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource({
        "CP-DEC-01, NULL, 2026-03-10T11:00, NULA",
        "CP-DEC-02, 2026-03-10T09:00, 2026-03-10T08:59, ANTERIOR",
        "CP-DEC-03, 2026-03-10T09:00, 2026-03-10T09:15, 0.00",
        "CP-DEC-04, 2026-03-10T09:00, 2026-03-11T01:40, 20.00"
    })
    void decisiones(String id, String entrada, String salida, String esperado) throws Exception {
        comprobarEstancia(entrada, salida, esperado);
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource({
        "CP-MCDC-01, NULL, 2026-03-10T11:00, NULA",
        "CP-MCDC-02, 2026-03-10T09:00, NULL, NULA",
        "CP-MCDC-03, 2026-03-10T09:00, 2026-03-10T08:59, ANTERIOR",
        "CP-MCDC-04, 2026-03-10T09:00, 2026-03-10T09:15, 0.00",
        "CP-MCDC-05, 2026-03-10T09:00, 2026-03-11T01:40, 20.00"
    })
    void mcdc(String id, String entrada, String salida, String esperado) throws Exception {
        comprobarEstancia(entrada, salida, esperado);
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource({
        "CP-EU2-01, 2026-03-10T09:00, 0, 0, 0, 0.00",
        "CP-EU2-02, 2028-02-28T23:00, 1, 30, 0, 0.00",
        "CP-EU2-03, 2026-12-31T23:00, 15, 59, 999999999, 0.00",
        "CP-EU2-04, 2026-03-29T01:30, 29, 0, 0, 0.00",
        "CP-EU2-05, 2026-03-10T09:00, 30, 30, 0, 0.00",
        "CP-EU2-06, 2028-02-28T23:00, 31, 59, 999999999, 0.05",
        "CP-EU2-07, 2026-12-31T23:00, 120, 0, 0, 4.50",
        "CP-EU2-08, 2026-03-29T01:30, 429, 30, 0, 19.95",
        "CP-EU2-09, 2026-03-10T09:00, 430, 59, 999999999, 20.00",
        "CP-EU2-10, 2028-02-28T23:00, 431, 0, 0, 20.00",
        "CP-EU2-11, 2026-12-31T23:00, 1000, 30, 0, 20.00",
        "CP-EU2-12, 2026-03-29T01:30, 1469, 59, 999999999, 20.00",
        "CP-EU2-13, 2026-03-10T09:00, 1470, 0, 0, 20.00",
        "CP-EU2-14, 2028-02-28T23:00, 1471, 30, 0, 20.05",
        "CP-EU2-15, 2026-12-31T23:00, 2910, 59, 999999999, 40.00",
        "CP-EU2-16, 2026-03-29T01:30, 3000, 0, 0, 44.50",
        "CP-EU2-17, 2026-03-10T09:00, 525600, 30, 0, 7300.00"
    })
    void eachUseCoste(String id, String entrada, long minutos, long segundos, long nanos, String esperado) throws Exception {
        LocalDateTime e = fecha(entrada);
        LocalDateTime s = e.plusMinutes(minutos).plusSeconds(segundos).plusNanos(nanos);
        assertEquals(new BigDecimal(esperado), new Estancia(e, s).calcularCoste());
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource({
        "CP-PW2-01, 2026-03-10T09:00, 0, 0, 0, 0.00",
        "CP-PW2-02, 2028-02-28T23:00, 0, 30, 0, 0.00",
        "CP-PW2-03, 2026-12-31T23:00, 0, 59, 999999999, 0.00",
        "CP-PW2-04, 2026-03-29T01:30, 0, 0, 0, 0.00",
        "CP-PW2-05, 2026-03-10T09:00, 1, 30, 0, 0.00",
        "CP-PW2-06, 2028-02-28T23:00, 1, 0, 0, 0.00",
        "CP-PW2-07, 2026-12-31T23:00, 1, 0, 0, 0.00",
        "CP-PW2-08, 2026-03-29T01:30, 1, 59, 999999999, 0.00",
        "CP-PW2-09, 2026-03-10T09:00, 15, 59, 999999999, 0.00",
        "CP-PW2-10, 2028-02-28T23:00, 15, 0, 0, 0.00",
        "CP-PW2-11, 2026-12-31T23:00, 15, 30, 0, 0.00",
        "CP-PW2-12, 2026-03-29T01:30, 15, 30, 0, 0.00",
        "CP-PW2-13, 2026-03-10T09:00, 29, 0, 0, 0.00",
        "CP-PW2-14, 2028-02-28T23:00, 29, 59, 999999999, 0.00",
        "CP-PW2-15, 2026-12-31T23:00, 29, 30, 0, 0.00",
        "CP-PW2-16, 2026-03-29T01:30, 29, 0, 0, 0.00",
        "CP-PW2-17, 2026-03-10T09:00, 30, 0, 0, 0.00",
        "CP-PW2-18, 2028-02-28T23:00, 30, 30, 0, 0.00",
        "CP-PW2-19, 2026-12-31T23:00, 30, 59, 999999999, 0.00",
        "CP-PW2-20, 2026-03-29T01:30, 30, 0, 0, 0.00",
        "CP-PW2-21, 2026-03-10T09:00, 31, 0, 0, 0.05",
        "CP-PW2-22, 2028-02-28T23:00, 31, 30, 0, 0.05",
        "CP-PW2-23, 2026-12-31T23:00, 31, 59, 999999999, 0.05",
        "CP-PW2-24, 2026-03-29T01:30, 31, 0, 0, 0.05",
        "CP-PW2-25, 2026-03-10T09:00, 120, 0, 0, 4.50",
        "CP-PW2-26, 2028-02-28T23:00, 120, 30, 0, 4.50",
        "CP-PW2-27, 2026-12-31T23:00, 120, 59, 999999999, 4.50",
        "CP-PW2-28, 2026-03-29T01:30, 120, 0, 0, 4.50",
        "CP-PW2-29, 2026-03-10T09:00, 429, 0, 0, 19.95",
        "CP-PW2-30, 2028-02-28T23:00, 429, 30, 0, 19.95",
        "CP-PW2-31, 2026-12-31T23:00, 429, 59, 999999999, 19.95",
        "CP-PW2-32, 2026-03-29T01:30, 429, 0, 0, 19.95",
        "CP-PW2-33, 2026-03-10T09:00, 430, 0, 0, 20.00",
        "CP-PW2-34, 2028-02-28T23:00, 430, 30, 0, 20.00",
        "CP-PW2-35, 2026-12-31T23:00, 430, 59, 999999999, 20.00",
        "CP-PW2-36, 2026-03-29T01:30, 430, 0, 0, 20.00",
        "CP-PW2-37, 2026-03-10T09:00, 431, 0, 0, 20.00",
        "CP-PW2-38, 2028-02-28T23:00, 431, 30, 0, 20.00",
        "CP-PW2-39, 2026-12-31T23:00, 431, 59, 999999999, 20.00",
        "CP-PW2-40, 2026-03-29T01:30, 431, 0, 0, 20.00",
        "CP-PW2-41, 2026-03-10T09:00, 1000, 0, 0, 20.00",
        "CP-PW2-42, 2028-02-28T23:00, 1000, 30, 0, 20.00",
        "CP-PW2-43, 2026-12-31T23:00, 1000, 59, 999999999, 20.00",
        "CP-PW2-44, 2026-03-29T01:30, 1000, 0, 0, 20.00",
        "CP-PW2-45, 2026-03-10T09:00, 1469, 0, 0, 20.00",
        "CP-PW2-46, 2028-02-28T23:00, 1469, 30, 0, 20.00",
        "CP-PW2-47, 2026-12-31T23:00, 1469, 59, 999999999, 20.00",
        "CP-PW2-48, 2026-03-29T01:30, 1469, 0, 0, 20.00",
        "CP-PW2-49, 2026-03-10T09:00, 1470, 0, 0, 20.00",
        "CP-PW2-50, 2028-02-28T23:00, 1470, 30, 0, 20.00",
        "CP-PW2-51, 2026-12-31T23:00, 1470, 59, 999999999, 20.00",
        "CP-PW2-52, 2026-03-29T01:30, 1470, 0, 0, 20.00",
        "CP-PW2-53, 2026-03-10T09:00, 1471, 0, 0, 20.05",
        "CP-PW2-54, 2028-02-28T23:00, 1471, 30, 0, 20.05",
        "CP-PW2-55, 2026-12-31T23:00, 1471, 59, 999999999, 20.05",
        "CP-PW2-56, 2026-03-29T01:30, 1471, 0, 0, 20.05",
        "CP-PW2-57, 2026-03-10T09:00, 2910, 0, 0, 40.00",
        "CP-PW2-58, 2028-02-28T23:00, 2910, 30, 0, 40.00",
        "CP-PW2-59, 2026-12-31T23:00, 2910, 59, 999999999, 40.00",
        "CP-PW2-60, 2026-03-29T01:30, 2910, 0, 0, 40.00",
        "CP-PW2-61, 2026-03-10T09:00, 3000, 0, 0, 44.50",
        "CP-PW2-62, 2028-02-28T23:00, 3000, 30, 0, 44.50",
        "CP-PW2-63, 2026-12-31T23:00, 3000, 59, 999999999, 44.50",
        "CP-PW2-64, 2026-03-29T01:30, 3000, 0, 0, 44.50",
        "CP-PW2-65, 2026-03-10T09:00, 525600, 0, 0, 7300.00",
        "CP-PW2-66, 2028-02-28T23:00, 525600, 30, 0, 7300.00",
        "CP-PW2-67, 2026-12-31T23:00, 525600, 59, 999999999, 7300.00",
        "CP-PW2-68, 2026-03-29T01:30, 525600, 0, 0, 7300.00"
    })
    void pairwiseCoste(String id, String entrada, long minutos, long segundos, long nanos, String esperado) throws Exception {
        LocalDateTime e = fecha(entrada);
        LocalDateTime s = e.plusMinutes(minutos).plusSeconds(segundos).plusNanos(nanos);
        assertEquals(new BigDecimal(esperado), new Estancia(e, s).calcularCoste());
    }
}
