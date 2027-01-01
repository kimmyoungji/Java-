package javabasic.chapter09;

import static java.math.RoundingMode.*;
import java.math.BigDecimal;
import java.math.MathContext;

public class BigDecimalEx1 {
    public static void main(String[] args) {
        BigDecimal bd1 = new BigDecimal("123.456");
        BigDecimal bd2 = new BigDecimal("1.0");

        System.out.println("bd1:(unsacledValue/scale/precision)=(" + bd1.unscaledValue() + '/' + bd1.scale() + '/'
                + bd1.precision() + ')');
        System.out.println("bd2:(unsacledValue/scale/precision)=(" + bd2.unscaledValue() + '/' + bd2.scale() + '/'
                + bd2.precision() + ')');

        BigDecimal bd3 = bd1.multiply(bd2);
        System.out.println(bd3);
        System.out.println("bd3:(unsacledValue/scale/precision)=(" + bd3.unscaledValue() + '/' + bd3.scale() + '/'
                + bd3.precision() + ')');

        BigDecimal bd4 = bd1.divide(bd2, 2, HALF_UP);
        System.out.println(bd4);
        System.out.println("bd4:(unsacledValue/scale/precision)=(" + bd4.unscaledValue() + '/' + bd4.scale() + '/'
                + bd4.precision() + ')');

        BigDecimal bd5 = bd1.divide(bd2, new MathContext(2, HALF_UP));
        System.out.println(bd5);
        System.out.println("bd5:(unsacledValue/scale/precision)=(" + bd5.unscaledValue() + '/' + bd5.scale() + '/'
                + bd5.precision() + ')');

    }
}
