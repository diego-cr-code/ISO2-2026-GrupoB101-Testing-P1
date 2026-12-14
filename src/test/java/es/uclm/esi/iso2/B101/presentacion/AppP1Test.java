package es.uclm.esi.iso2.B101.presentacion;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.Locale;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Isolated;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

/** La clase AppP1 usa Scanner estático. Cada caso la carga de nuevo tras redirigir System.in. */
@Isolated
class AppP1Test {
    private static final String APP = "es.uclm.esi.iso2.B101.presentacion.AppP1";
    private static final String VALIDA = "10/03/2026 09:00";
    private static final String ERROR = "Formato no válido";

    @FunctionalInterface
    private interface Accion { void ejecutar(Class<?> app, ByteArrayOutputStream salida) throws Exception; }

    private void conConsola(String entrada, Accion accion) throws Exception {
        InputStream anteriorIn = System.in;
        PrintStream anteriorOut = System.out;
        Locale anteriorLocale = Locale.getDefault(Locale.Category.FORMAT);
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        URL clases = AppP1.class.getProtectionDomain().getCodeSource().getLocation();
        try (PrintStream captura = new PrintStream(bytes, true, StandardCharsets.UTF_8);
             URLClassLoader aislado = new URLClassLoader(new URL[]{clases}, AppP1.class.getClassLoader()) {
                 @Override protected Class<?> loadClass(String nombre, boolean resolver) throws ClassNotFoundException {
                     if (!APP.equals(nombre)) return super.loadClass(nombre, resolver);
                     synchronized (getClassLoadingLock(nombre)) {
                         Class<?> c = findLoadedClass(nombre);
                         if (c == null) c = findClass(nombre);
                         if (resolver) resolveClass(c);
                         return c;
                     }
                 }
             }) {
            System.setIn(new ByteArrayInputStream(entrada.getBytes(StandardCharsets.UTF_8)));
            System.setOut(captura);
            Locale.setDefault(Locale.Category.FORMAT, Locale.forLanguageTag("es-ES"));
            accion.ejecutar(Class.forName(APP, true, aislado), bytes);
        } finally {
            System.setIn(anteriorIn);
            System.setOut(anteriorOut);
            Locale.setDefault(Locale.Category.FORMAT, anteriorLocale);
        }
    }

    // UP3: Each Use y Pairwise coinciden; una ejecución por valor T1..T9.
    @ParameterizedTest(name = "{0}")
    @CsvSource(value = {
        "CP-EU3-01|10/03/2026 09:00|false",
        "CP-EU3-02|abc|true",
        "CP-EU3-03|10-03-2026 09:00|true",
        "CP-EU3-04|''|true",
        "CP-EU3-05|'  10/03/2026 09:00  '|false",
        "CP-EU3-06|10/03/2026 09:60|true",
        "CP-EU3-07|10/03/2026 24:00|true",
        "CP-EU3-08|31/02/2026 10:00|true",
        "CP-EU3-09|'   '|true"
    }, delimiter = '|', ignoreLeadingAndTrailingWhitespace = false)
    void leerFechaHora(String id, String texto, boolean errorEsperado) throws Exception {
        // La fecha de recuperación permite comprobar el reintento sin bloquear el Scanner.
        conConsola(texto + "\n" + VALIDA + "\n", (app, salida) -> {
            Object fecha = app.getMethod("leerFechaHora", String.class).invoke(null, "Ticket");
            assertEquals(LocalDateTime.of(2026, 3, 10, 9, 0), fecha);
            assertEquals(errorEsperado, salida.toString(StandardCharsets.UTF_8).contains(ERROR));
        });
    }

    // Caso de interfaz compartido por los apartados 8 y 9.
    @Test
    void CP_DEC_05_y_MCDC_interfaz() throws Exception {
        String entrada = "abc\n10/03/2026 09:00\n10/03/2026 08:00\n10/03/2026 09:00\n10/03/2026 11:00\n";
        conConsola(entrada, (app, salida) -> {
            app.getMethod("main", String[].class).invoke(null, (Object) new String[0]);
            String texto = salida.toString(StandardCharsets.UTF_8);
            assertTrue(texto.contains(ERROR), texto);
            assertTrue(texto.contains("Error: La fecha de salida no puede ser anterior"), texto);
            assertTrue(texto.contains("Coste total de la estancia: 4,50 euros"), texto);
        });
    }
}
