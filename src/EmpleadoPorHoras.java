public class EmpleadoPorHoras extends Empleado {
    private double horasTrabajadas;
    private double pagoPorHora;

    private static int contadorID = 1; // contador para generar IDs automáticos

    public EmpleadoPorHoras(String nombre, String apellido, double salarioBase,
                            double horasTrabajadas, double pagoPorHora) {
        super(nombre, apellido, generarID(), salarioBase);
        this.horasTrabajadas = horasTrabajadas;
        this.pagoPorHora = pagoPorHora;
    }

    // Método privado para generar ID automático
    private static String generarID() {
        String id = "H" + String.format("%03d", contadorID);
        contadorID++;
        return id;
    }

    @Override
    public double calcularSalario() {
        return horasTrabajadas * pagoPorHora;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("----- Empleado Por Horas -----");
        System.out.println("Nombre: " + getNombre() + " " + getApellido());
        System.out.println("ID: " + getId());
        System.out.printf("Horas trabajadas: %.2f\n", horasTrabajadas);
        System.out.printf("Pago por hora: %.2f\n", pagoPorHora);
        System.out.printf("Salario calculado: %.2f\n", calcularSalario());
    }

    //Getters y setters
    public double getHorasTrabajadas() { return horasTrabajadas; }
    public void setHorasTrabajadas(double horasTrabajadas) { this.horasTrabajadas = horasTrabajadas; }

    public double getPagoPorHora() { return pagoPorHora; }
    public void setPagoPorHora(double pagoPorHora) { this.pagoPorHora = pagoPorHora; }
}
