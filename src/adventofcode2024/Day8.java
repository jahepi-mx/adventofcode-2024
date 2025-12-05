package adventofcode2024;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class Day8 {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub
        ArrayList<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("input/day8/input.txt"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }
        reader.close();
        Day8 day = new Day8();
        long start = System.currentTimeMillis();
        System.out.println("Part 1: " + day.part1(list));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
        start = System.currentTimeMillis();
        System.out.println("Part 2: " + day.part2(list));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
    }
    
    private int part1(ArrayList<String> list) {
        HashSet<Integer> set = new HashSet<>();
        int width = list.get(0).length();
        int height = list.size();
        HashMap<Character, ArrayList<Integer>> map = new HashMap<>();
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                char ch = list.get(y).charAt(x);
                if (ch != '.') {
                    if (!map.containsKey(ch)) {
                        map.put(ch, new ArrayList<>());
                    }
                    map.get(ch).add(y * width + x);
                }
            }
        }
        for (char ch : map.keySet()) {
            ArrayList<Integer> positions = map.get(ch);
            for (int a = 0; a < positions.size(); a++) {
                for (int b = a + 1; b < positions.size(); b++) {
                    int posA = positions.get(a);
                    int posB = positions.get(b);
                    int xA = posA % width;
                    int yA = posA / width;
                    int xB = posB % width;
                    int yB = posB / width;
                    int diffX = xB - xA;
                    int diffY = yB - yA;
                    int destaX = xB + diffX;
                    int destaY = yB + diffY;
                    int destbX = xA - diffX;
                    int destbY = yA - diffY;
                    if (destaX >= 0 && destaX < width && destaY >= 0 && destaY < height) {
                        set.add(destaY * width + destaX);
                    }
                    if (destbX >= 0 && destbX < width && destbY >= 0 && destbY < height) {
                        set.add(destbY * width + destbX);
                    }
                }
            }
            
        }
        return set.size();
    }
    
    private int part2(ArrayList<String> list) {
        HashSet<Integer> set = new HashSet<>();
        int width = list.get(0).length();
        int height = list.size();
        HashMap<Character, ArrayList<Integer>> map = new HashMap<>();
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                char ch = list.get(y).charAt(x);
                if (ch != '.') {
                    if (!map.containsKey(ch)) {
                        map.put(ch, new ArrayList<>());
                    }
                    map.get(ch).add(y * width + x);
                }
            }
        }
        for (char ch : map.keySet()) {
            ArrayList<Integer> positions = map.get(ch);
            for (int a = 0; a < positions.size(); a++) {
                for (int b = a + 1; b < positions.size(); b++) {
                    int posA = positions.get(a);
                    int posB = positions.get(b);
                    int xA = posA % width;
                    int yA = posA / width;
                    int xB = posB % width;
                    int yB = posB / width;
                    int diffX = xB - xA;
                    int diffY = yB - yA;
                    int destaX = xB;
                    int destaY = yB;
                    int destbX = xA;
                    int destbY = yA;
                    
                    while (destaX >= 0 && destaX < width && destaY >= 0 && destaY < height) {
                        set.add(destaY * width + destaX);
                        destaX += diffX;
                        destaY += diffY;
                    }
                    
                    while (destbX >= 0 && destbX < width && destbY >= 0 && destbY < height) {
                        set.add(destbY * width + destbX);
                        destbX -= diffX;
                        destbY -= diffY;
                    }
                }
            }
            
        }
        return set.size();
    }
}
