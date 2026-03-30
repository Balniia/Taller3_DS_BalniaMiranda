import java.util.Scanner;
import java.util.ArrayList;

public class GameInventory {
    static ArrayList<String> inventory = new ArrayList<>();

    public static void showInventory () {
        System.out.println("Inventario");
        if (inventory.isEmpty()) {
            System.out.println("El inventario está vacío");
        } else {
            for (String item : inventory) {
                System.out.println("- " + item);
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 5) {
           System.out.println("***Menú del Inventario***");
           System.out.println("1. Agregar objeto");
           System.out.println("2. Mostrar inventario");
           System.out.println("3. Eliminar objeto");
           System.out.println("4. Buscar objeto");
           System.out.println("5. Salir");
           System.out.print("Elige una opción: ");
           opcion = sc.nextInt();
           sc.nextLine();

           switch (opcion) {
            case 1:
                    System.out.print("Ingresa el nombre del objeto: ");
                    String objeto = sc.nextLine();
                    inventory.add(objeto);
                    System.out.println(objeto + " agregado al inventario.");
                    break;
                case 2:
                    showInventory();
                    break;
                case 3:
                    System.out.print("Ingresa el objeto a eliminar: ");
                    String eliminar = sc.nextLine();
                    if (inventory.remove(eliminar)) {
                        System.out.println(eliminar + " eliminado.");
                    } else {
                        System.out.println("Ese objeto no está en el inventario.");
                    }
                    break;
                case 4:
                    System.out.print("Ingresa el objeto a buscar: ");
                    String buscar = sc.nextLine();
                    if (inventory.contains(buscar)) {
                        System.out.println("Sí, el jugador tiene " + buscar + ".");
                    } else {
                        System.out.println("No, el jugador no tiene " + buscar + ".");
                    }
                    break;
                case 5:
                    System.out.println("Has salido del inventario");
                    break;
                default:
                    System.out.println("Opción inválida.");

           }
        }
        sc.close();
    }
}