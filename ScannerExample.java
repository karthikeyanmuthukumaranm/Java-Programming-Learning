import java.util.Scanner;

public class ScannerExample {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        System.out.print("Enter Height: ");
        double height = sc.nextDouble();

        System.out.print("Enter Weight: ");
        float weight = sc.nextFloat();

        System.out.print("Enter Mobile Number: ");
        long mobile = sc.nextLong();

        System.out.print("Enter Name: ");
        String name = sc.next();

        sc.nextLine();   // Clears the leftover newline

        System.out.print("Enter Address: ");
        String address = sc.nextLine();

        System.out.print("Are you a student (true/false): ");
        boolean student = sc.nextBoolean();

        System.out.println("\n----- Student Details -----");
        System.out.println("Age: " + age);
        System.out.println("Height: " + height);
        System.out.println("Weight: " + weight);
        System.out.println("Mobile: " + mobile);
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Student: " + student);

        sc.close();
    }
}