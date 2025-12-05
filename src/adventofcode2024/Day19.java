package adventofcode2024;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class Day19 {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub
        ArrayList<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("input/day19/input.txt"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }
        reader.close();
        Day19 day = new Day19();
        long start = System.currentTimeMillis();
        System.out.println("Part 1: " + day.run(list, true));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
        start = System.currentTimeMillis();
        System.out.println("Part 2: " + day.run(list, false));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
    }
    HashSet<String> set = new HashSet<>();
    private long run(ArrayList<String> list, boolean part1) {
        long res = 0;
        String[] patterns = list.get(0).split(",");
        for (String str : patterns) {
            set.add(str.trim());
        }
        for (int a = 2; a < list.size(); a++) {
            String str = list.get(a);
            if (part1) {
                res += isPossible(str) ? 1 : 0;
            } else {
                res += isPossibleCount(str);  
            }
        }
        return res;
    }
    
    boolean isPossible(String str) {
        if (str.length() == 0) {
            return true;
        }
        boolean good = false;
        for (int i = 1; i <= str.length(); i++) {
            String a = str.substring(0, i);
            String b = str.substring(i, str.length());
            if (set.contains(a)) {
                good = good || isPossible(b);
            }
        }
        return good;
    }
    
    HashMap<String, Long> mem = new HashMap<>();
    long isPossibleCount(String str) {
        if (str.length() == 0) {
            return 1;
        }
        if (mem.containsKey(str)) {
            return mem.get(str);
        }
        long count = 0;
        for (int i = 1; i <= str.length(); i++) {
            String a = str.substring(0, i);
            String b = str.substring(i, str.length());
            if (set.contains(a)) {
                count += isPossibleCount(b);
            }
        }
        mem.put(str, count);
        return count;
    }
}
