import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Empleado Tiempo Completo
        Empleado t1 = new EmpleadoTiempoCompleto("Ana", "Gómez", "E001", 1500.00);

        // Empleado Por Horas
        System.out.println("Empleado por horas:");
        System.out.print("Ingrese nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese apellido: ");
        String apellido = sc.nextLine();

        System.out.print("Ingrese horas trabajadas: ");
        double horas;
        if (sc.hasNextDouble()) {
            horas = sc.nextDouble();
        } else {
            horas = 120; // valor por defecto
            sc.next(); // limpiar buffer
        }

        // Pago por hora fijo
        double pagoPorHora = 8.50;

        // Crear empleado por horas (ID generado automáticamente)
        Empleado h1 = new EmpleadoPorHoras(nombre, apellido, 0.0, horas, pagoPorHora);

        // Lista de empleados (polimorfismo)
        List<Empleado> empleados = new ArrayList<>();
        empleados.add(t1);
        empleados.add(h1);

        System.out.println("\n=== Información de empleados ===");
        for (Empleado e : empleados) {
            e.mostrarInformacion();
            System.out.println();
        }

        sc.close();
    }
}
