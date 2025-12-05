package adventofcode2024;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public class Day1 {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub
        ArrayList<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("input/day1/input.txt"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }
        reader.close();
        Day1 day = new Day1();
        System.out.println("Part 1: " + day.part1(list));
        System.out.println("Part 2: " + day.part2(list));
    }
    
    private int part1(ArrayList<String> list) {
        int sum = 0;
        int[] colA = new int[list.size()];
        int[] colB = new int[list.size()];
        for (int a = 0; a < list.size(); a++) {
            String[] parts = list.get(a).split("   ");
            colA[a] = Integer.parseInt(parts[0]);
            colB[a] = Integer.parseInt(parts[1]);
        }
        Arrays.sort(colA);
        Arrays.sort(colB);
        for (int a = 0; a < colA.length; a++) {
            sum += Math.abs(colA[a] - colB[a]);
        }
        return sum;
    }
    
    private int part2(ArrayList<String> list) {
        int sum = 0;
        int[] colA = new int[list.size()];
        int[] hash = new int[99999];
        for (int a = 0; a < list.size(); a++) {
            String[] parts = list.get(a).split("   ");
            colA[a] = Integer.parseInt(parts[0]);
            hash[ Integer.parseInt(parts[1])]++;
        }
        for (int a = 0; a < colA.length; a++) {
            sum += colA[a] * hash[colA[a]];
        }
        return sum;
    }

}
