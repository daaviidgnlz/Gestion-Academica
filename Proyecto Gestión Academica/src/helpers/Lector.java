package helpers;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Lector {
        private static Scanner scan = null; // Scanner es una clase que permite leer datos de entrada desde la consola

	public static Scanner getLector() {

		if (scan == null) {
			scan = new Scanner(System.in);
		}

		return scan;
	}

	public static void cierraLector() { // cierra el lector de teclado
		scan = null; 
    }
    
    public static String pedirNombre(String texto) {
		String nombre = "";
		getLector();

		do {
			System.out.println(texto);
			nombre = scan.nextLine();
		} while (Validators.isVoid(nombre));

		return nombre;
	}


    public static LocalDate pedirFecha(String texto) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy", java.util.Locale.ENGLISH);
		String fechaString = "";
		LocalDate fecha = null;
		getLector();

		do {
			System.out.println(texto);
			fechaString = scan.nextLine();
			if (Validators.isValidDate(fechaString)) {
				try {
					fecha = LocalDate.parse(fechaString, formatter);
				} catch (DateTimeParseException e) {
					System.err.println("Error: La fecha no es válida, comprueba que el formato sea el especificado.");
				}

			} else {
				System.err.println("Error: La fecha no es válida, comprueba que el formato sea el especificado.");
			}
		} while (!Validators.isValidDate(fechaString));
		return fecha;
	}

    /**
	 * Pide un dato de tipo Double para utilizar como dato, sea un numero
	 * cualquiera, un saldo,etc.
	 * 
	 * @param texto El mensaje a mostrar para saber el dato que estamos rellenando.
	 * @return Devuelve un double.
	 */
	public static double pedirDouble(String texto) {

		String num;
		getLector();

		while (true) {
			System.out.println(texto);
			num = scan.nextLine();

			if (Validators.isValidDouble(num)) {
				return Double.parseDouble(num);
			} else {
				System.err.println("Error: El valor introducido no es un número válido.");
			}
		}
	}

	public static boolean pedirSioNo(String texto) {
		getLector();
		System.out.println(texto);
		String respuesta = scan.nextLine();
		if (respuesta.equalsIgnoreCase("s")) {
			return true;
		} else if (respuesta.equalsIgnoreCase("n")) {
			return false;
		} else {
			System.err.println("Error: Opción no válida.");
			return pedirSioNo(texto);
		}
	}

	public static int pedirEntero(String string) {
		getLector();
		while (true) {
			System.out.println(string);
			String num = scan.nextLine();
			if (Validators.isValidInt(num)) {
				return Integer.parseInt(num);
			} else {
				System.err.println("Error: El valor introducido no es un número válido.");
			}
		}
	}

	/**
	 * Pide un DNI válido al usuario
	 * @param texto El mensaje a mostrar
	 * @return El DNI ingresado
	 */
	public static String pedirDNI(String texto) {
		String dni = "";
		getLector();
		do {
			System.out.println(texto);
			dni = scan.nextLine();
		} while (Validators.isVoid(dni) || dni.length() > 10);
		return dni;
	}

	/**
	 * Pide un código de asignatura válido al usuario
	 * @param texto El mensaje a mostrar
	 * @return El código de asignatura ingresado
	 */
	public static int pedirCodigoAsignatura(String texto) {
		getLector();
		while (true) {
			System.out.println(texto);
			String codigo = scan.nextLine();
			if (Validators.isValidCodigoAsignatura(codigo)) {
				return Integer.parseInt(codigo);
			} else {
				System.err.println("Error: El código debe ser un número positivo válido.");
			}
		}
	}

	/**
	 * Pide una opción de menú al usuario
	 * @param texto El mensaje a mostrar
	 * @return La opción seleccionada
	 */
	public static int pedirOpcion(String texto) {
		return pedirEntero(texto);
	}

	/**
	 * Pide un apellido válido al usuario
	 * @param texto El mensaje a mostrar
	 * @return El apellido ingresado
	 */
	public static String pedirApellido(String texto) {
		String apellido = "";
		getLector();
		do {
			System.out.println(texto);
			apellido = scan.nextLine();
		} while (Validators.isVoid(apellido));
		return apellido;
	}
}
