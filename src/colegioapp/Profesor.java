/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package colegioapp;
/**
 *
 * @author juanj
 */
public class Profesor extends Persona {
    private String cedula;
    private String area;
    private double salarioHora;
    private int horasDictadas;

    public Profesor(String nombre, String direccion, String telefono, String fechaNacimiento,
                    String cedula, String area, double salarioHora, int horasDictadas) {
        super(nombre, direccion, telefono, fechaNacimiento);
        this.cedula = cedula;
        this.area = area;
        this.salarioHora = salarioHora;
        this.horasDictadas = horasDictadas;
    }

    public double calcularSalario() {
        return calcularSalario(0);
    }

    public double calcularSalario(int horasExtras) {
        double pagoBase = salarioHora * (horasDictadas + horasExtras);
        return pagoBase + (pagoBase * 0.20);
    }

    @Override
    public void imprimirDatos() {
        super.imprimirDatos();
        System.out.println("Cedula: " + cedula);
        System.out.println("Area: " + area);
        System.out.println("Horas Dictadas: " + horasDictadas);
        System.out.println("Salario mensual:$" + calcularSalario());
        System.out.println("Prestaciones sociales (17%): " + calcularSalario() * 0.17);
    }

    public double getSalarioConPrestaciones() {
        return calcularSalario() * 1.17;
    }
}

