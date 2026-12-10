package javabasic.chapter07.packageandimport;

import java.io.File;
import java.util.StringJoiner;
import java.io.UnsupportedEncodingException;

class StringBufferEx2 {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("01");
        StringBuffer sb2 = sb.append(23);
        sb.append('4').append(56);

        StringBuffer sb3 = sb.append(78);
        sb3.append(9.0);

        System.out.println(sb);
        System.out.println(sb2);
        System.out.println(sb3);

        System.out.println(sb.deleteCharAt(0));
        System.out.println(sb.delete(2, 3));
        System.out.println(sb.insert(2, 'a'));
        System.out.println(sb.replace(0, 1, "a"));
        System.out.println(sb.capacity());
        System.out.println(sb.length());

    }
}