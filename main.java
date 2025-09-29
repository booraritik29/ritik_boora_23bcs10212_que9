import java.util.Scanner;

class UniversityEnrollment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Course ID (5 digits): ");
            int courseId = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Number of Credits: ");
            int credits = Integer.parseInt(sc.nextLine());

            if (age < 17 || age > 30) {
                throw new IllegalArgumentException("Invalid age. Must be between 17 and 30.");
            }

            if (courseId < 10000 || courseId > 99999) {
                throw new IllegalArgumentException("Invalid Course ID. Must be a 5-digit number.");
            }

            if (credits < 1 || credits > 30) {
                throw new IllegalArgumentException("Invalid number of credits. Must be between 1 and 30.");
            }
            System.out.println("\nEnrollment Successful!");
            System.out.println("Student Name: " + name);
            System.out.println("Age: " + age);
            System.out.println("Course ID: " + courseId);
            System.out.println("Credits: " + credits);

        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter numeric values for age, course ID, and credits.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } finally {
            sc.close();
        }
    }
}
