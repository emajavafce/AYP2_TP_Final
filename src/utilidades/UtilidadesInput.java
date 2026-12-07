package utilidades;

import excepciones.formato.DniFormatoIncorrectoEx;
import excepciones.formato.FormatoExcepciones;

import java.util.Scanner;

public class UtilidadesInput {


    /**
     * Verifica si el formato del nombre es correcto
     */
    public static boolean nombreCorrecto(String nombre) {
        return nombre.matches("^[A-Za-zÁÉÍÓÚáéíóúÑñ]+(\\s[A-Za-zÁÉÍÓÚáéíóúÑñ]+)*$");
    }

    /**
     * Verifica si el formato del apellido es correcto
     */
    public static boolean apellidoCorrecto(String ap) {
        return ap.matches("^[A-Za-zÁÉÍÓÚáéíóúÑñ]+(\\s[A-Za-zÁÉÍÓÚáéíóúÑñ]+)*$");
    }

    /**
     * Verifica si el formato del dni es correcto
     */
    public static boolean dniCorrecto(String dni) {
        return dni.matches("^\\d{7,8}$");
    }

    /**
     * Verifica si el formato del alias es correcto
     *
     */
    public static boolean aliasCorrecto(String alias) {
        return alias.matches("^[a-zA-Z]+\\.[a-zA-Z]+\\.[a-zA-Z]+$") && alias.length() <= 20;
    }

    /**
     * Se solicita el DNI al cliente
     */
    public static String pedirDni(Scanner scanner) throws FormatoExcepciones {
        System.out.print("Ingrese el DNI: ");
        String dni = scanner.nextLine();
        if (!dniCorrecto(dni)) {
            throw new DniFormatoIncorrectoEx();
        }
        return dni;
    }

    public static boolean edadCorrecta(int edad) {
        return 15 < edad && edad < 121;
    }
}
