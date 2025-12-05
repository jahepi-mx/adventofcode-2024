package adventofcode2024;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Day17 {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub
        ArrayList<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("input/day17/input.txt"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }
        reader.close();
        Day17 day = new Day17();
        System.out.println("Part 1: " + day.run(list, true));
        System.out.println("Part 2: " + day.run(list, false));
    }
    
    long a, b, c;
    private String run(ArrayList<String> list, boolean part1) {
        String str = "";
        a = Long.valueOf(list.get(0).split(":")[1].trim());
        b = Long.valueOf(list.get(1).split(":")[1].trim());
        c = Long.valueOf(list.get(2).split(":")[1].trim());
        String[] program = list.get(4).split(":")[1].split(",");
        int[] programNums = new int[program.length];
        for (int a = 0; a < program.length; a++) {
            programNums[a] = Integer.valueOf(program[a].trim());
        }
        int ins = 0;
        while (ins < program.length - 1) {
            int opcode = programNums[ins];
            int operand = programNums[ins + 1];
            if (opcode == 0) {
                a = a / (1l << combo(operand));
            } else if (opcode == 1) {
                b = b ^ operand;
            } else if (opcode == 2) {
                b = combo(operand) % 8L;
            } else if (opcode == 3) {
                if (a != 0) {
                    ins = operand;
                    continue;
                }
            } else if (opcode == 4) {
                b = b ^ c;
            } else if (opcode == 5) {
                str += (combo(operand) % 8L)  + ",";
            } else if (opcode == 6) {
                b = a / (1l << combo(operand));
            } else if (opcode == 7) {
                c = a / (1l << combo(operand));
            }
            ins += 2;
        }
        
        return part1 ? str.substring(0, str.length() - 1) : find(1, 8, programNums.length - 1, programNums) + "";
    }
    
    private long find(long from, long to, int index, int[] nums) {
        if (index == -1) {
            return from / 8;
        }
        long ret = Long.MAX_VALUE;
        for (long a = from; a < to; a++) {
            long b = (a % 8l) ^ 1l;
            long c = a / (1l << b);
            b = b ^ 5;
            b = b ^ c;
            long res = b % 8;
            if (res == nums[index]) {
                ret = Math.min(find(a * 8l, (a + 1) * 8l, index - 1, nums), ret);
            }
        }
        return ret;
    }
    
    private long combo(int operand) {
        if (operand >= 0 && operand <= 3) {
            return operand;
        }
        if (operand == 4) {
            return a;
        }
        if (operand == 5) {
            return b;
        }
        if (operand == 6) {
            return c;
        }
        return 0;
    }
}
