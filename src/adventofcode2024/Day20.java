package adventofcode2024;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

public class Day20 {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub
        ArrayList<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("input/day20/input.txt"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }
        reader.close();
        Day20 day = new Day20();
        long start = System.currentTimeMillis();
        System.out.println("Part 1: " + day.run(list, 2));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
        start = System.currentTimeMillis();
        System.out.println("Part 2: " + day.run(list, 20));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
    }
    
    int width = 0;
    int height = 0;
    int start = 0;
    int target = 0;
    ArrayList<Integer> paths = new ArrayList<>();
    int[] startArr, endArr;
    private int run(ArrayList<String> list, int n) {
        int res = 0;
        width = list.get(0).length();
        height = list.size();
        startArr = new int[width * height];
        endArr = new int[width * height];
        paths = new ArrayList<>();
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                start = list.get(y).charAt(x) == 'S' ? y * width  + x : start;
                target = list.get(y).charAt(x) == 'E' ? y * width  + x : target;
            }
        }
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (list.get(y).charAt(x) != '#') {
                    paths.add(y * width  + x);
                    distances(list, y * width  + x);
                }
            }
        }
        int limit = startArr[start] + endArr[start];
        for (int tmp : paths) {
            int distA = startArr[tmp];
            HashMap<Integer, Integer> map = positions(list, tmp, n);
            for (int newPos : map.keySet()) {
                int distB = endArr[newPos] + map.get(newPos);
                res += limit - (distA + distB) >= 100 ? 1 : 0;
            }
        }
        return res;
    }
    
    HashMap<Integer, Integer> positions(ArrayList<String> list , int position, int distance) {
        HashMap<Integer, Integer> positions = new HashMap<>();
        int[] visited = new int[width * height];
        int[] distances = new int[width * height];
        Queue<Integer> queue = new LinkedList<>();
        queue.add(position);
        visited[position] = 1;
        while (!queue.isEmpty()) {
            int vertex = queue.remove();
            if (distances[vertex] <= distance && list.get(vertex / width).charAt(vertex % width) != '#') {
                positions.put(vertex, distances[vertex]);
            }
            for (int[] dir : new int[][] {{1,0},{0,1},{-1,0},{0,-1}}) {
                int nx = vertex % width + dir[0];
                int ny = vertex / width + dir[1];
                if (nx >= 0 && nx < width && ny >= 0 && ny < height && visited[ny * width + nx] == 0) {
                    visited[ny * width + nx] = 1;
                    queue.add(ny * width + nx);
                    distances[ny * width + nx] = distances[vertex] + 1;
                }
            }
        }
        return positions;
    }
    
    void distances(ArrayList<String> list, int position) {
        int[] visited = new int[width * height];
        int[] distances = new int[width * height];
        Queue<Integer> queue = new LinkedList<>();
        queue.add(position);
        visited[position] = 1;
        while (!queue.isEmpty()) {
            int vertex = queue.remove();
            for (int[] dir : new int[][] {{1,0},{0,1},{-1,0},{0,-1}}) {
                int nx = vertex % width + dir[0];
                int ny = vertex / width + dir[1];
                if (nx >= 0 && nx < width && ny >= 0 && ny < height && visited[ny * width + nx] == 0 && list.get(ny).charAt(nx) != '#') {
                    visited[ny * width + nx] = 1;
                    queue.add(ny * width + nx);
                    distances[ny * width + nx] = distances[vertex] + 1;
                }
            }
        }
        startArr[position] = distances[start];
        endArr[position] = distances[target];
    }
}
