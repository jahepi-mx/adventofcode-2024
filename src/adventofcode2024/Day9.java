package adventofcode2024;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Stack;

public class Day9 {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub
        ArrayList<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("input/day9/input.txt"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }
        reader.close();
        Day9 day = new Day9();
        long start = System.currentTimeMillis();
        System.out.println("Part 1: " + day.part1(list));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
        start = System.currentTimeMillis();
        System.out.println("Part 2: " + day.part2(list));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
    }
    
    private long part1(ArrayList<String> list) {
        long res = 0;
        String str = list.get(0);
        int size = 0, i = 0;
        for (char ch : str.toCharArray()) {
            size += ch - 48;
        }
        int[] arr = new int[size];
        Arrays.fill(arr, -1);
        int len = 0, id = 0;
        for (char ch : str.toCharArray()) {
            int n = ch - 48;
            if (i++ % 2 == 0) {
                for (int a = 0; a < n; a++) {
                    arr[len + a] = id;
                }
                id++;
            }
            len += n;
        }
        int left = 0, right = arr.length - 1;
        while (left + 1 < right) {
            while (arr[left] >= 0) {
                left++;
            }
            while (arr[right] == -1) {
                right--;
            }
            arr[left] = arr[right];
            arr[right] = -1;
            left++;
            right--;
        }
        for (int a = 0; a < arr.length; a++) {
            res += arr[a] >= 0 ? a * arr[a] : 0;
        }
        return res;
    }
    
    private long part2(ArrayList<String> list) {
        long res = 0;
        String str = list.get(0);
        int size = 0, i = 0;
        for (char ch : str.toCharArray()) {
            size += ch - 48;
        }
        int[] arr = new int[size];
        Arrays.fill(arr, -1);
        int len = 0, id = 0;
        Stack<Data> stack = new Stack<>();
        for (char ch : str.toCharArray()) {
            int n = ch - 48;
            if (i++ % 2 == 0) {
                for (int a = 0; a < n; a++) {
                    arr[len + a] = id;
                }
                stack.push(new Data(len, len + n - 1, id));
                id++;
            }
            len += n;
        }
        while (!stack.isEmpty()) {
            Data data = stack.pop();
            int siz = 0, prevIndex = -1;
            for (int a = 0; a <= data.start; a++) {
                int value = arr[a];
                if (value >= 0) {
                    if (siz > 0 && data.size <= siz) {
                        for (int e = prevIndex, u = data.start; e < prevIndex + data.size; e++, u++) {
                            arr[e] = data.value;
                            arr[u] = -1;
                        }
                        break;
                    }
                    siz = 0;
                    prevIndex = -1;
                }
                siz += value == -1 ? 1 : 0;
                prevIndex = prevIndex == -1 && value == -1 ? a : prevIndex;
            }
        }
        for (int a = 0; a < arr.length; a++) {
            res += arr[a] >= 0 ? a * arr[a] : 0;
        }
        return res;
    }
    
    class Data {
        int start, end, value, size;
        Data(int s, int e, int v) {
            start = s;
            end = e;
            value = v;
            size = e - s + 1;
        }
    }
}
