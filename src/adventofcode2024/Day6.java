package adventofcode2024;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;

public class Day6 {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub
        ArrayList<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("input/day6/input.txt"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }
        reader.close();
        Day6 day = new Day6();
        long start = System.currentTimeMillis();
        System.out.println("Part 1: " + day.part1(list));
        System.out.println((System.currentTimeMillis() - start) / 1000d);
        start = System.currentTimeMillis();
        System.out.println("Part 2: " + day.part2(list));
        System.out.println((System.currentTimeMillis() - start) / 1000d);
    }
    
    private int part1(ArrayList<String> list) {
        int[][] dirs = new int[][] {{0,-1},{1,0},{0,1},{-1,0}};
        int width = list.get(0).length();
        int height = list.size();
        int pos = 0;
        here: for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                char ch = list.get(y).charAt(x);
                if (ch == '^') {
                    pos = y * width + x;
                    break here;
                }
            }
        }
        HashSet<Integer> set = new HashSet<>();
        set.add(pos);
        int index = 0;
        while (true) {
            int nx = pos % width + dirs[index % dirs.length][0];
            int ny = pos / width + dirs[index % dirs.length][1];
            if (nx >= width || nx < 0 || ny >= height || ny < 0) {
                break;
            }
            char ch = list.get(ny).charAt(nx);
            if (ch == '#') {
                index++;
                continue;
            }
            pos = ny * width + nx;
            set.add(pos);   
        }
        return set.size();
    }
    
    private int part2(ArrayList<String> list) {
        int[][] dirs = new int[][] {{0,-1},{1,0},{0,1},{-1,0}};
        int width = list.get(0).length();
        int height = list.size();
        int pos = 0;
        int[] map = new int[width * height];
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                char ch = list.get(y).charAt(x);
                if (ch == '^') {
                    pos = y * width + x;
                }
                if (ch == '#') {
                    map[y * width + x] = 1;
                }
            }
        }
        int res = 0;
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int tmpPos = pos;
                if (map[y * width + x] == 0 && pos != y * width + x) {
                    map[y * width + x] = 1;
                    int index = 0;
                    HashSet<Integer> set = new HashSet<>();
                    set.add(tmpPos * 100000 + index);
                    while (true) {
                        int nx = tmpPos % width + dirs[index][0];
                        int ny = tmpPos / width + dirs[index][1];
                        if (nx >= width || nx < 0 || ny >= height || ny < 0) {
                            break;
                        }
                        if (map[ny * width + nx] == 1) {
                            index = ++index % dirs.length;
                            continue;
                        }
                        int key = (ny * width + nx) * 100000 + index;
                        if (set.contains(key)) {
                            res++;
                            break;
                        }
                        tmpPos = ny * width + nx;
                        set.add(key);
                    }
                    map[y * width + x] = 0;
                }
            }
        }
        return res;
    }
}
