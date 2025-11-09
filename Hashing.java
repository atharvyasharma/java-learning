import java.util.*;
public class Hashing {
public static void main(String[]args)
  {
    //country(key),population(value)
    HashMap<String,Integer>map=new HashMap<>();
//Insertion
    map.put("India",120);
    map.put("China",100);
    map.put("US",150);

    System.out.println(map);
  
  map.put("India",140);
  System.out.println(map);

  if(map.containsKey("China"))
  {
    System.out.println("Key is present");
  }
  else{
    System.out.println("key is not present");
  }
int kl=map.get("China");
  System.out.println(kl);

  System.out.println(map.get("indonesia"));
}
}
