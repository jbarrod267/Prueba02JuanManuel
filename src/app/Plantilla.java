package app;

import java.util.ArrayList;
import java.util.List;

public class Plantilla {

	private List<Empleado> empleados;

	public Plantilla(int i, String string, String string2, int j) {
		empleados = new ArrayList<>();
	}

	public void agregarEmpleado(Empleado p1) {
		empleados.add(p1);
	}

	public List<Empleado> getEmpleadosPorNombre() {
		return empleados;
	}

	public void mostrarEmpleados() {
	}

	public void agregarEmpleado(Plantilla p1) {
	}

}