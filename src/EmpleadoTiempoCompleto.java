public class EmpleadoTiempoCompleto extends Empleado {

    public EmpleadoTiempoCompleto(String nombre, String apellido, String id, double salarioBase) {
        super(nombre, apellido, id, salarioBase);
    }

    @Override
    public double calcularSalario() {
        double base = getSalarioBase();
        double bono = base * 0.10;
        return base + bono;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("----- Empleado Tiempo Completo -----");
        System.out.println("Nombre: " + getNombre() + " " + getApellido());
        System.out.println("ID: " + getId());
        System.out.printf("Salario base: %.2f\n", getSalarioBase());
        System.out.printf("Salario con bono (10%%): %.2f\n", calcularSalario());
    }
}

