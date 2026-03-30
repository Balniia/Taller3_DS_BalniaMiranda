import java.util.ArrayList;
import java.util.Scanner;

public class StudentSearch {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> students = new ArrayList<>();
        students.add("Jeily");
        students.add("Maria");
        students.add("Anny");
        students.add("Yanneth");
        students.add("Anibal");
        students.add("Jonathan");

        System.out.print("Escribe el nombre del estudiante: ");
        String nameToSearch = sc.nextLine();

        if (students.contains(nameToSearch)) {
            System.out.println("Estudiante encontrado");
        } else {
            System.out.println("Student no encontrado");
        }

        sc.close();
    }
}
