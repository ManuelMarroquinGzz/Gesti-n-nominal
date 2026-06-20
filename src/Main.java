public class Main {
    public static void main(String[] args) {
        GestorEmpleados gestor = new GestorEmpleados();

        System.out.println("--- Inicializando Sistema de Nomina ---");
        
        // Simular inserciones si el archivo esta vacio
        if (gestor.calcularNominaTotal() == 0) {
            gestor.agregarEmpleado(new EmpleadoAsalariado("E001", "Manuel Gonzalez", "Desarrollo", 3500.00));
            gestor.agregarEmpleado(new EmpleadoPorHoras("E002", "Ana Lopez", "Soporte", 40, 25.0));
        }

        System.out.println("\nLista de Empleados Registrados:");
        gestor.listarEmpleados();

        System.out.println(String.format("\nNomina Total a Pagar: $%.2f", gestor.calcularNominaTotal()));
    }
}