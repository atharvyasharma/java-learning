import java.util.*;
public class count_digs 
{
    public static int Countdigs(int n)
    {
        int count=0;
        while(n>0)
        {
            count++;
           n= n/10;
         }  return count;
        
    }
    public static void main(String args[])
    {
        Scanner sc =new Scanner(System.in);
    
        System.out.println("enter no.:");
        int n=sc.nextInt();
      System.out.println("the no. of digs are:"+ Countdigs(n));
      sc.close();
    }
}
