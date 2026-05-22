import java.util.Scanner;

public class StudentArray {
    public static void main(String[] args) {
        String[] students = {"Christian", "Michael", "Camila", "Sienna", "Tanya", "Connor", "Zachariah", "Mallory", "Zoe", "Emily"};

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a student's name: ");
        String input_name = scanner.nextLine();

        boolean isExist = false;

        for (int i = 0; i < students.length; i++) {
            if (students[i].equals(input_name)) {
                System.out.println("Position of \"" + input_name + "\" is: " + i);
                isExist = true;
                break;
            }
        }
        if (!isExist) {
            System.out.println("There's no \"" + input_name + "\" on the list!");
        }

    }
}
