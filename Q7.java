import java.util.*;

public class Q7 {
    public static void main(String[] args) {
        String str = "java java python";

        Map<String,Integer> map = new HashMap<>();

        for(String s : str.split(" "))
            map.put(s, map.getOrDefault(s,0)+1);

        System.out.println(map);
    }
}