
import java.util.Scanner;
public class Sample
{
    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println(" Enter the number");
        int n1 = sc.nextInt();
        int temp;
        int d;
        int sum = 0;
        temp = n1;
        while(n1 != 0)
        {
            d = n1%10;
            sum += d*d*d;
            n1 = n1/10;
        }
        if(sum == temp)
        {
            System.out.println("The number armstrong number");
        }
        else
        {
            System.out.println("The number is not armstrong number");
        }
    }
}