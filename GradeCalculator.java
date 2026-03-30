import java.util.ArrayList;

public class GradeCalculator {

    public static Double calculateAverage(ArrayList<Double> grades) {
        double sum = 0;
        for (Double grade :grades) {
            sum += grade; 
        }
        return (Double) sum / grades.size();
    }

    public static void main(String[] args) {
        ArrayList<Double> grades = new ArrayList<>();
        grades.add(85.0);
        grades.add(90.0);
        grades.add(78.0);
        grades.add(92.0);
        grades.add(88.0);

        double average = calculateAverage(grades);

        System.out.println("La nota final es: " + average +"\n" +grades );
        System.out.println("Te quiero, mi amor ");
    }
}