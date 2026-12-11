package homework2_guess_the_number;

import java.util.Random;
import java.util.Scanner;
 	
public class guess_the_number 
{

	public static void main(String[] args) 
	{
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int secret = random.nextInt(100) + 1;
        int guess = 0;
        int attempts = 0;

        System.out.println("Намислих число от 1 до 100. Познайте го!");

        while (guess != secret) 
        {
            System.out.print("Въведете число: ");
            guess = sc.nextInt();
            attempts++;

            if (guess < secret) 
            {
                System.out.println("Търсеното число е по-голямо.");
            } else if (guess > secret) 
            {
                System.out.println("Търсеното число е по-малко.");
            }
        }

        System.out.println("Познахте числото " + secret + ".");
        System.out.println("Брой опити: " + attempts);
    }
}
