import java.util.Scanner;
public class star
{
    //star pattern
    public static void main(String  args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the value:");
        int val=sc.nextInt();
        for(int i=1;i<=val;i++)
        {
            for(int j=1;j<=i;j++)
            {
                System.out.print("*"+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}