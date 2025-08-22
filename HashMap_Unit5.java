import java.util.HashMap;

class Solution {
    public static void main(String[] args) {
        // TODO: Create a HashMap with String as the key type and String as the value type
        HashMap<String,String> Bookstore = new HashMap<String, String>();
        // TODO: Add at least three books to the inventory with their ISBN and name
        Bookstore.put("9788477690320" ,"Como la nieve blanca");
        Bookstore.put("9798287389444","Las cajas magicas");
        Bookstore.put("9788494744631","Blanc com le neyu");
        // TODO: Display the entire bookstore inventory
        for (HashMap.Entry<String, String> entry : Bookstore.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            System.out.println("The book " + " " + key + " and quantity: " + value);
            
        }
        // TODO: Remove any book from the inventory
        Bookstore.remove("9788494744631");
        // TODO: Display the entire bookstore inventory
        for (HashMap.Entry<String, String> entry : Bookstore.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            System.out.println("ISBNS" + " " + key + " and Book name: " + value);
            
        }
    }
}
