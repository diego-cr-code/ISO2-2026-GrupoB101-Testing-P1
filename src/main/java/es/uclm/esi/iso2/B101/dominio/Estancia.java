
package es.uclm.esi.iso2.B101.dominio;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;

/**
 * Estancia en el aparcamiento. Es inmutable y valida sus datos en el constructor,
 * de modo que nunca puede existir una estancia inválida.
 */
public class Estancia {

    private static final long MINUTOS_GRATIS = 30;
    private static final long MINUTOS_POR_DIA = 24 * 60;
    private static final BigDecimal PRECIO_MINUTO = new BigDecimal("0.05");
    private static final BigDecimal TOPE_DIARIO = new BigDecimal("20");

    private final LocalDateTime entrada;
    private final LocalDateTime salida;

    public Estancia(LocalDateTime entrada, LocalDateTime salida)
            throws FechaNulaException, SalidaAnteriorException {
        if (entrada == null || salida == null) {
            throw new FechaNulaException("Las fechas de entrada y salida no pueden ser nulas.");
        }
        if (salida.isBefore(entrada)) {
            throw new SalidaAnteriorException("La fecha de salida no puede ser anterior a la de entrada.");
        }
        this.entrada = entrada;
        this.salida = salida;
    }

    public LocalDateTime getEntrada() {
        return entrada;
    }

    public LocalDateTime getSalida() {
        return salida;
    }

    /** Coste total: 30 min gratis, 0,05 €/min a partir de ahí, con tope de 20 € por cada día. */
    public BigDecimal calcularCoste() {
        long minutos = Duration.between(entrada, salida).toMinutes();
        long minutosCobrables = Math.max(0, minutos - MINUTOS_GRATIS);

        long diasCompletos = minutosCobrables / MINUTOS_POR_DIA;
        long restoMinutos = minutosCobrables % MINUTOS_POR_DIA;

        BigDecimal costeResto = PRECIO_MINUTO.multiply(BigDecimal.valueOf(restoMinutos)).min(TOPE_DIARIO);
        return TOPE_DIARIO.multiply(BigDecimal.valueOf(diasCompletos))
                .add(costeResto)
                .setScale(2);
    }
}
