package adventofcode2024;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Day7 {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub
        ArrayList<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("input/day7/input.txt"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }
        reader.close();
        Day7 day = new Day7();
        System.out.println("Part 1: " + day.run(list, true));
        System.out.println("Part 2: " + day.run(list, false));
    }
    
    private long run(ArrayList<String> list, boolean partA) {
        long res = 0;
        for (String line : list) {
            String[] parts = line.split(":");
            long target = Long.valueOf(parts[0]);
            String[] nums2 = parts[1].trim().split(" ");
            long[] nums = new long[nums2.length];
            for (int a = 0; a < nums.length; a++) {
                nums[a] = Long.valueOf(nums2[a]);
            }
            res += partA ? find(target, 0, 0, nums): find2(target, 0, 0, nums);
        }
        return res;
    }
    
    private long find(long target, int step, long prev, long[] nums) {
        if (nums.length == step) {
            return prev == target ? target : 0;
        }
        if (prev > target) {
            return 0;
        }
        
        long resA = find(target, step + 1, step == 0 ? nums[step] : prev + nums[step], nums);
        long resB = find(target, step + 1, step == 0 ? nums[step] : prev * nums[step], nums);
        
        return Math.max(resA, resB);
    }
    
    private long find2(long target, int step, long prev, long[] nums) {
        if (nums.length == step) {
            return prev == target ? target : 0;
        }
        if (prev > target) {
            return 0;
        }
        
        long resA = find2(target, step + 1, step == 0 ? nums[step] : prev + nums[step], nums);
        long resB = find2(target, step + 1, step == 0 ? nums[step] : prev * nums[step], nums);
        int pow = (int) (Math.floor(Math.log10(nums[step])) + 1);
        long tens = (long) Math.pow(10, pow);
        long resC = find2(target, step + 1, step == 0 ? nums[step] : prev * tens + nums[step], nums);
        resA = Math.max(resA, resB);
        return Math.max(resA, resC);
    }
}
