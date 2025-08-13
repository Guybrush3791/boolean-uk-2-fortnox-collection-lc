package booleanuk;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>(3);

        list.add(10);
        list.add(13);
        list.add(-1);

        list.add(100);

        System.out.println(list);

        List<Integer> list2 = new ArrayList<>();
        list2.addAll(list);

//        list2.clear();
        boolean is13present = list2.contains(13); // true
        boolean is20present = list2.contains(20); // false

        System.out.println("13: " + is13present);
        System.out.println("20: " + is20present);

        list2.get(2); // arr[x];

        int ind13 = list2.indexOf(13);
        int ind20 = list2.indexOf(20);

        System.out.println("13 ind: " + ind13);
        System.out.println("20 ind: " + ind20);

        int delIndex = 1;
        Integer delValue = 100;

        list2.remove((Integer) 100);
        System.out.println(list2);

        list2.set(0, -10);
        System.out.println(list2);

        Collections.sort(list2);
        System.out.println(list2);

        int size2 = list2.size(); // arr.length
        System.out.println("Size: " + size2);

        Set<Integer> mySet = new HashSet<>();

        mySet.add(10);
        mySet.add(10);
        mySet.add(10);
        mySet.add(11);
        mySet.add(-1);

        System.out.println(mySet);

        Map<Character, Integer> charCounter = new HashMap<>();
        String myStr = "Hello, World!";
        System.out.println("my string: "+ myStr);

        for (int x=0;x<myStr.length();x++) {

            Character c = myStr.charAt(x);

            if (!charCounter.containsKey(c))
                charCounter.put(c, 1);
            else
                charCounter.put(c, charCounter.get(c) + 1);
        }

        System.out.println(charCounter);
    }
}
