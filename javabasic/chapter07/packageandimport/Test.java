package javabasic.chapter07.packageandimport;

import java.io.File;
import java.util.Comparator;
import java.util.Objects;
import java.util.Random;
import java.util.StringJoiner;
import java.io.UnsupportedEncodingException;
import static java.lang.Math.*;
import java.lang.Integer;
import java.util.random.*;

class RandomEx1 {
    public static void main(String[] args) {
        // 생성자
        Random rand1 = new Random(1);
        Random rand2 = new Random(1L);
        printRandInt(rand1, 5);
        printRandInt(rand2, 5); // 숫자 형에 상관없이 값이 같으면 같은 랜덤 순열이 생성된다.

        // 다양한 랜덤 수열 생성 함수
        printRandInt(rand1, 5, 100);
        printRandLong(rand1, 5);
        printRandFloat(rand1, 5);
        printRandDouble(rand1, 5);
        printRandBoolean(rand1, 5);
        printRandGaussian(rand1, 5);
    }

    private static void printRandInt(Random rand, int count) {
        System.out.println("randInt" + rand.toString());
        for (int i = 1; i < count + 1; i++) {
            System.out.println(rand.nextInt());
        }
    }

    private static void printRandInt(Random rand, int count, int bound) {
        System.out.println("randInt with bound" + rand.toString());
        for (int i = 1; i < count + 1; i++) {
            System.out.println(rand.nextInt(bound));
        }
    }

    private static void printRandLong(Random rand, int count) {
        System.out.println("randLong" + rand.toString());
        for (int i = 1; i < count + 1; i++) {
            System.out.println(rand.nextLong(i));
        }
    }

    private static void printRandFloat(Random rand, int count) {
        System.out.println("randFloat" + rand.toString());
        for (int i = 1; i < count + 1; i++) {
            System.out.println(rand.nextFloat(i));
        }
    }

    private static void printRandDouble(Random rand, int count) {
        System.out.println("randDouble" + rand.toString());
        for (int i = 1; i < count + 1; i++) {
            System.out.println(rand.nextDouble(i));
        }
    }

    private static void printRandBoolean(Random rand, int count) {
        System.out.println("randBoolean" + rand.toString());
        for (int i = 1; i < count + 1; i++) {
            System.out.println(rand.nextBoolean());
        }
    }

    private static void printRandGaussian(Random rand, int count) {
        System.out.println("randBoolean" + rand.toString());
        for (int i = 1; i < count + 1; i++) {
            System.out.println(rand.nextGaussian());
        }
    }

    private static void printRandBytes(Random rand, int count) {
        System.out.println("randBoolean" + rand.toString());
        for (int i = 1; i < count + 1; i++) {
            byte[] byteArr = new byte[6];
            rand.nextBytes(byteArr);
            System.out.println(byteArr);
        }
    }
}