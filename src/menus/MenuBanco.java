package menus;

import dominio.*;
import excepciones.banco.*;
import excepciones.formato.*;
import utilidades.UtilidadesInput;

import java.util.Collection;
import java.util.Scanner;

public class MenuBanco extends Menu {

    public MenuBanco(Banco banco, Scanner scanner) {
        super(banco, scanner);
    }

    /**
     * Menu interactivo del Banco
     */
    public void ejecutar() {
        int opcion = 0;
        while (opcion != 5) {
            System.out.println(" --- MENU DEL BANCO ---\n1-Agregar cliente\n2-Listar clientes\n3-Buscar cliente\n4-Eliminar cliente\n5-Salir");
            System.out.print("Ingrese su opcion: ");
            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException ex) {
                System.out.println("[ERROR] Formato incorrecto. Ingrese un número válido.");
                continue;
            }
            switch (opcion) {
                case 1:
                    agregar();
                    break;
                case 2:
                    listar();
                    break;
                case 3:
                    buscar();
                    break;
                case 4:
                    eliminar();
                    break;
                case 5:
                    System.out.println("[INFO] Saliendo del menu del Banco.");
                    break;
                default:
                    System.out.println("[ERROR] Opcion incorrecta. Intente nuevamente.");
            }
        }
    }

    /**
     * Solicita el apellido del cliente
     */
    private String pedirApellido() {
        while (true) {
            try {
                System.out.print("Ingrese el apellido: ");
                String apellido = scanner.nextLine();
                if (!UtilidadesInput.apellidoCorrecto(apellido)) {
                    throw new FormatoApellidoIncorrectoEx();
                }
                return apellido;
            } catch (FormatoApellidoIncorrectoEx ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    /**
     * Solicita el nombre del cliente
     */
    private String pedirNombre() {
        while (true) {
            try {
                System.out.print("Ingrese el nombre: ");
                String nombre = scanner.nextLine();
                if (!UtilidadesInput.nombreCorrecto(nombre)) {
                    throw new FormatoNombreIncorrectoEx();
                }
                return nombre;
            } catch (FormatoNombreIncorrectoEx ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    /**
     * Se solicita la edad del cliente. Debe tener mas de 15 años y menos de 121
     */
    private int pedirEdad() {
        while (true) {
            try {
                System.out.print("Ingrese la edad: ");
                int edad;
                edad = Integer.parseInt(scanner.nextLine());
                if (!UtilidadesInput.edadCorrecta(edad)) {
                    throw new EdadIncorrectaEx();
                }
                return edad;
            } catch (NumberFormatException ex) {
                System.out.println("[ERROR] La edad debe ser un numero.");
            } catch (EdadIncorrectaEx ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    /**
     * Agrega un cliente al registro del Banco
     */
    private void agregar() {
        while (true) {
            try {
                String dni = UtilidadesInput.pedirDni(scanner);
                if(this.banco.existeCliente(dni)){
                    throw new DniRegistradoEx();
                }
                String nombre = this.pedirNombre();
                String apellido = this.pedirApellido();
                int edad = this.pedirEdad();
                this.banco.agregarCliente(new Cliente(banco, nombre, apellido, dni, edad));
                System.out.println("[INFO] El cliente ha sido agregado correctamente.");
                return;
            } catch (BancoExcepciones ex) {
                System.out.println(ex.getMessage() + " Intente nuevamente con otro DNI.");
            } catch (FormatoExcepciones ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    /**
     * Muestra todos los clientes registrados hasta el momento
     */
    private void listar() {
        try {
            Collection<Cliente> clientes = banco.getClientesRegistrados();
            System.out.println("[INFO] Clientes registrados:");
            for (Cliente cliente : clientes) {
                System.out.println("\t" + cliente.datosPersonales());
            }
        } catch (BancoExcepciones ex) {
            System.out.println(ex.getMessage());
        }
    }

    /**
     * Busca un cliente dentro de los registro del Banco
     */
    private void buscar() {
        while (true) {
            try {
                String dni = UtilidadesInput.pedirDni(scanner);
                Cliente cliente = banco.buscarClientePorDni(dni);
                System.out.println("[INFO] El cliente buscado es:");
                System.out.println("\t" + cliente.datosPersonales());
                return;
            } catch (FormatoExcepciones | BancoExcepciones ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    /**
     * Elimina un cliente de los registros del Banco
     */
    private void eliminar() {
        while (true) {
            try {
                String dni = UtilidadesInput.pedirDni(scanner);
                banco.eliminarCliente(dni);
                System.out.println("[INFO] El cliente ha sido eliminado.");
                return;
            } catch (FormatoExcepciones | BancoExcepciones ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

}
