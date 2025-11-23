/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package actividad.pkg4;

/**
 *
 * @author ricar
 */
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Actividad4 {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        ArbolBinario<Empleado> arbol = new ArbolBinario<>();

        System.out.println("==========================================");
        System.out.println(" SISTEMA DE EMPLEADOS - ARBOL BINARIO");
        System.out.println(" Alumno: Ricardo Sebastián Boone Delgado");
        System.out.println(" Matrícula: 03024612");
        System.out.println("==========================================\n");

        int opcion;

        do {
            System.out.println("\n========= MENÚ =========");
            System.out.println("1. Insertar empleado");
            System.out.println("2. Buscar empleado");
            System.out.println("3. Eliminar empleado");
            System.out.println("4. Mostrar recorrido INORDEN");
            System.out.println("5. Mostrar recorrido PREORDEN");
            System.out.println("6. Mostrar recorrido POSTORDEN");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero(br);

            switch (opcion) {
                case 1:
                    insertarEmpleado(br, arbol);
                    break;

                case 2:
                    buscarEmpleado(br, arbol);
                    break;

                case 3:
                    eliminarEmpleado(br, arbol);
                    break;

                case 4:
                    System.out.println("\n--- INORDEN ---");
                    arbol.inorden();
                    break;

                case 5:
                    System.out.println("\n--- PREORDEN ---");
                    arbol.preorden();
                    break;

                case 6:
                    System.out.println("\n--- POSTORDEN ---");
                    arbol.postorden();
                    break;

                case 0:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción inválida");
                    break;
            }

        } while (opcion != 0);
    }

    // =========================
    // MÉTODOS DE APOYO
    // =========================

    private static void insertarEmpleado(BufferedReader br, ArbolBinario<Empleado> arbol) throws IOException {
        System.out.print("Ingrese ID del empleado: ");
        int id = leerEntero(br);

        System.out.print("Ingrese nombre del empleado: ");
        String nombre = br.readLine();

        arbol.insertar(new Empleado(id, nombre));
        System.out.println("Empleado insertado exitosamente.");
    }

    private static void buscarEmpleado(BufferedReader br, ArbolBinario<Empleado> arbol) throws IOException {
        System.out.print("Ingrese ID del empleado a buscar: ");
        int id = leerEntero(br);

        boolean encontrado = arbol.buscar(new Empleado(id, ""));
        System.out.println(encontrado ? "Empleado encontrado." : "No se encontró el empleado.");
    }

    private static void eliminarEmpleado(BufferedReader br, ArbolBinario<Empleado> arbol) throws IOException {
        System.out.print("Ingrese ID del empleado a eliminar: ");
        int id = leerEntero(br);

        arbol.eliminar(new Empleado(id, ""));
        System.out.println("Empleado eliminado (si existía).");
    }

    // Método seguro para leer enteros sin Scanner
    private static int leerEntero(BufferedReader br) throws IOException {
        while (true) {
            try {
                return Integer.parseInt(br.readLine());
            } catch (NumberFormatException e) {
                System.out.print("Entrada inválida. Ingrese un número entero: ");
            }
        }
    }
}
