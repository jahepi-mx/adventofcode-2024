package adventofcode2024;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;

public class Day21 {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub
        ArrayList<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("input/day21/input.txt"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }
        reader.close();
        Day21 day = new Day21();
        System.out.println("Part 1: " + day.part1(list));
        System.out.println("Part 2: " + day.part2(list));
    }
    // 179A
    String npad = "789"
                + "456"
                + "123"
                + "#0A";
    
    String dpad = "#^A"
                + "<v>";

    int nw = 3, nh = 4;
    int dw = 3, dh = 2;
    int[][] dirs = new int[][] {{1,0},{0,1},{-1,0},{0,-1}};
    int[] nVectors, dVectors;
    String dirsStr = ">v<^";
    
    private int part1(ArrayList<String> list) {
        int res = 0;
        nVectors = new int[255];
        dVectors = new int[255];
        for (int a = 0; a < npad.length(); a++) {
            nVectors[npad.charAt(a)] = a;
        }
        for (int a = 0; a < dpad.length(); a++) {
            dVectors[dpad.charAt(a)] = a;
        }
        
        for (String code : list) {
            int min = Integer.MAX_VALUE;
            ArrayList<ArrayList<String>> paths =  new ArrayList<>();
            for (int a = 0; a < code.length(); a++) {
                paths.add(new ArrayList<String>());
            }
            char prevCmd = 'A';
            for (int i = 0; i < code.length(); i++) {
                bfs(nVectors[prevCmd], nVectors[code.charAt(i)], nw, nh, npad, paths, i);
                prevCmd = code.charAt(i);
            }
            ArrayList<String> out = new ArrayList<>();
            getFullPaths(paths, out, "", 0);
            
            for (String code2 : out) {
                paths =  new ArrayList<>();
                for (int a = 0; a < code2.length(); a++) {
                    paths.add(new ArrayList<String>());
                }
                prevCmd = 'A';
                for (int i = 0; i < code2.length(); i++) {
                    bfs(dVectors[prevCmd], dVectors[code2.charAt(i)], dw, dh, dpad, paths, i);
                    prevCmd = code2.charAt(i);
                }
                out = new ArrayList<>();
                getFullPaths(paths, out, "", 0);
                
                for (String code3 : out) {
                    paths =  new ArrayList<>();
                    for (int a = 0; a < code3.length(); a++) {
                        paths.add(new ArrayList<String>());
                    }
                    prevCmd = 'A';
                    for (int i = 0; i < code3.length(); i++) {
                        bfs(dVectors[prevCmd], dVectors[code3.charAt(i)], dw, dh, dpad, paths, i);
                        prevCmd = code3.charAt(i);
                    }
                    out = new ArrayList<>();
                    getFullPaths(paths, out, "", 0);
                    
                    for (String code4 : out) {
                        min = Math.min(min, code4.length());
                    }   
                } 
            }
            System.out.println(min);
        }
        
        
        return res;
    }
    
    void bfs(int from, int to, int w, int h, String map, ArrayList<ArrayList<String>> paths, int index) {
        int[] visited = new int[w * h];
        HashSet<Dir>[] parents = new HashSet[w * h];
        for (int a = 0; a < w * h; a++) {
            parents[a] = new HashSet<Dir>();
        }
        Queue<Integer> queue = new LinkedList<>();
        queue.add(from);
        while (!queue.isEmpty()) {
            int pos = queue.remove();
            visited[pos] = 1;
            for (int a = 0; a < dirs.length; a++) {
                int nx = pos % w + dirs[a][0];
                int ny = pos / w + dirs[a][1];
                if (nx >= 0 && nx < w && ny >= 0 && ny < h 
                        && visited[ny * w + nx] == 0 && map.charAt(ny * w + nx) != '#') {
                    queue.add(ny * w + nx);
                    parents[ny * w + nx].add(new Dir(dirsStr.charAt(a), pos));
                }
            }
        }
        print(parents, to, from,  "", paths, index);
    }
    
    void getFullPaths(ArrayList<ArrayList<String>> paths, ArrayList<String> out, String pathStr, int index) {
        if (index == paths.size()) {
            out.add(pathStr);
        } else {
            for (String path : paths.get(index)) {
                getFullPaths(paths, out, pathStr + path, index + 1);
            }
        }
    }
    
    void print(HashSet<Dir>[] parents, int start, int end, String path, ArrayList<ArrayList<String>> paths, int index) {
        if (start == end) {
            paths.get(index).add(path + 'A');
        }
        for (Dir dir : parents[start]) {
            print(parents, dir.pos, end, path + dir.dir, paths, index);
        }
    }
    
    class Dir {
        char dir;
        int pos;
        Dir(char dir, int pos) {
            this.dir = dir;
            this.pos = pos;
        }
        public boolean equals(Object obj) {
            Dir tmp = (Dir) obj;
            return tmp.dir == dir && tmp.pos == pos;
        }
        public int hashCode() {
            return Integer.hashCode(pos * 1000 + dir);
        }
    }
    
    private int part2(ArrayList<String> list) {
        int res = 0;
        
        return res;
    }
}
