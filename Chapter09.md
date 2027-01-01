# 9.lang패키지와 유용한 클래스

## 9.1. java.lang 패키지

### 9.1.1 Object 클래스
- Object 클래스는 멤버변수는 없고, 오직 11개의 메서드만 갖고 있다.
- 11개의 메서드
  - equals(): 두 객체의 참조변수를 비교하는 함수
  - hashCode(): 해싱 기법을 이용하여, 객체의 주소값을 인자로 해시 코드를 만들어 반환하는 함수
    - String 클래스는 문자열의 내용이 같으면, 동일한 해시코드를 반환하도록 hashCode메서드가 오버라이딩되어있기 때문에 내용이 같은 문자열은 동일한 해시코드값을 얻는다.
  - toString(): 인스턴스에 대한 정보를 문자열로 반환하는 함수
  - getClass(): 자신이 속한 클래스의 Class객체를 반환하는 함수
    - Class객체는 클래스의 모든 정보를 담고 있다
    - 클래스 당 1개만 존재한다.
    - 클래스 파일이 클래스 로더에 의해서 메모리에 올라갈 때, 자동으로 생성된다.
    - 클래스 로더는 실행 시에 필요한 클래스를 동적으로 메로리에 로드하는 역할을 한다.
    - 먼저 기존에 생성된 클래스 객체가 메모리에 있다면 해당 객체의 참조를 반환하고 없으면 클래스 패스에 지정된 경로를 따라서 클래스 파일을 찾아 Class 객체를 생성한다.
    - 못 찾으면 ClassNotFoundException이 발생하고, 찾으면 해당 클래스 파일을 읽어서 Class 객체로 반환한다.
    - Class객체를 얻는 다양한 방법
      - new Card().getClass();
      - Card.class;
      - Class.forName("Card");
  - clone(): 자신을 복제하여 새로운 인스턴스를 생성하는 함수 - 단 얕은 복사 
    - Cloneable 인터페이스를 구현한 클래스의 인스턴스만 clone을 통한 복제가 가능
    - 공변반환타입 == 반환타입구체화(부모객체를 생성하여 자식형으로 반환하는 함수)
    - 깊은 복사를 구현하고 싶다면, 멤버 객체를 직접 생성해서 원본값을 할당해주는 작업을 clone 오버라이딩을 통해 구현해주어야한다.
```java
class Circle implements Cloneable {
    Point p;
    double r;

    Circle(Point p, double r) {
        this.p = p;
        this.r = r;
    }

    public Circle shallowCopy() {
        Object obj = null;

        try {
            obj = super.clone();
        } catch (CloneNotSupportedException e) {
        }

        return (Circle) obj;
    }

    public Circle deepCopy() {
        Object obj = null;

        try {
            obj = super.clone();
        } catch (CloneNotSupportedException e) {
        }

        Circle c = (Circle) obj;
        c.p = new Point(this.p.x, this.p.y);

        return c;
    }

    public String toString() {
        return "[p=" + p + " r=" + r + "]";
    }
}

class Point {
    int x, y;

    Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public String toString() {
        return "(" + x + " ," + y + ")";
    }
}

class ShallowDeepCopy {
    public static void main(String[] args) {
        Circle c1 = new Circle(new Point(1, 1), 2.0);
        Circle c2 = c1.shallowCopy();
        Circle c3 = c1.deepCopy();

        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);

        c1.p.x = 9;
        c1.p.y = 9;
        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);
    }
}
```


## 9.1.2 String 클래스

### 9.1.2.1 변경 불가능한 클래스
- String 클래스에는 문자열을 저장하기 위해서 문자형 배열 변수(char[]) value를 인스턴스 변수로 정의해놓고 있다.
- 한번 생성된 String 인스턴스가 갖고 있는 문자열은 읽어 올 수만 있고, 변경할 수는 없다.
- + 를 사용하여 문자열을 연결하는 것은 매 연산 시 마다 새로운 문자열을 가진 String 인스턴스가 생성되어 메모리공간을 차지하게 된다.
- 문자열간의 결합이나 추출 등 문자열을 다루는 작업이 많이 필요한 경우에는 String 클래스 대신 StringBuffer클래스를 사용하는 것이 좋다.
- String Buffer인스턴스에 저장된 문자열은 변경이 가능하다.

### 9.1.2.2 문자열의 비교
- 문자열을 만들 때는 두가지 방법이 있다.
  - 문자열 리터럴을 지정하는 방법 -> 기존에 동일한 문자열이 있다면 해당 문자열의 주소값을 할당한다.
  - String 클래스의 생성자를 사용해서 만드는 방법 -> 아예 새로운 문자열 객체를 생성한다.
  - 클래스 파일에는 소스파일에 포함된 모든 리터럴의 목록이 있다. 해당 클래스 파일이 클래스 로더에 의해 메모리에 올라갈 때, 이 리터럴의 목록에 있는 리터럴들이 JVM내에 있는 '상수 저장소(constant pool)'에 저장된다. 
```java
class StringEx1 {
    public static void main(String[] args) {
        String str1 = "abc";
        String str2 = "abc";
        System.out.println(str1 == str2);
        System.out.println(str1.equals(str2));

        String str3 = new String("abc");
        String str4 = new String("abc");
        System.out.println(str3 == str4);
        System.out.println(str3.equals(str4));
    }
}
```

### 9.1.2.3 빈 문자열
- java에서는 길이가 0인 배열이 존재할 수 있다. (c언어는 불가능)
- 그래서 String 객체의 char[] 멤버는 빈 문자형 배열로 초기화 가능.
- char 형 변수에는 바드시 하나의 문자를 지정해야한다.

### 9.1.2.4 String클래스의 생성자와 메서드
- String(String s): String 형 인자를 받는 생성자
- String(char[] arr): char[] 형 인자를 받는 생성자
- String(StringBuffer buf): StringBuffer 형 인자를 받는 생성자
- char charAt(int idx)
- int compareTo(String str)
- String concat(String str)
- boolean contains(CharSequence s)
- boolean endsWith(String suffix)
- boolean equals(Object obj)
- boolean equalsIgnoreCase(String str)
- int indexOf(int ch)
- int indexOf(int ch, int pos)
- int indexOf(String str)
- String intern(): 문자열을 상수풀(constant pool)에 등록한다. 이미 상수풀에 같은 내용의 문자열이 있을 경우 그 무자열의 주소값을 반환한다. 
- int lastIndexOf(int ch)
- int lastInfexOf(String str)
- int length()
- String replace(char old, char nw)
- String replace(CharSequence old, CharSequence nw)
- String replaceAll(String regex, String replacement)
- String[] split(String regex)
- String[] split(String regex, int limit)
- boolena startsWith(String prefix)
- String substring(int begin)
- String subgrting(int begin, int end)
- String toLowerCase()
- String toString()
- String toUpperCase()
- String trim()
- static String valueOf(boolean b)
- static String valueOf(char b)
- static String valueOf(int b)
- static String valueOf(long b)
- static String valueOf(float b)
- static String valueOf(double b)
- static String valueOf(Object b)

### 9.1.2.5 join()과 StringJoiner
```java
class StringEx4 {
    public static void main(String[] args) {
        String animals = "dog,cat,bear";
        String[] arr = animals.split(",");

        System.out.println(String.join("-", arr));

        StringJoiner sj = new StringJoiner("/", "[", "]");
        for (String s : arr)
            sj.add(s);

        System.out.println(sj.toString());
    }
}
```

### 9.1.2.6 유니코드의 보충문자
- 매개변수가 int ch인 것들은 보충 문자를 지원하는 것이고, char ch인 겻들은 보충 문자를 지원하지 않는 것이다.
- 유니코드는 원래 2byte, 즉 16 비트 문자체계인데, 이걸로 모자라서 20비트로 확장하게 되었다. 그래서 하나의 문자를 char 타입으로 다루지 못하고, int타입으로 다룰 수 밖에 없다. (char는 2byte이고, int는 4byte이기 때문)

### 9.1.2.7 문자 인코딩 변환
- getByte(String charsetName)를 사용하면, 문자열의 문자 인코딩을 다른 인코딩으로 변경할 수 있다.
```java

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
```

### 9.1.2.8 String.format()
```java
String str = String.format("%d 더하기 %d는 %d입니다.", 3, 5, 3+5);
System.out.println(str);
```

### 9.1.2.9 기본형 값을 String으로 변환
- 빈 문자열을 더하는 방ㅂ버이 간단하고 편하기 대문에 성능향상이 필요한 경우에는 vlaueOf를 사용하자

### 9.1.2.10 String을 기본형 값으로 변환
- 예전에는 parseInt와 같은 메서드를 많이 썼지만, valueOf로 통일됨. valueOf 내부적으로는 parse 함수를 호출
- 기본형과 문자열 간의 변환 정리 (프로그래밍에서 매우 중요한 변환 방법)
```java
// String -> 기본형
String String.valueOf(boolean b)
String String.valueOf(char b)
String String.valueOf(int b)
String String.valueOf(long b)
String String.valueOf(float b)
String String.valueOf(double b)

// 기본형 -> String
boolean Boolean.parseBoolean(String s)
byte Byte.parseByte(String s)
short Short.parseByte(String s)
int Integer.parseByte(String s)
long Long.parseByte(String s)
float Float.parseByte(String s)
double Double.parseByte(String s)
```

```java
class StringEx6 {
    public void main(String[] args) {
        int iVal = 100;
        String strVal = String.valueOf(iVal);

        double dVal = 200.0;
        String strVal2 = dVal + "";

        double sum = Integer.parseInt("+" + strVal) + Double.parseDouble(strVal2);

        double sum2 = Integer.valueOf(strVal) + Double.parseDouble(strVal2);

        System.out.println(sum);
        System.out.println(sum2);
    }
}
```

## 9.1.3 StringBuffer 클래스와 StringBuilder 클래스
- String클래스는 인스턴스를 생성할 때 지정된 문자열을 변경할 수 없지만 StringBuffer클래스는 변경이 가능하다.
- 내부적으로 문자열 편집을 위한 버퍼를 가지고 있으며, StringBuffer인스턴스를 생성할 때 그 크기를 지정할 수 있다.

### 9.1.3.1 StringBuffer의 생성자 
- 편집할 문자열의 길이를 고려하여 버퍼의 길이를 충분히 잡아주는 것이 좋다.
- 버퍼의 크기를 지정해주지 않으면 기본은 16개의 문자를 저장할 수 있는 크기의 버퍼를 생성한다.
- StringBuffer의 버퍼 크기가 부족하면 내부적으로 버퍼의 길이를 증가 시킨다. (길이가 더 긴 버퍼를 생성해서 기존의 문자열을 복붙한다.)
```java
public StringBuffer(int length) {
    value = new char[length]
    shared = false;
}

public StringBuffer() {
    this(16);
}

public StringBuffer(String str) {
    this(str.length() + 16);
    appned(str);
}
```

### 9.1.3.2 StringBuffer의 변경
- String과 달리 StringBuffer는 내용을 변경할 수 있다. append()의 반환값으로 StringBuffer의 멤버인 char[] 형 value(버퍼)의 참조값이 반환되기 때문에 append 연속 호출이 가능하다.
```java
StringBuffer sb = new StringBuffer("abc");
sb.append("123").append("ZZ");
```

### 9.1.3.3 StringBuffer의 비교
- StringBuffer클래스는 equals메서드를 오버라이딩하지 않아서 문자열의 값을 비교하지 않고 객체의 참조값을 비교한다.
- StringBuffer클래스의 toString은 오버라이딩되어 있어서 문자열 값을 반환한다.
- 그래서 StringBuffer에 담긴 문자열을 비교하고 싶다면, toString으로 문자열 리터럴을 반환 받아 비교해야한다.
```java
class StringBufferEx1 {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("abc");
        StringBuffer sb2 = new StringBuffer("abc");

        System.out.println(sb == sb2);
        System.out.println(sb.equals(sb2));
        System.out.println(sb.toString() == sb2.toString());
        System.out.println(sb.toString().equals(sb2.toString()));
    }
}
```

### 9.1.3.4 StringBuffer클래스의 생성자와 메서드
```java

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
```

### 9.1.3.5 String Builder란? 
- StringBuffer는 멀티쓰레드 안전하도록 동기화 되어있는데, 이게 멀티 쓰레드 문맥에서는 성능을 떨어뜨린다.
- String Buffer에서 동기화 기능을 제거한 클래스가 StringBuilder이다.


## 9.1.4 Math 클래스
- 기본적인 수학계산에 유용한 메서드로 구성되어 있다.
- Math클래스의 생성자는 private이어서 다른 클래스가 Math 클래스를 생성할 수없다. 멤버 변수가 없고, 모든 메서드가 static이기 때문에 인스턴스를 생성할 필요가 없기 때문

### 9.1.4.1 올림, 버림, 반올림
```java
import static java.lang.Math.*;

class MathEx1 {
    public static void main(String[] args) {
        double val = 90.7552;
        System.out.println(val);

        val *= 100;
        System.out.println(val / 100);
        System.out.println(val / 100.0);
        System.out.println(ceil(1.5));
        System.out.println(floor(1.5));
        System.out.println(round(1.5));
        System.out.println(rint(1.5));
        System.out.println(ceil(-1.5));
        System.out.println(floor(-1.5));
        System.out.println(round(-1.5));
        System.out.println(rint(-1.5));
    }
}
```

### 9.1.4.2 예외를 발생시키는 메서드
- ~Exact 형태의 메서드가 있는데, 이런 메서드는 정수 간의 연산에서 발생할 수 있는 오버 플로우를 감지하기 위한 것이다.
```java
import static java.lang.Math.*;

class MathEx2 {
    public static void main(String[] args) {
        int i = Integer.MIN_VALUE;

        System.out.println(i);
        System.out.println(-i);
        
        // -a = ~a+1 임을 활용한 정수 연산으로 인한 오버플로우 예시
        try {
            System.out.println(negateExact(10));
            System.out.println(negateExact(-10));
            System.out.println(negateExact(i));
        } catch (ArithmeticException e) {
            System.out.println(negateExact((long) i));
        }

    }
}
```

### 9.1.4.3 삼각함수와 지수, 로그
```java
class MathEx3 {
    public static void main(String[] args) {
        int x1 = 1;
        int y1 = 1;
        int x2 = 2;
        int y2 = 2;

        double a = sqrt(pow(x2 - x1, 2) + pow(y2 - y1, 2));
        double b = a * sin(PI / 4);
        double c = a * cos(PI / 4);
        double d = a * cos(toRadians(PI / 4));

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
    }
}
```

### 9.1.4.4 Strict Math 클래스
- Math 클래스는 OS의 메서드를 호출해서 연산을 수행한다.
- Strict Math는 OS의 메서드 대신 직접 작성한 메서드를 호출해서 연산을 수행한다. -> 이로서 성능은 좀 떨어지지만, OS 별로 연산 결과가 달라지는 문제를 해결한다.

### 9.1.4.5 Math 클래스의 메서드
- abs
- ceil
- floor
- max
- min
- random
- rint
- round

### 9.1.5 래퍼 클래스
- 객체가 아닌 8개의 기본형이 있기 때문에 자바는 완전한 객체지향언어가 아니다. 
- 하지만 8개의 기본형을 객체로 사용해야할 경우를 대비하여 wrapper 클래스가 있다.
- warpper 클래스는 각 기본형 형을 객체로 표현한 것이다. wrapper 클래스는 멤버변수로 자신이 상징하는 기본형인 변수를 value를 하나씩 갖고 있다. 
```java
// wrapper 클래스 정의 예시
public final class Integer extends Number implements Comparable {
    //...
    private int value;
}
```
```java
// wrapper 클래스 생성자
class WrapperEx1 {
    public static void main(String[] args) {
        Integer i = Integer.valueOf(100);
        Integer i2 = Integer.valueOf(100);

        System.out.println(i == i2); // false
        System.out.println(i.equals(i2)); // true (모든 Wrapper 클래스의 equals는 값을 비교하도록 오버라이딩되어 있음)
        System.out.println(i.compareTo(i2)); // 0  Wrapper 클래스 끼리 부등호로 비교 불가
        System.out.println(i.toString() + " " + i2.toString());

        System.out.println(Integer.MAX_VALUE); // (2^32)/2-1 = 2147483647
        System.out.println(Integer.MIN_VALUE); // -(2^32)/2 = -2147483648
        System.out.println(Integer.SIZE); // 32(bit)
        System.out.println(Integer.BYTES); // 4(byte)
        System.out.println(Integer.TYPE); // int
    }
}
```

#### 9.1.5.1 Number 클래스
- Object 클래스
  - Boolean 클래스
  - Character 클래스
  - Number 클래스
    - Byte 클래스
    - Short 클래스
    - Integer 클래스
    - Long 클래스
    - Float 클래스
    - Double 클래스
    - BigInteger 클래스: long 보다 큰 정수를 담을 수 있는 형
    - BigDecimal 클래스: double 보다 큰 소수를 담을 수 있는 형
```java
public abstract class Number implements java.io.Serializable {
    pulbic abstract int intValue();
    pulbic abstract long longValue();
    pulbic abstract float floatValue();
    pulbic abstract double doubleValue();
    public byte byteValue() {
        return (byte)intValue();
    }
    public short shortValue() {
        return (short)intValue();
    }
}
```

#### 9.1.5.2 문자열을 숫자로 나열하기
- 래퍼클래스.parse(String s)는 기본형 값을 반환하고, 래퍼클래스.vlaueOf(String s)는 래퍼클래스형 값을 반환한다.
- 오토언박싱 덕분에, parse와 valueOf의 문법적 차이가 줄어들었지만, parse가 미세하게 더 성능이 좋다. 형변환 안해도 되서
```java
class WrapperEx2 {
    public static void main(String[] args) {
        System.out.println(Integer.valueOf(100));
        System.out.println(Integer.parseInt("100"));
        System.out.println(Integer.valueOf(100));

        System.out.println(Integer.parseInt("100", 2));
        System.out.println(Integer.parseInt("100", 8));
        System.out.println(Integer.parseInt("100", 16));
        System.out.println(Integer.parseInt("FF", 16));

        System.out.println(Integer.valueOf("100", 2));
        System.out.println(Integer.valueOf("100", 8));
        System.out.println(Integer.valueOf("100", 16));
        System.out.println(Integer.valueOf("FF", 16));
    }
}
```

#### 9.1.5.3 오토박싱 & 언박싱
- 기본형 -> 래퍼 클래스 = 오토박싱
- 래퍼 클래스 ->  기본형 = 언박싱
```java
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
        long l6 = intg ^ lng; // 주의! 지수연산 아님 XOR연산임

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
```

## 9.2 유용한 클래스

### 9.2.1 java.util.Objects클래스
- 모든 메서드가 static인 클래스
- 객체의 비교와 널 체크에 유용하다.
```java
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
```

### 9.2.2 java.util.Random클래스
- Math.random() 메서드도 내부적으로는 Random클래스를 호출한다.

#### 9.2.2.1 Random클래스
- Random 클래스의 기본 생성자는 시드 값으로 현재 시간이 밀리초 단위로 들어간다.'
```java
public Random() {
    this(System.currentTimeMilllis());
}
```
- Random 클래스의 대표 메서드들
```java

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
        printRandFloat(rand1, 5, 100.0f);
        printRandDouble(rand1, 5);
        printRandBoolean(rand1, 5);
        printRandGaussian(rand1, 5);
        printRandBytes(rand1, 5);

        // 시드 변경
        System.out.println("\nsetSeed test -------");
        System.out.println("seed: 1");
        printRandInt(rand1, 5, 100);
        System.out.println("seed: 2");
        rand1.setSeed(2);
        printRandInt(rand1, 5, 100);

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
            System.out.println(rand.nextFloat());
        }
    }

    private static void printRandFloat(Random rand, int count, float bound) {
        System.out.println("randFloat with bound" + rand.toString());
        for (int i = 1; i < count + 1; i++) {
            System.out.println(rand.nextFloat(bound));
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
            System.out.println(Arrays.toString(byteArr));
        }
    }
}
```

```java

class RandomEx2 {
    public static void main(String[] args) {
        int[] arr1 = fillRand(new int[5], 1, 10);
        int[] arr2 = fillRand(new int[5], new int[] { 2, 3, 4 });
        System.out.println(Arrays.toString(arr1));
        System.out.println(Arrays.toString(arr2));
    }

    public static int[] fillRand(int[] arr, int from, int to) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] = getRand(from, to);
        }
        return arr;
    }

    public static int[] fillRand(int[] arr, int[] data) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] = data[getRand(0, data.length - 1)];
        }
        return arr;
    }

    public static int getRand(int from, int to) {
        return (int) (Math.random() * (Math.abs(to - from) + 1)) + Math.min(from, to);
    }
}
```

## 9.2.3 정규식(Regular Expression) - java.util.regex 패키지
- 정규식: 텍스트 데이터 중에서 원하는 조건(패턴)과 일치하는 문자열을 찾아 내기 위해 사용하는 것으로 미리 정의된 기호와 문자를 이용해서 작성한 문자열을 말한다.
- 정규식을 정의하고 데이터를 비교하는 과정
```java
// 1) Pattern 인스턴스 생성
Pattern p = Pattern.compile("c[a-z]*");

// 2) Matcher 인스턴스 생성
Matcher m = p.matcher(data[i]);

// 3) 결과 확인
if(m.matches()) {}
```
- 대표 메서드: match, find, appendReplacement
```java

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
        m3.appendTail(sb); // 치환된 이후의 부분을 sb에 덧붙인다.
        System.out.println(sb);
    }

}
```

### 9.2.4 java.util.Scanner클래스
- Scanner는 화면, 파일, 문자열과 같은 입력소스로부터 문자데이터를 읽어오는데 도움을 준다
- JDK1.5 부터 추가되었다.
- Scanner 기능의 변천사
```java
// JDK1.5 이전 
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
String input = br.readLine();

// JDK1.5이후(java.util.Scanner)
Scanner s = new Scanner(System.in);
String input = s.nextLine();

// JDK1.6 이후(java.io.console) - 이클립스에서 동작하지 않음
Console console = System.console();
String input = console.readLine();
```
- 사용예1
```java
public class Test {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String[] argArr = null;

        while (true) {
            String prompt = ">>";
            System.out.print(prompt);

            String input = s.nextLine();

            input = input.trim();
            argArr = input.split(" ");

            String command = argArr[0].trim();

            if ("".equals(command))
                continue;

            command = command.toLowerCase();

            if (command.equals("q")) {
                System.exit(0);
            } else {
                for (int i = 0; i < argArr.length; i++) {
                    System.out.println(argArr[i]);
                }
            }
        }
    }
}
```
- 사용예2
```java
public class ScannerEx3 {
    public static void main(String[] args) throws Exception {
        Scanner s = new Scanner(new File("/Users/myoungjikim/dev/standardOfJava/javabasic/chapter09/temp.txt"));

        while (s.hasNextLine()) {
            int sum = 0;
            String line = s.nextLine();
            Scanner s2 = new Scanner(line).useDelimiter(",");

            while (s2.hasNextLine()) {
                sum += s2.nextInt();
            }

            System.out.println(line + "/ sum:" + sum);
        }
    }
}
```

### 9.2.5 java.util.StringTokenizer 클래스
- 긴 문자열을 지정된 구분자를 기준으로 토큰이라는 여러 개의 문자열로 잘라내는 데 사용되는 클래스

#### 9.2.5.1 StringTokenizer의 생성자와 메서드
```java
public class StringTokenizerEx1 {
    public static void main(String[] args) {
        String str1 = "100|101|102,200|201|202,300|301|302";
        StringTokenizer st = new StringTokenizer(str1, ",");
        while (st.hasMoreTokens()) {
            String t1 = st.nextToken();
            System.out.println(t1);
            StringTokenizer st3 = new StringTokenizer(t1, "|");
            while(st3.hasMoreTokens()) {
                System.out.println(st3.nextToken());
            }
        }
        StringTokenizer st2 = new StringTokenizer(str1, ",", true);
        while (st2.hasMoreTokens()) {
            System.out.println(st2.nextToken());
        }
    }
}
```

- StringTokenizer 예시
```java

public class StringTokenizerEx4 {
    public static void main(String[] args) {
        String input = "삼십만삼천백십오";
        System.out.println(input);
        System.out.println(hangulToNum(input));
    }

    private static long hangulToNum(String input) {
        long result = 0;
        long tmpResult = 0;
        long num = 0;

        final String NUMBER = "영일이삼사오육칠팔구";
        final String UNIT = "십백천만억조";
        final long[] UNIT_NUM = { 10, 100, 1000, 10000, (long) 1e8, (long) 1e12 };

        StringTokenizer st = new StringTokenizer(input, UNIT, true);

        while (st.hasMoreTokens()) {
            String token = st.nextToken();
            int check = NUMBER.indexOf(token);
            if (check == -1) {
                if ("만억조".indexOf(token) == -1) {
                    tmpResult += (num != 0 ? num : 1) * UNIT_NUM[UNIT.indexOf(token)];
                } else {
                    tmpResult += num;
                    result += (tmpResult != 0 ? tmpResult : 1) * UNIT_NUM[UNIT.indexOf(token)];
                    tmpResult = 0;
                }
                num = 0;
            } else {
                num = check;
            }
        }

        return result + tmpResult + num;
    }

}
```
- String.split 과 StringTokenizer의 차이
  - 빈문자열을 토큰으로 보는가? split은 yes, StringTokenizer는 no
  - split은 테이터를 토큰으로 잘라낸 결과를 배열에 담아서 반환하기 대문에 성능이 다소 떨어진다.

- 메리 크리스마스! ><
- 아아 하기 싫음
- 하기 싫음 22 - 회사 일 너무 힘들었으
- 회사 프로젝트 오픈 직전.. 내일 일찍 가야하므로 일찍 자겠음
- 오늘도 힘들었다.. 공부할 힘이 없음
- 2026 한 해도 고생했다! 오늘은 Chapter03 실수 형변환 파트 쪼금 다시 읽어봄!


## 9.2.6 java.math.BigInteger클래스
- BigInterger클래스는 long(10지수 19자리) 보다 더 큰 정수를 표현해야할 때 사용하는 클래스이다.

### 9.2.6.1 BigInteger의 생성
- 문자열로 숫자를 표현하여 생성자의 파라미터로 전달한다 .
```java
BigInteger val;
val = new BigInteger("1234512345123451234512345");
val = new BigInteger("FFFF", 16);
val = new BigInteger.valueOf(1234567890L);
```

### 9.2.6.2 다른 타입으로의 변환
- 문자열로 변환하고자 할때: toString();
- byte로 변환하고자 할때: toByteArray();
- 특정 형 으로 변환하고자 할때: 형이름Value();
- 특정 형 으로 변환하는데 사이즈가 넘칠 때 에러가 발생하도록 하고 싶다면: 형이름ValueExact();
```java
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
```

### 9.2.6.3 BigInteger의 연산
- BigInteger 클래스에 사용할 수 있는 연산용 메서드가 정의되어 있다.
- 비트 연산 메서드도 있다.
- BigInteger는 사이즈가 크기 때문에 수학적 연산을 하기보다 비트연산을 하는 편이 효율적이다.
- BigInteger는 불변 타입이므로, 반환형이 BigInteger일 경우 새로운 인스턴스가 생성되어 반환된다.
```java
BigInteger bi = new BigInteger("4");

// 수학 연산을 사용한 짝수 판별
if(bi.remainder(new BigInteger("2")).equals(BigInteger.ZERO)){
    //....
}
// 비트 연산을 사용한 짝수 판별
if(bi.testBit(0)){
    //....
}
```
- BigInteger 사용 예
```java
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
```

### 9.2.7 java.math.BigDecimal클래스
- 정밀도 13자리인 double 보다 큰 정밀도가 필요할 때 BigDecimal 클래스를 사용한다.
- BigDecimal 클래스는 실수는 정수 * 10^-스케일 형태로 저장한다.
- BigDecimal 클래스 멤버로 정수저장하는 intVal 과 스케일을 저장하는 scale이 있다.

#### 9.2.7.1 BigDecimal의 생성
- 문자열로 숫자를 표현하여 BigDecimal클래스의 파라미터로 전달한다.
- 리터럴을 파라미터로 전달할 수 있지만 글쎄 표현 가능할까? 
- 주의 double 타입을 BigDecimal 생성자의 파라미터로 전달할 경우 오차가 발생할 수 있다.
```java
BigDecimal val;
val = new BigDecimal("123.4567890");
val = new BigDecimal(123.4567890d);
val = BigDecimal.valueOf(123.456);
``` 

#### 9.2.7.2 다른 타입으로의 변환
- BigInteger와 똑같음
- 근데 toString 말고 toPlainString도 있음. 이건 부동소수점 형식의 실수로 변환되는 것을 막는다. 다 무조건 x.xxxxx 이렇게 나옴.

#### 9.2.7.3 BigDecimal의 연산
- BigDeciaml에 수학적 연산을 위한 메서드가 구현되어 있음.
- 연산 결과에 따라 정수, 지수, 정밀도가 달라짐. 두 피연산자의 정밀도가 다를 경우 +, - 연산에서는 더 큰 정밀도를 따라간다. *, / 연산에서는 두 스케일을 *에서는 더하고, /에서는 뺀다

#### 9.2.7.4 반올림 모드 - divide()와 setScale()
- BigDecimal의 divide 메서드는 파라미터로 피연산자 뿐만아니라 "반올림모드상수(roundingMode)" 와 "몇 번째 자리에서 반올림할 것인지(scale)"를 지정할 수 있다.
- 반올림 모드 종류: 
  - CELING / FLOOR
  - HALF_UP (5 이상일 때 올림)
  - HALF_DOWN (6 이상일 때 올림)
  - UP (양수면 올림)
  - DOWN (음수면 올림)
  - HALF_EVEN (짝수면 올림)
  - UNNECESSARY (딱떨어지지 않으면 예외 발생)
- divide의 scale VS MathContext의 scale
  - divide의 scale은 소수 점 이하의 자리수를 의미
  - MathContext에서 scale은 precision이 정수와 소수점 이하를 모두 포함한 자리수를 의미
  - 예시 코드
```java
BigDecimal bd1 = new BigDecimal("123.456");
BigDecimal bd2 = new BigDecimal("1.0");

System.out.println(bd1.divide(bd2, 2, HALF_UP)); // 123.46
System.out.println(bd1.divide(bd2, new MathContext(2, HALF_UP))); //1.2E+2 (정밀도가 2여서 12346중에 12 까지밖에 수용을 못하고 12 * 0.001 하여 1.2E+2가 나옴)
```
- setScale로 몇 번째 자리에서 반올림할 것인지 정할 수 있음
```java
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
```