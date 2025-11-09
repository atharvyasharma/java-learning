public class prime_optimised {
    public static void main(String args[]){

    int n=36;
    int c=2;

    if(n<=1){
        System.out.println("not prime nor composite");
        return;
    }
        while (c*c<=n){
        if( n%c==0){
        System.out.println("not prime");
        return;
        }
            c+=1;
    }
    System.out.println("prime");
    }
}

