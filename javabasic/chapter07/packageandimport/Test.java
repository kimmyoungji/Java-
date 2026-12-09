package javabasic.chapter07.packageandimport;

import java.io.File;
import java.util.StringJoiner;
import java.io.UnsupportedEncodingException;

class StringEx5 {
    public static void main(String[] args) {
        String str = "가";

        try {
            byte[] arr = str.getBytes("UTF-8");
            byte[] arr2 = str.getBytes("CP949");

            System.out.println(joinByteString(arr));
            System.out.println(joinByteString(arr2));
            System.out.println(new String(arr, "UTF-8"));
            System.out.println(new String(arr2, "CP949"));

        } catch (UnsupportedEncodingException e) {
            System.out.println(e.getMessage());
        }
    }

    static String joinByteString(byte[] bArr) {
        StringJoiner sj = new StringJoiner(":", "[", "]");

        for (byte b : bArr)
            sj.add(String.format("%02X", b));
        return sj.toString();
    }
}