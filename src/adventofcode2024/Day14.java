package adventofcode2024;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

public class Day14 {

    public static void main(String[] args) throws IOException, InterruptedException {
        // TODO Auto-generated method stub
        ArrayList<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("input/day14/input.txt"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }
        reader.close();
        Day14 day = new Day14();
        System.out.println("Part 1: " + day.part1(list));
        System.out.println("Part 2: " + day.part2(list));
    }
    
    int width = 101;
    int height = 103;
    int[][] vel, pos;
    
    private long part1(ArrayList<String> list) throws InterruptedException {
        vel = new int[list.size()][2];
        pos = new int[list.size()][2];
        for (int a = 0; a < list.size(); a++) {
            String[] parts = list.get(a).split(" ");
            String[] p = parts[0].split("=")[1].split(",");
            String[] v = parts[1].split("=")[1].split(",");
            pos[a][0] = Integer.parseInt(p[0]);
            pos[a][1] = Integer.parseInt(p[1]);
            vel[a][0] = Integer.parseInt(v[0]);
            vel[a][1] = Integer.parseInt(v[1]);
        }
        
        //6770
        // 7708
        for (int a = 0; a <= 10000; a++) {
            for (int b = 0; b < pos.length; b++) {
                pos[b][0] = ((pos[b][0] + vel[b][0]) % width + width) % width;
                pos[b][1] = ((pos[b][1] + vel[b][1]) % height + height) % height;
            }
            if (a >= 4999) {
                System.out.println("Day: " + a);
                print();
                System.out.println("");
                System.out.println("");
            }
        }
        return 0;
    }
    
    public int print() {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int[] p : pos) {
            int k = p[1] * width + p[0];
            map.put(k, map.containsKey(k) ? map.get(k) + 1 : 1);
        }
        
        int one = 0, two = 0, three = 0, four = 0;
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int k = y * width + x;
                if (map.containsKey(k)) {
                    int n = map.get(k);
                    System.out.print(n);
                    one += x >= 0 && x < width / 2 && y >= 0 && y < height / 2 ? n : 0;
                    two += x > width / 2 && x < width && y >= 0 && y < height / 2 ? n : 0;
                    three += x >= 0 && x < width / 2 && y > height / 2 && y < height ? n : 0;
                    four += x > width / 2 && x < width && y > height / 2 && y < height ? n : 0; 
                    
                    
                } else {
                    System.out.print(".");
                }
            }
            System.out.println("");
        }
        //System.out.println(str);
        //System.out.println(one + " " + two + " " + three + " " + four);
        return one * two * three * four;
    }
    
    private int part2(ArrayList<String> list) {
        int res = 0;
        
        return res;
    }
}
