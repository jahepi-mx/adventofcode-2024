package adventofcode2024;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

public class Day16 {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub
        ArrayList<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("input/day16/input.txt"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }
        reader.close();
        Day16 day = new Day16();
        long start = System.currentTimeMillis();
        System.out.println("Part 1: " + day.run(list, true));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
        start = System.currentTimeMillis();
        System.out.println("Part 2: " + day.run(list, false));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
    }
    
    int[][] dirs = new int[][] {{1,0}, {0,1}, {-1,0}, {0,-1}};
    int width = 0, height = 0;
    private int run(ArrayList<String> list, boolean partA) {
        width = list.get(0).length();
        height = list.size();
        int[] map = new int[width * height];
        int pos = 0, target = 0;
        for (int a = 0; a < width * height; a++) {
            if (list.get(a / width).charAt(a % width) == '#') {
                map[a] = 1;
            }
            if (list.get(a / width).charAt(a % width) == 'S') {
                pos = a;
            }
            if (list.get(a / width).charAt(a % width) == 'E') {
                target = a;
            }
        }
        int res = find(pos, target, 0, list);
        int count = 0;
        if (!partA) {
            for (int y = 0; y < height; y++) {
                for (int x = 0; x < width; x++) {
                    if (list.get(y).charAt(x) != '#') {
                        count += find(pos, y * width + x, 0, list) + find(y * width + x, target, lastDir, list) == res ? 1 : 0;
                    }
                }
            }
        }
        return partA ? res : count;
    }
    
    int lastDir = 0;
    private int find(int pos, int target, int direction, ArrayList<String> list) {
        int[] visited = new int[width * height];
        int[] distances = new int[width * height];
        int[] dir = new int[width * height];
        Arrays.fill(distances, Integer.MAX_VALUE);
        PriorityQueue<Node> queue = new PriorityQueue<>((a, b) -> (distances[a.pos] - distances[b.pos]));
        queue.add(new Node(pos, direction));
        distances[pos] = 0;
        while (!queue.isEmpty()) {
            Node node = queue.remove();
            visited[node.pos] = 1;
            if (node.pos == target) {
                break;
            }
            for (int a = 0; a < dirs.length; a++) {
                int x = node.pos % width + dirs[a][0];
                int y = node.pos / width + dirs[a][1];
                if (x >= 0 && y >= 0 && x < width && y < height && visited[y * width + x] == 0 && list.get(y).charAt(x) != '#') {
                    int cost = a == node.dir ? 1 : 1001;
                    if (distances[node.pos] + cost < distances[y * width + x]) {
                        distances[y * width + x] = distances[node.pos] + cost;
                        dir[y * width + x] = a;
                    }
                    queue.add(new Node(y * width + x, a));
                }
            }
        }
        lastDir = dir[target];
        return distances[target];
    }
    
    class Node {
        int pos, dir;
        Node(int pos, int dir) {
            this.pos = pos;
            this.dir = dir;
        }
    }
}
