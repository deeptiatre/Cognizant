import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Ques27 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("Mango");
        list.add("Apple");
        list.add("Pineapple");
        list.add("Banana");
        
        System.out.println("Original List: " + list);
        
        Collections.sort(list, (s1, s2) -> s1.compareTo(s2));
        
        System.out.println("Sorted List: " + list);
    }
}
