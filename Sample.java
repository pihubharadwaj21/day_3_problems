
import java.util.Scanner;
public class Sample
{
    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println(" Enter a number");
        int n = sc.nextInt();
        int d;
        int rev = 0;
        int check = n;
        while(n>0)
        {
            d = n%10;
            rev = rev*10+d;
            n=n/10;
        }
        if(rev == check)
        {
            System.out.println("The number is palimdrome");
        }
        else
        {
            System.out.println("The number is not palindrome");
        }
    }
}