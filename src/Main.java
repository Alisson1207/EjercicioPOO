import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Empleado Tiempo Completo - datos quemados
        Empleado t1 = new EmpleadoTiempoCompleto("Ana", "Gómez", "E003", 1500.00);

        // Empleado Por Horas
        System.out.println("Empleado por horas:");

        // Validaciones
        String nombre;
        do {
            System.out.print("Ingrese nombre: ");
            nombre = sc.nextLine().trim();
            if (nombre.isEmpty()) {
                System.out.println("⚠️ El nombre no puede estar vacío. Intente nuevamente.");
            }
        } while (nombre.isEmpty());

        String apellido;
        do {
            System.out.print("Ingrese apellido: ");
            apellido = sc.nextLine().trim();
            if (apellido.isEmpty()) {
                System.out.println("⚠️ El apellido no puede estar vacío. Intente nuevamente.");
            }
        } while (apellido.isEmpty());

        double horas = 0.0;
        boolean horasValidas = false;
        do {
            System.out.print("Ingrese horas trabajadas: ");
            if (sc.hasNextDouble()) {
                horas = sc.nextDouble();
                if (horas > 0) {
                    horasValidas = true;
                } else {
                    System.out.println("⚠️ Las horas deben ser un número positivo.");
                }
            } else {
                System.out.println("⚠️ Entrada inválida. Debe ingresar un número.");
                sc.next();
            }
        } while (!horasValidas);

        // Pago por hora fijo
        double pagoPorHora = 8.50;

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
