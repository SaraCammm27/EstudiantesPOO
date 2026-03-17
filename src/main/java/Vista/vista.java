/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

/**
 *
 * @author campo
 */
import java.util.Scanner;

public class vista {

    private Scanner scanner;

    public vista() {
        scanner = new Scanner(System.in);
    }

    public int pedirCodigo() {

    int codigo;

    do {
        System.out.print("Ingrese el código del estudiante (mayor a 21000): ");
        codigo = scanner.nextInt();

        if (codigo <= 21000) {
            System.out.println("Error: El código debe ser mayor a 21000.");
        }

    } while (codigo <= 21000);

    return codigo;
}

    public String pedirNombre() {
        scanner.nextLine();
        System.out.print("Ingrese el nombre del estudiante: ");
        return scanner.nextLine();
    }

    public double pedirNota(String asignatura) {
        System.out.print("Ingrese la nota de " + asignatura + ": ");
        return scanner.nextDouble();
    }

    public void mostrarResultado(int codigo, String nombre, double definitiva, String resultado) {

        System.out.println("\n===== RESULTADO =====");
        System.out.println("Código: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Definitiva: " + definitiva);
        System.out.println("Resultado: " + resultado);
    }

}
