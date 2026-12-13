package es.uclm.esi.iso2.B101.dominio;

/** La fecha de salida es anterior a la de entrada. */
public class SalidaAnteriorException extends Exception {

    private static final long serialVersionUID = 1L;

    public SalidaAnteriorException(String mensaje) {
        super(mensaje);
    }
}
