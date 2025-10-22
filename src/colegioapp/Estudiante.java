/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package colegioapp;
/**
 *
 * @author juanj
 */
public class Estudiante extends Persona {
    private String codigoEstudiante;
    private String grado;

    public Estudiante(String nombre, String direccion, String telefono, String fechaNacimiento,
                      String codigoEstudiante, String grado) {
        super(nombre, direccion, telefono, fechaNacimiento);
        this.codigoEstudiante = codigoEstudiante;
        this.grado = grado;
    }

    @Override
    public void imprimirDatos() {
        super.imprimirDatos();
        System.out.println("Codigo Estudiante: " + codigoEstudiante);
        System.out.println("Grado: " + grado);
    }
}

