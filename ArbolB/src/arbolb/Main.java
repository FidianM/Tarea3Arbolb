package arbolb;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el grado minimo del Arbol B debe ser de (t ≥ 2): ");
        int t = sc.nextInt();

        if (t < 2) {
            System.out.println("El grado minimo debe ser ≥ 2.");
            return;
        }

        ArbolB arbol = new ArbolB(t);
        int opcion;

        do {
            System.out.println("\n--- MENU ARBOL B ---");
            System.out.println("1. Insertar clave");
            System.out.println("2. Buscar clave");
            System.out.println("3. Eliminar clave");
            System.out.println("4. Mostrar arbol");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese la clave a insertar: ");
                    int insertar = sc.nextInt();
                    arbol.insertar(insertar);
                    System.out.println("Clave insertada.");
                    break;

                case 2:
                    System.out.print("Ingrese la clave a buscar: ");
                    int buscar = sc.nextInt();
                    System.out.println(
                        arbol.buscar(buscar)
                        ? "Clave encontrada."
                        : "Clave NO encontrada."
                    );
                    break;

                case 3:
                    System.out.print("Ingrese la clave a eliminar: ");
                    int eliminar = sc.nextInt();
                    System.out.println(
                        arbol.eliminar(eliminar)
                        ? "Clave eliminada."
                        : "La clave no existe."
                    );
                    break;

                case 4:
                    System.out.println("\nARBOL B:");
                    System.out.println(arbol.recorrer());
                    break;

                case 5:
                    System.out.println("Saliendo del programa GRACIAS...");
                    break;

                default:
                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 5);

        sc.close();
    }
}