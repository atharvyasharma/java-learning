class no_use {
    void m1(){
        System.out.println("no_use ka method");
    }
}
class Tell extends no_use{
        void m1(){
        //super.m1();
            System.out.println("Test ka method");
        }
    public static void main(String args[]){
      Tell obj= new Tell();
      obj.m1();
    }
}

