
package setdemo;

import java.util.HashSet;
import java.util.Set;

public class SetDemo {
    public static void main(String[] args) {
        Set<Integer> set = new HashSet<>();
        set.add(10);
        set.add(20);
        set.add(30);
        set.add(20); 
        set.add(40);
        set.add(10);
        System.out.println("Set elements: " + set);
        if (set.contains(20)) {
            System.out.println("20 exists in the set");
        } else {
            System.out.println("20 does not exist");
        }

        set.remove(30);
        System.out.println("After removing 30: " + set);
        System.out.println("Iterating elements:");
        for (int num : set) {
            System.out.println(num);
        }
    }
    
}
