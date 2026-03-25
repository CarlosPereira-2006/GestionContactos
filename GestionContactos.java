import java.util.HashMap;
import java.util.Scanner;

public class GestionContactos {

    public static void main(String[] args) {
        
        // Diccionario que relaciona NOMBRE → TELEFONO
        HashMap<String, String> contactos = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        
        int opcion;

        do {
            System.out.println("\n=== MENÚ DE CONTACTOS ===");
            System.out.println("1. Agregar contacto");
            System.out.println("2. Mostrar contactos");
            System.out.println("3. Buscar contacto");
            System.out.println("4. Eliminar contacto");
            System.out.println("5. Salir");
            System.out.print("Elija una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch(opcion) {

                case 1:
                    System.out.print("Ingrese el nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Ingrese el número: ");
                    String numero = sc.nextLine();
                    contactos.put(nombre, numero);
                    System.out.println("Contacto agregado exitosamente.");
                    break;

                case 2:
                    System.out.println("\n--- LISTA DE CONTACTOS ---");
                    if(contactos.isEmpty()) {
                        System.out.println("No hay contactos registrados.");
                    } else {
                        for(String key : contactos.keySet()) {
                            System.out.println("Nombre: " + key + " | Teléfono: " + contactos.get(key));
                        }
                    }
                    break;

                case 3:
                    System.out.print("Ingrese el nombre a buscar: ");
                    String buscar = sc.nextLine();
                    if(contactos.containsKey(buscar)) {
                        System.out.println("Teléfono de " + buscar + ": " + contactos.get(buscar));
                    } else {
                        System.out.println("El contacto no existe.");
                    }
                    break;

                case 4:
                    System.out.print("Ingrese el nombre a eliminar: ");
                    String eliminar = sc.nextLine();
                    if(contactos.remove(eliminar) != null) {
                        System.out.println("Contacto eliminado.");
                    } else {
                        System.out.println("El contacto no existe.");
                    }
                    break;

                case 5:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción inválida, intente nuevamente.");
            }

        } while(opcion != 5);

        sc.close();
    }
}