import java.util.*;

public class Q2 {
    public static void main(String[] args) {
        Set<String> h = new HashSet<>();
        Set<String> l = new LinkedHashSet<>();
        Set<String> t = new TreeSet<>();

        h.add("C"); h.add("A"); h.add("B");
        l.add("C"); l.add("A"); l.add("B");
        t.add("C"); t.add("A"); t.add("B");

        System.out.println(h);
        System.out.println(l);
        System.out.println(t);
    }
}