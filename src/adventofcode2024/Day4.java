package adventofcode2024;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Day4 {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub
        ArrayList<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("input/day4/input.txt"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }
        reader.close();
        Day4 day = new Day4();
        System.out.println("Part 1: " + day.part1(list));
        System.out.println("Part 2: " + day.part2(list));
    }
    
    private int part1(ArrayList<String> list) {
        int res = 0;
        int width = list.get(0).length();
        int height = list.size();
        int[][][] dirs = new int[][][] {
            {{0,0},{0,1},{0,2},{0,3}},
            {{0,0},{0,-1},{0,-2},{0,-3}},
            {{0,0},{1,0},{2,0},{3,0}},
            {{0,0},{-1,0},{-2,0},{-3,0}},
            {{0,0},{1,1},{2,2},{3,3}},
            {{0,0},{-1,1},{-2,2},{-3,3}},
            {{0,0},{-1,-1},{-2,-2},{-3,-3}},
            {{0,0},{1,-1},{2,-2},{3,-3}}
        };
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                for (int a = 0; a < dirs.length; a++) {
                    String tmp = "";
                    for (int b = 0; b < dirs[a].length; b++) {
                        int nx = x + dirs[a][b][0];
                        int ny = y + dirs[a][b][1];
                        if (nx >= 0 && nx < width && ny >= 0 && ny < height) {
                            tmp += list.get(ny).charAt(nx);
                        }
                    }
                    res += tmp.equals("XMAS") ? 1 : 0;
                }
            }
        }
        return res;
    }
    
    private int part2(ArrayList<String> list) {
        int res = 0;
        int width = list.get(0).length();
        int height = list.size();
        int[][][] dirs = new int[][][] {
            {{-1,1},{0,0},{1,-1}},
            {{1,1},{0,0},{-1,-1}},
        };
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int t = 0;
                for (int a = 0; a < dirs.length; a++) {
                    String tmp = "";
                    for (int b = 0; b < dirs[a].length; b++) {
                        int nx = x + dirs[a][b][0];
                        int ny = y + dirs[a][b][1];
                        if (nx >= 0 && nx < width && ny >= 0 && ny < height) {
                            tmp += list.get(ny).charAt(nx);
                        }
                    }
                    t += tmp.equals("MAS") || tmp.equals("SAM") ? 1 : 0;
                }
                res += t == dirs.length ? 1 : 0;
            }
        }
        return res;
    }
}
