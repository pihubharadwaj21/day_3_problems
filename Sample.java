
import java.util.Scanner;
public class Sample
{
    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println(" Enter first number");
        int n1 = sc.nextInt();
        System.out.println("Enter second number");
        int n2 = sc.nextInt();
        int rem = 0;
        while(n2 != 0)
        {
            rem = n1%n2;
            n1=n2;
            n2=rem;
        }
        System.out.println("The greatest coomon divisor is : "+ n1);
    }
}