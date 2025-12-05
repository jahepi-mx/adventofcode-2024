package adventofcode2024;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Day10 {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub
        ArrayList<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("input/day10/input.txt"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }
        reader.close();
        Day10 day = new Day10();
        long start = System.currentTimeMillis();
        System.out.println("Part 1: " + day.run(list, true));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
        start = System.currentTimeMillis();
        System.out.println("Part 2: " + day.run(list, false));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
    }
    
    int[][] dirs = new int[][] {{1,0}, {0,1}, {-1,0}, {0,-1}};
    int width, height;
    private int run(ArrayList<String> list, boolean partA) {
        int res = 0;
        width = list.get(0).length();
        height = list.size();
        for (int a = 0; a < height * width; a++) {
            char ch = list.get(a / width).charAt(a % width);
            if (ch == '0') {
                res += find(a, new int[height * width], list, partA);
            }
        }
        return res;
    }
    
    private int find(int pos, int[] visited, ArrayList<String> list, boolean partA) {
        int numA = list.get(pos / width).charAt(pos % width) - '0';
        if (numA == 9) {
            return 1;
        }
        int res = 0;
        for (int[] dir : dirs) {
            int nx = pos % width + dir[0];
            int ny = pos / width + dir[1];
            if (nx >= 0 && nx < width && ny >= 0 && ny < height) {
                int numB = list.get(ny).charAt(nx) - '0';
                if (numB - numA == 1 && visited[ny * width + nx] == 0) {
                    visited[ny * width + nx] = 1;
                    res += find(ny * width + nx, visited, list, partA);
                    if (!partA) {
                        visited[ny * width + nx] = 0;
                    }
                }
            }
        }
        return res;
    }
}
