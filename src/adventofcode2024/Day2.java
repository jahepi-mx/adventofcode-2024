package adventofcode2024;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public class Day2 {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub
        ArrayList<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("input/day2/input.txt"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }
        reader.close();
        Day2 day = new Day2();
        System.out.println("Part 1: " + day.run(list, true));
        System.out.println("Part 2: " + day.run(list, false));
    }
    
    private int run(ArrayList<String> list, boolean partA) {
        int sum = 0;
        for (int a = 0; a < list.size(); a++) {
            String[] parts = list.get(a).split(" ");
            int[] intArray = Arrays.stream(parts).mapToInt(Integer::parseInt).toArray();
            boolean res = this.check(intArray);
            sum += res ? 1 : 0;
            if (!res && !partA) {
                sum += this.checkCombinations(intArray) ? 1 : 0;
            }
        }
        return sum;
    }
    
    private boolean checkCombinations(int[] tmp) {
        for (int b = 0; b < tmp.length; b++) {
            int[] tmp2 = new int[tmp.length - 1];
            for (int c = 0, d = 0; c < tmp.length; c++) {
                if (b != c) {
                    tmp2[d++] = Integer.valueOf(tmp[c]);
                }
            }
            if (check(tmp2)) {
                return true;
            }
        }
        return false;
    }
    
    private boolean check(int[] tmp) {
        boolean up = tmp[1] - tmp[0] >= 0;
        boolean good = true;
        for (int b = 0; b < tmp.length - 1; b++) {
            int diff = tmp[b + 1] - tmp[b];
            good = up && !(diff > 0 && diff <= 3) ? false : good;
            good = !up && !(diff < 0 && diff >= -3) ? false : good;  
        }
        return good;
    }

}
