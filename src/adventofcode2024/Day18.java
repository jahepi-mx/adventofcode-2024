package adventofcode2024;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;

public class Day18 {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub
        ArrayList<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("input/day18/input.txt"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }
        reader.close();
        Day18 day = new Day18();
        long start = System.currentTimeMillis();
        System.out.println("Part 1: " + day.run(list, true));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
        start = System.currentTimeMillis();
        System.out.println("Part 2: " + day.run(list, false));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
    }
    
    private String run(ArrayList<String> list, boolean part1) {
        int size = 71;
        int start = part1 ? 1024 : 0;
        int end = part1 ? 1024 + 1 : list.size();
        for (int i = start ; i < end; i++) {
            int limit = i + 1;
            HashSet<Integer> set = new HashSet<>();
            for (int a = 0; a < limit; a++) {
                int x = Integer.parseInt(list.get(a).split(",")[0]);
                int y = Integer.parseInt(list.get(a).split(",")[1]);
                set.add(y * size + x);
            }
            
            Queue<Integer> queue = new LinkedList<>();
            int[] visited = new int[size * size];
            int[] distances = new int[size * size];
            queue.add(0);
            visited[0] = 1;
            while (!queue.isEmpty()) {
                int vertex = queue.remove();
                for (int[] dir : new int[][] {{1,0}, {0,1}, {-1,0}, {0,-1}}) {
                    int nx = vertex % size + dir[0];
                    int ny = vertex / size + dir[1];
                    if (nx >= 0 && nx < size && ny >= 0 && ny < size && visited[ny * size + nx] == 0 && !set.contains(ny * size + nx)) {
                        queue.add(ny * size + nx);
                        visited[ny * size + nx] = 1;
                        distances[ny * size + nx] = distances[vertex] + 1; 
                    }
                }
            }
            if (!part1 && distances[distances.length - 1] == 0) {
                return list.get(i);
            }
            if (part1) {
                return distances[distances.length - 1] + "";
            }
        }
        return "";
    }
}
