/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Controlador;

/**
 *
 * @author campo
 */
import java.util.ArrayList;
import Modelo.Estudiante;
import Vista.vista;
import java.util.Scanner;
public class ControladorPooClase03 {

    public static void main(String[] args) {

        ArrayList<Estudiante> estudiantes = new ArrayList<>();
        
        Scanner sc = new Scanner(System.in);
        vista vista = new vista();

        System.out.print("¿Cuantos estudiantes desea registrar? ");
        int n = sc.nextInt();

        
        for (int i = 0; i < n; i++) {

            System.out.println("\n--- Estudiante " + (i + 1) + " ---");

            int codigo = vista.pedirCodigo();
            String nombre = vista.pedirNombre();
            double notaDesarrollo = vista.pedirNota("Desarrollo");
            double notaMatematica = vista.pedirNota("Matemática");

            Estudiante estudiante = new Estudiante(codigo, nombre, notaDesarrollo, notaMatematica);

            estudiantes.add(estudiante);
            
            double definitiva = estudiante.calcularDefinitiva();
            String resultado = estudiante.obtenerResultado();

            vista.mostrarResultado(codigo, nombre, definitiva, resultado);
        }
        
        System.out.print("\nIngrese la nota limite (0.0 a 4.9):");
        double notaLimite = sc.nextDouble();
        
        System.out.println("n=== Estudiantes con definitiva mayor a  " + notaLimite + " ===");
        for (Estudiante e : estudiantes) {
            double definitiva = e.calcularDefinitiva();
            if (definitiva > notaLimite){
                System.out.println("Codigo: " + e.getCodigo());
                System.out.println("Nombre: " + e.getNombre());
                System.out.println("Definitiva: " + definitiva);
                System.out.println("------------------------");
            }
        }
        
        System.out.print("\nIngrese el incremento para la nota de Desarrollo (0.0 a 0.5):");
        double incremento = sc.nextDouble();
        
      for (Estudiante e : estudiantes){
          double nuevaNota = e.getNotaDesarrollo() + incremento;
          
          if (nuevaNota > 5.0){
              nuevaNota = 5.0;
          }
          e.setNotaDesarrollo(nuevaNota);
      }
      
      System.out.println("\n=== Notas de Desarrollo actualizadas ===");
      for (Estudiante e : estudiantes){
          System.out.println("Codigo: " + e.getCodigo() +
                  " Desarrollo: " + e.getNotaDesarrollo());
         
      }
    }
}

   