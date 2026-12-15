package javabasic.chapter07.packageandimport;

import java.io.File;
import java.util.Comparator;
import java.util.Objects;
import java.util.StringJoiner;
import java.io.UnsupportedEncodingException;
import static java.lang.Math.*;
import java.lang.Integer;

class ObjectsEx1 {
    public static void main(String[] args) {
        Object o1 = new Object();
        Object o2 = null;

        // null check method
        System.out.println("========= null check method");
        System.out.println(Objects.isNull(o1));
        System.out.println(Objects.isNull(o2));
        System.out.println(Objects.nonNull(o1));
        System.out.println(Objects.nonNull(o2));
        System.out.println(Objects.requireNonNull(o1));
        try {
            System.out.println(Objects.requireNonNull(o2, "o2 is null"));
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
        }

        // equals method
        // Objects의 equals는 내부적으로 null 체크를 해준다.
        System.out.println("========= equals method");
        Object o3 = o1;
        System.out.println(Objects.equals(o1, o2));
        System.out.println(Objects.equals(o1, o3));
        // Object의 equal는 null check를 해주어야한다.
        if (o1 != null && o1.equals(o3)) {
            System.out.println(o1.equals(o3));
        }

        // deepEquals method
        System.out.println("========= deepEquals method");
        String[][] ndarr1 = new String[][] { { "a", "b" }, { "c", "d" }, { "e", "f" } };
        String[][] ndarr2 = new String[][] { { "a", "b" }, { "c", "d" }, { "e", "f" } };
        String[][] ndarr3 = new String[][] { { "a", "x" }, { "c", "d" }, { "e", "f" } };
        System.out.println(Objects.deepEquals(ndarr1, ndarr2));
        System.out.println(Objects.deepEquals(ndarr1, ndarr3));
        System.out.println(Objects.equals(ndarr1, ndarr2));
        System.out.println(Objects.equals(ndarr1, ndarr3));

        // toString method
        System.out.println("========= toString method");
        Integer i2 = null;
        try {
            System.out.println("Objects.toString");
            System.out.println(Objects.toString(i2));
            System.out.println(Objects.toString(i2, "100"));
            System.out.println("Object.toString test1"); // Object의 toString은 null 체크를 안해주므로 NullPointerException 발생
            System.out.println(i2.toString());
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
        }

        // hashCode method
        System.out.println("========= hashCode method");
        System.out.println(Objects.hashCode(o1));
        System.out.println(Objects.hashCode(o2));
        System.out.println(Objects.hashCode(o3));

        // compare method
        System.out.println("========= compare method");
        Comparator c = String.CASE_INSENSITIVE_ORDER;
        String aa = "aa";
        String bb = "bb";
        String AA = "AA";
        System.out.println(Objects.compare(aa, bb, c));
        System.out.println(Objects.compare(aa, AA, c));
        System.out.println(Objects.compare(aa, aa, c));
        System.out.println(Objects.compare(bb, aa, c));

    }
}