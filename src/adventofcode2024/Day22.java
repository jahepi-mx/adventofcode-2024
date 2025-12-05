package adventofcode2024;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

public class Day22 {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub
        ArrayList<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("input/day22/input.txt"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }
        reader.close();
        Day22 day = new Day22();
        System.out.println("Part 1: " + day.part1(list));
        System.out.println("Part 2: " + day.part2(list));
    }
    
    HashMap<Integer, HashMap<Integer, Integer>> map = new HashMap<>();
    
    private long part1(ArrayList<String> list) {
        long res = 0;
        long mod = 16777216;
        for (String str : list ) {
            long prev = 0, curr = 0;
            long a = 0, b = 0, c = 0, d = 0;
            long n = Long.valueOf(str);
            int copy = (int) n;
            for (int i = 0; i < 2000; i++) {
                curr = n % 10;
                long s1 = (n * 64 ^ n) % mod;
                long s2 = (s1 / 32 ^ s1) % mod;
                n = (s2 * 2048 ^ s2) % mod;
                
                a = b;
                b = c;
                c = d;
                d = curr - prev + 9; 
                if (i >= 4) {
                    //System.out.println(a + " " + b + " " + c + " " + d + "    " + curr);
                    int key = (int) (a * 1000000 + b * 10000 + c * 100 + d);
                    if (!map.containsKey(copy)) {
                        map.put(copy, new HashMap<>());
                    }
                    
                    if (!map.get(copy).containsKey(key)) {
                        map.get(copy).put(key, (int) curr);
                    }
                    
                }
                prev = curr;
            }
            res += n;
        }
        
        return res;
    }
    
    private int part2(ArrayList<String> list) {
        int res = 0;
        for (int a = 0; a < 19; a++) {
            for (int b = 0; b < 19; b++) {
                for (int c = 0; c < 19; c++) {
                    for (int d = 0; d < 19; d++) {
                        int max = 0;
                        int key = a * 1000000 + b * 10000 + c * 100 + d;
                        for (String str : list ) {
                            int n = Integer.valueOf(str);
                            if (map.get(n).containsKey(key)) {
                                max += map.get(n).get(key);
                            }
                        }
                        
                        res = Math.max(max, res);
                    }
                }
            }
        }
        
        
        return res;
    }
}
