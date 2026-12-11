package javabasic.chapter07.packageandimport;

import java.io.File;
import java.util.StringJoiner;
import java.io.UnsupportedEncodingException;
import static java.lang.Math.*;

class MathEx3 {
    public static void main(String[] args) {
        int x1 = 1;
        int y1 = 1;
        int x2 = 2;
        int y2 = 2;

        double a = sqrt(pow(x2 - x1, 2) + pow(y2 - y1, 2));
        double b = a * sin(PI / 4);
        double c = a * cos(PI / 4);
        double d = a * cos(toRadians(PI / 4));

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
    }
}