package es.uclm.esi.iso2.B101.presentacion;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Scanner;

import es.uclm.esi.iso2.B101.dominio.Estancia;

public class AppP1 {

    public static final DateTimeFormatter FORMATO = DateTimeFormatter
            .ofPattern("dd/MM/uuuu HH:mm")
            .withResolverStyle(ResolverStyle.STRICT);
    private static final Scanner lector = new Scanner(System.in);

    public static void main(String[] args) {
        boolean correcto = false;
        while (!correcto) {
            LocalDateTime entrada = leerFechaHora("Ticket de entrada");
            LocalDateTime salida = leerFechaHora("Ticket de salida");
            
            try {
                Estancia estancia = new Estancia(entrada, salida);
                System.out.printf("Coste total de la estancia: %.2f euros", estancia.calcularCoste());
                correcto = true;
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    public static LocalDateTime leerFechaHora(String mensaje) {
        while (true) {
            System.out.print(mensaje + " (dd/MM/yyyy HH:mm): ");
            try {
                return LocalDateTime.parse(lector.nextLine().trim(), FORMATO);
            } catch (DateTimeParseException e) {
                System.out.println("Formato no válido, inténtelo de nuevo.");
            }
        }
    }
}