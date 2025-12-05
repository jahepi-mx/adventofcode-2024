package adventofcode2024;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Day5 {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub
        ArrayList<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("input/day5/input.txt"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }
        reader.close();
        Day5 day = new Day5();
        System.out.println("Part 1: " + day.run(list, true));
        System.out.println("Part 2: " + day.run(list, false));
    }
    
    int[] hash = new int[9999];
    private int run(ArrayList<String> list, boolean part1) {
        int res = 0;
        for (String line : list) {
            if (line.indexOf("|") >= 0) {
                String[] parts = line.split("\\|");
                int a = Integer.parseInt(parts[0]);
                int b = Integer.parseInt(parts[1]);
                hash[a * 100 + b] = 1;
            } else if (line.indexOf(",") >= 0) {
                String[] parts = line.split(",");
                int[] tmp = new int[parts.length];
                for (int i = 0; i < parts.length; i++) {
                    tmp[i] = Integer.parseInt(parts[i]);
                }
                int good = 1;
                for (int a = 0; a < tmp.length - 1; a++) {
                    for (int b = a; b < tmp.length - 1; b++) {
                        good = hash[tmp[b] * 100 + tmp[b + 1]] == 0 ? 0 : good;
                    }
                }
                if (good == 1 && part1) {
                    res += tmp[tmp.length / 2];
                } else if (good == 0 && !part1) {
                    res += sort(0, 0, tmp, new int[tmp.length], new int[tmp.length]);
                }
            }
        }
        return res;
    }
    
    
    private int sort(int prev, int len, int[] arr, int[] used, int[] nums) {
        if (len == arr.length) {
            return nums[nums.length / 2];
        }
        int res = 0;
        for (int a = 0; a < arr.length; a++) {
            if (prev == 0) {
                used[a] = 1;
                nums[len] = arr[a];
                int r = sort(arr[a], len + 1, arr, used, nums);
                res = r > 0 ? r : res;
                used[a] = 0;
            } else if (used[a] == 0) {
                used[a] = 1;
                if (hash[prev * 100 + arr[a]] == 1) {
                    nums[len] = arr[a];
                    int r = sort(arr[a], len + 1, arr, used, nums);
                    res = r > 0 ? r : res;
                }
                used[a] = 0;
            }
        }
        return res;
    }
}
