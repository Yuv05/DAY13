import java.util.*;

public class Q3 {
    public static void main(String[] args) {
        Set<Integer> a = new HashSet<>(Arrays.asList(1,2,3));
        Set<Integer> b = new HashSet<>(Arrays.asList(2,3,4));

        Set<Integer> union = new HashSet<>(a);
        union.addAll(b);

        Set<Integer> inter = new HashSet<>(a);
        inter.retainAll(b);

        Set<Integer> diff = new HashSet<>(a);
        diff.removeAll(b);

        System.out.println("Union: " + union);
        System.out.println("Intersection: " + inter);
        System.out.println("Difference: " + diff);
    }
}