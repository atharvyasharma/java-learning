public class sum_of_cube222 
{
    static int printt(int n){
        return n;
        }
    public static void main(String[]args)
     {
        int n=3;
        int sum=0;
          
            for(int i = 1; i <= n; i++)
            {
                sum=sum+(i*i*i);
               int sumcube=printt(sum);
    
                System.out.println("sum:"+sumcube);
            }
    }
}
