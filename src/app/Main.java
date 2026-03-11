package app;

public class Main {

	public static void main(String[] args) {

		Plantilla plantilla = new Plantilla(0, null, null, 0);

		Plantilla p1 = new Plantilla(1, "Juan", "Barragan", 10);
		Plantilla p2 = new Plantilla(2, "Ana", "Rodriguez", 5);
		Plantilla g1 = new Plantilla(3, "Carlos", "Barragan", 1000);

		plantilla.agregarEmpleado(p1);
		plantilla.agregarEmpleado(p2);
		plantilla.agregarEmpleado(g1);

		plantilla.mostrarEmpleados();

		System.out.println();

	}
}