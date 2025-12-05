package adventofcode2024;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;

public class Day12 {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub
        ArrayList<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("input/day12/input.txt"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }
        reader.close();
        Day12 day = new Day12();
        long start = System.currentTimeMillis();
        System.out.println("Part 1: " + day.run(list, true));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
        start = System.currentTimeMillis();
        System.out.println("Part 2: " + day.run(list, false));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
    }
    
    int[][] dirs = new int[][] {{1,0}, {0,1}, {-1,0}, {0,-1}};
    HashSet<Integer> visited = new HashSet<>();
    int width, height;
    
    private int run(ArrayList<String> list, boolean partA) {
        int res = 0;
        width = list.get(0).length();
        height = list.size();
        visited = new HashSet<>();
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (!visited.contains(y * width + x)) {
                    res += partA ? find(y * width + x, list) : find2(y * width + x, list);
                }
            }
        }
        return res;
    }
    
    private int find(int pos, ArrayList<String> list) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(pos);
        visited.add(pos);
        char type = list.get(pos / width).charAt(pos % width);
        int perimeter = 0, area = 0;
        while(!queue.isEmpty()) {
            int tmp = queue.remove();
            area++;
            for (int[] dir : dirs) {
                int x = tmp % width + dir[0];
                int y = tmp / width + dir[1];
                if (x >= 0 && x < width && y >= 0 && y < height) {
                    char tmpType = list.get(y).charAt(x);
                    if (!visited.contains(y * width + x) && tmpType == type) {
                        visited.add(y * width + x);
                        queue.add(y * width + x);
                    } 
                    perimeter += tmpType != type ? 1 : 0;
                    
                } else {
                    perimeter++;
                }
            }
        }
        return perimeter * area;
    }
    
    private int find2(int pos, ArrayList<String> list) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(pos);
        visited.add(pos);
        char type = list.get(pos / width).charAt(pos % width);
        int area = 0;
        HashSet<Integer> ys = new HashSet<>();
        HashSet<Integer> xs = new HashSet<>();
        int[] maxX = new int[height];
        int[] minX = new int[height];
        int[] maxY = new int[width];
        int[] minY = new int[width];
        Arrays.fill(minX, Integer.MAX_VALUE);
        Arrays.fill(minY, Integer.MAX_VALUE);
        while(!queue.isEmpty()) {
            int tmp = queue.remove();
            int tx = tmp % width;
            int ty = tmp / width;
            ys.add(ty);
            xs.add(tx);
            maxX[ty] = Math.max(tx, maxX[ty]);
            minX[ty] = Math.min(tx, minX[ty]);
            maxY[tx] = Math.max(ty, maxY[tx]);
            minY[tx] = Math.min(ty, minY[tx]);
            area++;
            for (int[] dir : dirs) {
                int x = tmp % width + dir[0];
                int y = tmp / width + dir[1];
                if (x >= 0 && x < width && y >= 0 && y < height) {
                    char tmpType = list.get(y).charAt(x);
                    if (!visited.contains(y * width + x) && tmpType == type) {
                        visited.add(y * width + x);
                        queue.add(y * width + x);
                    }   
                } 
            }
        }
        int perimeter = 0;
        for (int y : ys) {
            int sideUp = 0;
            int sideDown = 0;
            for (int x = minX[y]; x <= maxX[y]; x++) {
                char tmpType = list.get(y).charAt(x);
                //Up
                int ny = y - 1;
                if (tmpType == type && (ny == -1 || list.get(ny).charAt(x) != type)) {
                    sideUp = 1;
                } else {
                    perimeter += sideUp;
                    sideUp = 0;
                }
                //Down
                ny = y + 1;
                if (tmpType == type && (ny == height || list.get(ny).charAt(x) != type)) {
                    sideDown = 1;
                } else {
                    perimeter += sideDown;
                    sideDown = 0;
                }
                
            }
            perimeter += sideUp;
            perimeter += sideDown;  
        }
        for (int x : xs) {
            int sideLeft = 0;
            int sideRight = 0;
            for (int y = minY[x]; y <= maxY[x]; y++) {
                char tmpType = list.get(y).charAt(x);
                //Left
                int nx = x - 1;
                if (tmpType == type && (nx == -1 || list.get(y).charAt(nx) != type)) {
                    sideLeft = 1;
                } else {
                    perimeter += sideLeft;
                    sideLeft = 0;
                }
                //Right
                nx = x + 1;
                if (tmpType == type && (nx == width || list.get(y).charAt(nx) != type)) {
                    sideRight = 1;
                } else {
                    perimeter += sideRight;
                    sideRight = 0;
                }
                
            }
            perimeter += sideLeft;
            perimeter += sideRight;  
        }
        return area * perimeter;
    }
}
