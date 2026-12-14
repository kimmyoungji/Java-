package javabasic.chapter07.packageandimport;

import java.io.File;
import java.util.StringJoiner;
import java.io.UnsupportedEncodingException;
import static java.lang.Math.*;
import java.lang.Integer;

class WrapperEx3 {
    public static void main(String[] args) {
        int i = 10;

        Integer intg = (Integer) i; // 오토박싱
        Object obj = (Object) intg; // 자식형 -> 부모형 자동 형변환
        Long lng = 100L; // 오토박싱

        Integer i2 = intg + 10; // 래퍼클래스와 기본형 사이의 연산 가능
        long l1 = intg + lng; // 래퍼클래스 사이의 덧셈가능
        long l2 = intg - lng;
        long l3 = intg * lng;
        long l4 = intg / lng;
        long l5 = intg % lng;
        long l6 = intg ^ lng; // 주의! 지수연산 아님

        Integer intg2 = Integer.valueOf(20);
        int i3 = (int) intg2; // 오토언박싱

        System.out.println(i);
        System.out.println(intg);
        System.out.println(obj);
        System.out.println(lng);
        System.out.println(i2);
        System.out.println(intg + " + " + lng + " = " + l1);
        System.out.println(intg + " - " + lng + " = " + l2);
        System.out.println(intg + " * " + lng + " = " + l3);
        System.out.println(intg + " / " + lng + " = " + l4);
        System.out.println(intg + " % " + lng + " = " + l5);
        System.out.println(intg + " ^ " + lng + " = " + l6);
        System.out.println(intg2);
        System.out.println(i3);

    }
}