import java.io.Serializable;

public abstract class Empleado implements Serializable {
    private static final long serialVersionUID = 1L;
    private String id;
    private String nombre;
    private String departamento;

    public Empleado(String id, String nombre, String departamento) {
        this.id = id;
        this.nombre = nombre;
        this.departamento = departamento;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDepartamento() { return departamento; }

    public abstract double calcularSalario();

    @Override
    public String toString() {
        return String.format("ID: %s | %s | Depto: %s | Salario: $%.2f", 
                id, nombre, departamento, calcularSalario());
    }
}