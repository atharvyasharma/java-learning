import java.util.HashMap;

public class dspaper {
    public static void main(String[] args) {
        // Creating a HashMap
        HashMap<Integer, String> map = new HashMap<>();

        // Inserting key-value pairs
        map.put(1, "Apple");
        map.put(2, "Banana");
        map.put(3, "Cherry");
        map.put(2, "Blueberry"); // Overwrites Banana (same key)

        // Retrieving values
        System.out.println("Value for key 2: " + map.get(2)); // Blueberry

        // Handling collisions internally
        map.put(11, "Mango"); // Suppose hash(1) = hash(11) -> Collision handled

        // Printing all key-value pairs
        for (Integer key : map.keySet()) {
            System.out.println("Key: " + key + ", Value: " + map.get(key));
        }
    }
}
