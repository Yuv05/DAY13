import java.util.*;

public class Q5 {
    public static void main(String[] args) {
        Map<Integer,String> emp = new HashMap<>();

        emp.put(1,"Arun");
        emp.put(2,"Bala");
        emp.put(2,"Kumar");
        emp.remove(1);

        System.out.println(emp);
    }
}