package adventofcode2024;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;



public class Day3 {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub
        ArrayList<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("input/day3/input.txt"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }
        reader.close();
        Day3 day = new Day3();
        System.out.println("Part 1: " + day.part1(list));
        System.out.println("Part 2: " + day.part2(list));
    }
    
    private long part1(ArrayList<String> list) {
        long res = 0;
        String str = "";
        for (String tmp : list) {
            str += tmp;
        }
        String regex = ".*?mul\\(([0-9]{1,8}),([0-9]{1,8})\\).*?";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(str);
        while (matcher.find()) {
            res += Integer.parseInt(matcher.group(1)) * Integer.parseInt(matcher.group(2));   
        }
        return res;
    }
    
    private long part2(ArrayList<String> list) {
        long res = 0;
        String str = "";
        for (String tmp : list) {
            str += tmp;
        }
        String regex = ".*?(mul\\(([0-9]{1,8}),([0-9]{1,8})\\)|don\\'t\\(\\)|do\\(\\)).*?";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(str);
        boolean math = true;
        while (matcher.find()) {
           if (matcher.group(1).equals("do()")) {
               math = true;
           } else if (matcher.group(1).equals("don't()")) {
               math = false;
           } else {
               res += math ? Integer.parseInt(matcher.group(2)) * Integer.parseInt(matcher.group(3)) : 0;
           }
        }
        return res;
    }
}
