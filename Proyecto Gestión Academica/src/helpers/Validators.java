package helpers;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Validators {
      
    /**
	 * Verifica que un dato de tipo texto no este vacio
	 * 
	 * @param texto el dato que vamos a verificar
	 * @return devuelve verdadero si el texto esta relleno, falso si esta vacio
	 */
	public static boolean isVoid(String texto) {

		if (texto.isEmpty() || texto.trim().isEmpty()) {
			System.out.println("Error: No debe de estar vacio, por favor escribe algo");
			return true;
		}
		return false;
	}


	public static boolean isValidDouble(String num) {
		try {
			Double.parseDouble(num); // Intenta convertir el input a double
			return true; // Si no hay error, es válido
		} catch (NumberFormatException e) {
			e.printStackTrace();
			return false; // Si hay error, no es válido
		}
	}


    /**
	 * Convierte un String a entero para verificar que sea un entero valido.
	 * 
	 * @param num Un String con el numero que queremos verificar
	 * @return Devuelve verdadero si el numero es un entero, falso si no lo es
	 */
	public static boolean isValidInt(String num) {
		try {
			Integer.parseInt(num); // Intenta convertir String a entero
			return true; // Si no hay error, es válido
		} catch (NumberFormatException e) {
			return false; // Si hay error, no es válido
		}
	}


    public static boolean idIsValid(String id) {
		if (id.length() != 5) {
			return false;
		}

		try {
			Integer.parseInt(id);
		} catch (NumberFormatException e) {
			return false;
		}

		return true;
	}

    public static boolean isValidDate(String fecha) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy", java.util.Locale.ENGLISH);
		try {
			LocalDate.parse(fecha, formatter);
			return true;
		} catch (DateTimeParseException e) {
			return false;
		}

	}

	/**
	 * Verifica que un DNI sea válido
	 * @param dni el DNI a validar
	 * @return true si es válido (no vacío), false si no
	 */
	public static boolean isValidDNI(String dni) {
		return !isVoid(dni) && dni.length() <= 10;
	}

	/**
	 * Verifica que un código de asignatura sea válido
	 * @param codigo el código a validar
	 * @return true si es un entero válido
	 */
	public static boolean isValidCodigoAsignatura(String codigo) {
		return isValidInt(codigo) && Integer.parseInt(codigo) > 0;
	}
}
