import java.util.*;
public class Volume {
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter radius: ");
        double radius=sc.nextDouble();

        System.out.print("Enter height: ");
        double height=sc.nextDouble();

        double Volume=Math.PI*radius*radius*height;

        System.out.println("Volume of cylinder= "+Volume);
sc.close();
    }
}
