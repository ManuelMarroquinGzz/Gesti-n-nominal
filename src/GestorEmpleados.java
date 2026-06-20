import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class GestorEmpleados {
    private List<Empleado> empleados;
    private final String ARCHIVO_DATOS = "empleados.dat";

    public GestorEmpleados() {
        this.empleados = cargarDatos();
    }

    public void agregarEmpleado(Empleado emp) {
        empleados.add(emp);
        guardarDatos();
    }

    public void listarEmpleados() {
        if (empleados.isEmpty()) {
            System.out.println("No hay empleados registrados.");
            return;
        }
        empleados.forEach(System.out::println);
    }

    public Optional<Empleado> buscarPorId(String id) {
        return empleados.stream().filter(e -> e.getId().equals(id)).findFirst();
    }

    public double calcularNominaTotal() {
        return empleados.stream().mapToDouble(Empleado::calcularSalario).sum();
    }

    private void guardarDatos() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO_DATOS))) {
            oos.writeObject(empleados);
        } catch (IOException e) {
            System.err.println("Error al guardar datos: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private List<Empleado> cargarDatos() {
        File file = new File(ARCHIVO_DATOS);
        if (!file.exists()) return new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Empleado>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new ArrayList<>();
        }
    }
}