package es.uclm.esi.iso2.B101.dominio;

/** Falta la fecha de entrada o la de salida. */
public class FechaNulaException extends Exception {

    private static final long serialVersionUID = 1L;

    public FechaNulaException(String mensaje) {
        super(mensaje);
    }
}
