import java.util.ArrayList;

public class Main2 {
    public static void main(String[] args) {
        // 1. Create an ArrayList of Strings
        ArrayList<String> students = new ArrayList<>();

        // 2. Add 5 student names
        students.add("Alice");
        students.add("Bob");
        students.add("Charlie");
        students.add("Diana");
        students.add("Ethan");

        // 3. Display all names using a for-each loop
        System.out.println("Student Names:");
        for (String name : students) {
            System.out.println(name);
        }
    }
}
