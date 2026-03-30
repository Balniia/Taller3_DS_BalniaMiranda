import java.util.ArrayList;
import java.util.Scanner;

public class TaskManager {
    static ArrayList<String> tasks = new ArrayList<>();
    // para guardar si la tarea está completada o no
    static ArrayList<Boolean> completed = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // Para agregar una tarea
    public static void addTask() {
        System.out.print("Escribe la nueva tarea: ");
        String task = sc.nextLine();
        tasks.add(task); // agrega la tarea a la lista
        completed.add(false); // marca la tarea como pendiente
        System.out.println("Tarea agregada correctamente.");
    }

    // para mostrar todas las tareas
    public static void showTasks() {
        if (tasks.isEmpty()) { 
            System.out.println("No hay tareas registradas.");
        } else {
            System.out.println("\nLista de tareas:");
            for (int i = 0; i < tasks.size(); i++) {

                String status = completed.get(i) ? "Completada" : "Pendiente";
                System.out.println((i + 1) + ". " + tasks.get(i) + " - " + status);
            }
        }
    }

    // para eliminar una tarea
    public static void deleteTask() {
        showTasks();
        System.out.print("Número de la tarea a eliminar: ");
        int num = sc.nextInt();
        sc.nextLine(); 
        if (num >= 1 && num <= tasks.size()) {
            tasks.remove(num - 1);       // para eliminar la tarea
            completed.remove(num - 1);   // para eliminar su estado
            System.out.println("Tarea eliminada.");
        } else {
            System.out.println("Número inválido.");
        }
    }

    // para marcar una tarea como completada
    public static void completeTask() {
        showTasks();
        System.out.print("Número de la tarea a marcar como completada: ");
        int num = sc.nextInt();
        sc.nextLine(); 
        if (num >= 1 && num <= tasks.size()) {
            completed.set(num - 1, true); // para cambiar el estado a completada
            System.out.println("Tarea marcada como completada.");
        } else {
            System.out.println("Número inválido.");
        }
    }

    // Menú principal
    public static void menu() {
        while (true) {
            System.out.println("***Gestor de Tareas***");
            System.out.println("1. Agregar tarea");
            System.out.println("2. Mostrar tareas");
            System.out.println("3. Eliminar tarea");
            System.out.println("4. Marcar tarea como completada");
            System.out.println("5. Salir");

            System.out.print("Elige una opción: ");
            String option = sc.nextLine();

            switch (option) {
                case "1":
                    addTask();
                    break;
                case "2":
                    showTasks();
                    break;
                case "3":
                    deleteTask();
                    break;
                case "4":
                    completeTask();
                    break;
                case "5":
                    System.out.println("Chaito");
                    return; // terminamos el programa
                default:
                    System.out.println("Opción inválida, intenta de nuevo.");
            }
        }
    }

    // Método principal
    public static void main(String[] args) {
        menu(); 
    }
}