package javabasic.chapter09;

import java.io.File;
import java.util.Scanner;

public class ScannerEx3 {
    public static void main(String[] args) throws Exception {
        Scanner s = new Scanner(new File("/Users/myoungjikim/dev/standardOfJava/javabasic/chapter09/temp.txt"));

        while (s.hasNextLine()) {
            int sum = 0;
            String line = s.nextLine();
            Scanner s2 = new Scanner(line).useDelimiter(",");

            while (s2.hasNextLine()) {
                sum += s2.nextInt();
            }

            System.out.println(line + "/ sum:" + sum);
        }
    }
}
