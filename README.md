# Gestión de Empleados

Aplicación en **Java** para gestionar empleados aplicando principios de **POO**: herencia, encapsulamiento y polimorfismo. Incluye validación de datos ingresados por consola y salida formateada de información.

## Estructura del proyecto
- `Empleado.java` — Clase base con atributos privados, constructor, `calcularSalario()` y `mostrarInformacion()`.
- `EmpleadoTiempoCompleto.java` — Subclase: salario = salarioBase + 10% bono.
- `EmpleadoPorHoras.java` — Subclase: salario = horasTrabajadas × pagoPorHora.
- `Main.java` — Clase principal que solicita datos al usuario, valida entradas y muestra la información de los empleados.

## Funcionamiento del programa

* Instancia un empleado de tiempo completo con datos predeterminados.
* Solicita nombre, apellido y horas trabajadas para un empleado por horas.
* Valida que nombre y apellido no queden vacíos y que las horas sean positivas; si la entrada es inválida, vuelve a pedirla.
* Calcula los salarios según cada tipo de empleado usando calcularSalario() y muestra toda la información mediante mostrarInformacion() (polimorfismo).

## Diseño técnico
**Herencia:** Empleado es clase base; EmpleadoTiempoCompleto y EmpleadoPorHoras la extienden.
**Encapsulamiento:** atributos private con getters/setters.
**Polimorfismo:** lista de tipo Empleado para procesar diferentes tipos de empleados.


**Autor**

Alisson Viteri
