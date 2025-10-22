/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package colegioapp;
/**
 *
 * @author juanj
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class ColegioApp {
    public static void main(String[] args) {
        ArrayList<Profesor> profesores = new ArrayList<>();
        ArrayList<Estudiante> estudiantes = new ArrayList<>();

        profesores.add(new Profesor("Melanie Perez", "Ciudad Jardin", "310-123-42345", "1998-05-07",
                "448-526-751", "Fisica II", 15.0, 160));
        profesores.add(new Profesor("Juan David", "Capri", "315-567-8323", "1985-08-15",
                "985-324-160", "Calculo II", 18.0, 140));

        estudiantes.add(new Estudiante("Carlos Gomez", "Palmira", "322-111-5451", "2006-03-10",
                "562-845", "10"));
        estudiantes.add(new Estudiante("Hellen Lopez", "Melendez", "312-252-2542", "2005-12-01",
                "526-302", "11"));

        System.out.println("Reporte de estudiantes:");
        for (Estudiante e : estudiantes) {
            e.imprimirDatos();
            System.out.println();
        }

        Collections.sort(profesores, Comparator.comparingDouble(Profesor::getSalarioConPrestaciones));

        System.out.println("Reporte de profesores ordenados por salario total de menor a mayor:");
        for (Profesor p : profesores) {
            p.imprimirDatos();
            System.out.println();
        }
    }
}

