package javabasic.chapter09;

import java.math.BigInteger;

public class BigIntegerEx1 {
    public static void main(String[] args) {
        BigInteger val1 = new BigInteger("1234512345123451234512345");
        BigInteger val2 = new BigInteger("FFFF", 16);
        BigInteger val3 = BigInteger.valueOf(1234567890L);
        System.out.println(val1.toString());
        System.out.println(val1.toByteArray());
        System.out.println(val1.longValue());
        try {
            System.out.println(val1.intValueExact());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
