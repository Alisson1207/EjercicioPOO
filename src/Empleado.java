public class Empleado {
    private String nombre;
    private String apellido;
    private String id;
    private double salarioBase;

    // Constructor
    public Empleado(String nombre, String apellido, String id, double salarioBase) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.id = id;
        this.salarioBase = salarioBase;
    }

    //Metodos
    public double calcularSalario() {
        return salarioBase;
    }

    public void mostrarInformacion() {
        System.out.println("----- Empleado -----");
        System.out.println("Nombre: " + nombre + " " + apellido);
        System.out.println("ID: " + id);
        System.out.printf("Salario calculado: %.2f\n", calcularSalario());
    }

    // Getters y setters (encapsulamiento)
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public double getSalarioBase() { return salarioBase; }
    public void setSalarioBase(double salarioBase) { this.salarioBase = salarioBase; }
}
