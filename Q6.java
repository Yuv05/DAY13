import java.util.*;

public class Q6{
    public static void main(String[] args) {
        Map<String,String> book = new HashMap<>();

        book.put("Anu","9876543210");
        book.put("Ravi","9876543211");

        System.out.println(book.get("Anu"));
    }
}