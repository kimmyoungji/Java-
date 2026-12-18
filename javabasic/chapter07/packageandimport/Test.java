package javabasic.chapter07.packageandimport;

import java.io.File;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;
import java.util.Random;
import java.util.StringJoiner;
import java.io.UnsupportedEncodingException;
import static java.lang.Math.*;
import java.lang.Integer;
import java.util.random.*;
import java.util.regex.*;

class RegexEx1 {

    public static void main(String[] args) {
        String[] data = { "bat", "baby", "bonus", "c", "cA", "ca", "co", "c.", "c0", "c#", "car", "combat", "count",
                "date", "disc" };
        String[] patterns = { ".*", "c[a-z]*", "c[a-z]", "c[a-zA-Z]", "c[a-zA-Z0-9]", "c.", "c.*", "c\\.", "c\\w",
                "c\\d", "c.*t", "[b|c].*", ".*a.*", "[b|c].{2}" };
        for (int x = 0; x < patterns.length; x++) {
            Pattern p = Pattern.compile(patterns[x]);
            System.out.print(patterns[x] + ": ");
            for (int i = 0; i < data.length; i++) {
                Matcher m = p.matcher(data[i]);
                if (m.matches()) {
                    System.out.print(data[i] + ",");
                }
            }
            System.out.println();
        }

        String s2 = "HP: 010-5550-7237, HOME: 031-958-0166";
        Pattern p2 = Pattern.compile("(0\\d{1,2})-(\\d{3,4})-(\\d{4})");
        Matcher m2 = p2.matcher(s2);
        while (m2.find()) {
            System.out.println(m2.group(1));
            System.out.println(m2.group(2));
            System.out.println(m2.group(3));
        }

        // 5) 치환
        String s3 = "A broken hand works, but not a broken heart.";
        Pattern p3 = Pattern.compile("broken");
        Matcher m3 = p3.matcher(s3);
        StringBuffer sb = new StringBuffer();
        while (m3.find()) {
            m3.appendReplacement(sb, "drunken");
        }
        // m3.appendTail(sb); // 치환된 이후의 부분을 sb에 덧붙인다.
        System.out.println(sb);
    }

}