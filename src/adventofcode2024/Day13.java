package adventofcode2024;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Day13 {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub
        ArrayList<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("input/day13/input.txt"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }
        reader.close();
        Day13 day = new Day13();
        long start = System.currentTimeMillis();
        System.out.println("Part 1: " + day.run(list, true));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
        start = System.currentTimeMillis();
        System.out.println("Part 2: " + day.run(list, false));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
    }
    
    private long run(ArrayList<String> list, boolean partA) {
        long res = 0;
        double ax = 0, ay = 0, ar = 0, bx = 0, by = 0, br = 0;
        for (String str : list) {
            if (str.indexOf("Button A") >= 0) {
                String[] parts = str.split("\\,");
                ax = Integer.parseInt(parts[0].split("\\+")[1]);
                ay = Integer.parseInt(parts[1].split("\\+")[1]);
            }
            if (str.indexOf("Button B") >= 0) {
                String[] parts = str.split("\\,");
                bx = Integer.parseInt(parts[0].split("\\+")[1]);
                by = Integer.parseInt(parts[1].split("\\+")[1]);
            }
            if (str.indexOf("Prize") >= 0) {
                String[] parts = str.split("\\,");
                ar = Integer.parseInt(parts[0].split("\\=")[1]) + (partA ? 0 : 10000000000000l);
                br = Integer.parseInt(parts[1].split("\\=")[1]) + (partA ? 0 : 10000000000000l);
                double num = ay * ar + -ax * br;
                double den = ay * bx + -ax * by;
                double b = num / den;
                double a = (ar - (bx * b)) / ax;
                res += a % 1 == 0 && b % 1 == 0 ? a * 3 + b : 0;
            }
        }
        return res;
    }
}
