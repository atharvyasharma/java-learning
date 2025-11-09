class obj 
{
  void show(){
    System.out.println("Hey");
  }
}
class child extends obj{
    void show(){
       // super.show();
        System.out.println("bye");
    }
    public static void main(String[] args){
        child o= new child();
        o.show();
    }
}
