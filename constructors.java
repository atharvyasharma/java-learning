//Constructor Overloading
public class constructors{
    String name;
    int age;
        constructors(){
            name="unknown";
            age=0;
        }
        constructors(String n){
          name=n;
          age=0;
        }
        constructors(String n,int a){
            name=n;
            age=a;
          }
        void display(){
    System.out.println("Name:"+name +",Age:"+age);
    }
    public static void main(String[] args) {
        constructors c1 =new constructors();
        constructors c2 =new constructors("Radhe");
        constructors c3 =new constructors("Radhe",20);

        c1.display();
        c2.display();
        c3.display();

    }
}

