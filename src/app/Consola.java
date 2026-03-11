package app;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Consola {

	private Scanner sc;

	public Consola(Scanner keyboard) {
		this.sc = keyboard;
	}

	private void limpiarPantalla() {
		sc.nextLine();
	}

	public String leerTexto() {
		System.out.print("Introduce una cadena: ");
		return sc.nextLine();
	}

	public int leerEntero() {
		int value = 0;
		boolean valid = false;

		do {
			try {
				System.out.print("Introduce un entero: ");
				value = sc.nextInt();
				valid = true;
			} catch (InputMismatchException e) {
				System.err.println("Error: no es un entero válido.");
			} finally {
				limpiarPantalla();
			}
		} while (!valid);

		return value;
	}

	public void pausa() {
	}

	public String leerImporte(String mensaje) {
		return mensaje;
	}
}
