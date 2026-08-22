
import java.util.Scanner;
public class Sample
{
    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println(" Enter a number");
        int n = sc.nextInt();
        int i;
        for(i = 2; i<n; i++)
        {
            if(n % i == 0)
            {
                System.out.println("The number is not prime");
                break;
            }
        }
        System.out.println("The number is prime");
    }
}