import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter salary: ");
        double a = sc.nextDouble();

        double b = a * 0.10;
        double c = a * 0.05;
        double d = a + b + c;

        System.out.println("Employee 1 Salary: " + d);

        System.out.print("Enter salary: ");
        double x = sc.nextDouble();

        double y = x * 0.10;
        double z = x * 0.05;
        double p = x + y + z;

        System.out.println("Employee 2 Salary: " + p);

        sc.close();
    }
}
