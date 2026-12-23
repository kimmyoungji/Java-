package javabasic.chapter09;

import java.util.StringTokenizer;

public class StringTokenizerEx1 {
    public static void main(String[] args) {
        String str1 = "100|101|102,200|201|202,300|301|302";
        StringTokenizer st = new StringTokenizer(str1, ",");
        while (st.hasMoreTokens()) {
            String t1 = st.nextToken();
            System.out.println(t1);
            StringTokenizer st3 = new StringTokenizer(t1, "|");
            while (st3.hasMoreTokens()) {
                System.out.println(st3.nextToken());
            }
        }
        StringTokenizer st2 = new StringTokenizer(str1, ",", true);
        while (st2.hasMoreTokens()) {
            System.out.println(st2.nextToken());
        }
    }
}
