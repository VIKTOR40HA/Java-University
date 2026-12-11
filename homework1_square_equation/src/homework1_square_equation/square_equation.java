package homework1_square_equation;

import java.util.Scanner;

public class square_equation {
	public static void main(String[] args) 
	{
        Scanner sc = new Scanner(System.in);

        System.out.print("Въведете a: ");
        double a = sc.nextDouble();
        System.out.print("Въведете b: ");
        double b = sc.nextDouble();
        System.out.print("Въведете c: ");
        double c = sc.nextDouble();

        if (a == 0) 
        {
            System.out.println("Уравнението не е квадратно.");
        } else {
            double d = b * b - 4 * a * c;

            if (d > 0) 
            {
                double x1 = (-b + Math.sqrt(d)) / (2 * a);
                double x2 = (-b - Math.sqrt(d)) / (2 * a);
                System.out.println("Две реални решения: x1 = " + x1 + ", x2 = " + x2);
            } else if (d == 0) 
            {
                double x = -b / (2 * a);
                System.out.println("Едно реално решение: x = " + x);
            } else 
            {
                System.out.println("Няма реални решения.");
            }
        }
    }
}
