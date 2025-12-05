package adventofcode2024;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;

public class Day15 {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub
        ArrayList<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("input/day15/input.txt"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }
        reader.close();
        Day15 day = new Day15();
        long start = System.currentTimeMillis();
        System.out.println("Part 1: " + day.part1(list));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
        start = System.currentTimeMillis();
        System.out.println("Part 2: " + day.part2(list));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
    }
    
    int[][] dirs = new int[][] {{1,0}, {0,-1}, {-1,0}, {0,1}};
    String dirStr = ">^<v";
    
    private int part1(ArrayList<String> list) {
        int res = 0;
        int width = list.get(0).length();
        int height = list.size() - 21;
        int[] map = new int[height * width];
        int pos = 0;
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                char ch = list.get(y).charAt(x);
                if (ch == '@') {
                    pos = y * width + x;
                }
                map[y * width + x] = ch == '#' ? 1 : (ch == 'O' ? 2 : 0);
            }
        }
        for (int a = height + 1; a < list.size(); a++) {
            for (char dir : list.get(a).toCharArray()) {
                int[] d = dirs[dirStr.indexOf(dir + "")];
                int x = pos % width + d[0];
                int y = pos / width + d[1];
                if (map[y * width + x] == 0) {
                    pos = y * width + x;
                } else if (map[y * width + x] == 2) {
                    int tmp = y * width + x;
                    while (map[tmp] == 2) {
                        tmp = (tmp / width + d[1]) * width + tmp % width + d[0];
                    }
                    if (map[tmp] == 0) {
                        pos = y * width + x;
                        while (tmp != pos) {
                            map[tmp] = 2;
                            tmp = (tmp / width + d[1] * -1) * width + tmp % width + d[0] * -1;
                            map[tmp] = 0;
                        }
                    }
                    
                }
            }
        }
        for (int a = 0; a < width * height; a++) {
            res += map[a] == 2 ? 100 * (a / width) + a % width : 0;
        }
        return res;
    }
    
    private int part2(ArrayList<String> list) {
        int res = 0;
        int width = list.get(0).length();
        int height = list.size() - 21;
        int[] map = new int[height * width * 2];
        int pos = 0;
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                char ch = list.get(y).charAt(x);
                if (ch == '@') {
                    pos = y * width * 2 + x * 2;
                }
                if (ch == '#') {
                    map[y * width * 2 + x * 2] = map[y * width * 2 + x * 2 + 1] = 1;
                }
                if (ch == 'O') {
                    map[y * width * 2 + x * 2] = 2;
                    map[y * width * 2 + x * 2 + 1] = 3;
                }
            }
        }
        width *= 2;
        int[][] dirHelp = new int[][] {{}, {}, {1,0}, {-1,0}};
        for (int a = height + 1; a < list.size(); a++) {
            for (char dir : list.get(a).toCharArray()) {
                int[] d = dirs[dirStr.indexOf(dir + "")];
                int x = pos % width + d[0];
                int y = pos / width + d[1];
                if (map[y * width + x] == 0) {
                    pos = y * width + x;
                } else if (map[y * width + x] == 2 || map[y * width + x] == 3) {
                    Queue<Integer> queue = new LinkedList<>();
                    HashSet<Integer> visited = new HashSet<>();
                    ArrayList<Pos> positions = new ArrayList<>();
                    queue.add(y * width + x);
                    visited.add(y * width + x);
                    while (!queue.isEmpty()) {
                        int p = queue.remove();
                        int ty = p / width;
                        int tx = p % width;
                        int ty2 = ty + dirHelp[map[p]][1];
                        int tx2 = tx + dirHelp[map[p]][0];
                        int ty3 = ty + d[1];
                        int tx3 = tx + d[0];
                        positions.add(new Pos(map[ty * width + tx], ty * width + tx));
                        if (!visited.contains(ty2 * width + tx2)) {
                            queue.add(ty2 * width + tx2);
                            visited.add(ty2 * width + tx2);
                        }
                        if (!visited.contains(ty3 * width + tx3) && (map[ty3 * width + tx3] == 2 || map[ty3 * width + tx3] == 3)) {
                            queue.add(ty3 * width + tx3);
                            visited.add(ty3 * width + tx3);
                        } 
                    } 
                    boolean canMove = true;
                    for (Pos posObj : positions) {
                        int v = map[(posObj.pos / width + d[1]) * width + posObj.pos % width + d[0]];
                        canMove = v == 1 ? false : canMove;
                    }
                    if (canMove) {
                        pos = y * width + x;
                        for (Pos posObj : positions) {
                            map[posObj.pos] = 0;
                        }
                        for (Pos posObj : positions) {
                            map[(posObj.pos / width + d[1]) * width + posObj.pos % width + d[0]] = posObj.ch; 
                        }
                    }
                }
            }
        }
        for (int a = 0; a < width * height; a++) {
            res += map[a] == 2 ? 100 * (a / width) + a % width : 0;
        }
        return res;
    }
    
    class Pos {
        int ch, pos;
        Pos(int ch, int pos) {
            this.ch = ch;
            this.pos = pos;
        }
    }
}
