package javabasic.chapter09;

import java.math.BigInteger;

public class BigIntegerEx2 {
    public static void main(String[] args) throws Exception {
        for (int i = 1; i < 100; i++) {
            System.out.println("!" + i + "=" + calcFactorial(i));
            Thread.sleep(300);
        }
    }

    private static String calcFactorial(int n) {
        return factorial(BigInteger.valueOf(n)).toString();
    }

    private static BigInteger factorial(BigInteger n) {
        if (n.equals(BigInteger.ZERO)) {
            return BigInteger.ONE;
        } else {
            return n.multiply(factorial(n.subtract(BigInteger.ONE)));
        }
    }
}
