package adventofcode2024;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

public class Day11 {

    public static void main(String[] args) throws IOException {
        ArrayList<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("input/day11/input.txt"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }
        reader.close();
        Day11 day = new Day11();
        long start = System.currentTimeMillis();
        System.out.println("Part 1: " + day.run(list, 25));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
        start = System.currentTimeMillis();
        System.out.println("Part 2: " + day.run(list, 75));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
    }
    
    private long run(ArrayList<String> list, int iterations) {
        long res = 0;
        mem = new HashMap<>();
        String[] parts = list.get(0).split(" ");
        for (String part : parts) {
            res += count(Long.valueOf(part), 0, iterations);
        }
        return res;
    }
    
    HashMap<Long, Long> mem = new HashMap<>();
    
    private long count(long num, int step, int target) {
        if (step == target) {
            return 1;
        }
        
        long key = num * 100 + step;
        if (mem.containsKey(key)) {
            return mem.get(key);
        }
        
        long res = 0;
        int len = (int) (Math.floor(Math.log10(num)) + 1);
        if (num == 0) {
            res += count(1, step + 1, target);
        } else if (len % 2 == 0) {
            long right = 0;
            for (int i = 0, pow = 1; i < len / 2; i++, pow *= 10, num /= 10) {
                right += num % 10 * pow;
            }
            res += count(num, step + 1, target) + count(right, step + 1, target);
        } else {
            res += count(num * 2024, step + 1, target);
        }
        
        mem.put(key, res);
        return res;
    }
}
