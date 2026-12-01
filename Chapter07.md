# 7.객체지향 프로그래밍 2

## 7.1 상속
### 7.1.1 상속의 정의와 장점
- 상속의 정의: 기존의 클래스를 재사용하여 새로운 클래스를 작성하는 것
- 상속의 장점: 코드의 재사용성을 높이고, 코드의 중복을 제거하여 프로그램의 생산성과 유지보수에 크게 기여한다.
```java
class Child extends Parent {}
```
- 생성자와 초기화 블록은 상속되지 않고, 멤버만 상속된다.
- 자손 클래스의 멤버 개수는 조상 클래스보다 항상 같거나 많다.

### 7.1.2 클래스간의 관계 - 포함관계
- 한 클래스의 멤버변수로 다른 클래스 타입의 참조변수를 선언하는 것

### 7.1.3 클래스간의 관계 결정하기
- 상속관계: ~은 ~이다. (예: Circle는 Shape이다.)
- 포함관계: ~은 ~를 가진다. (예: Circle는 Point를 가진다.)

### 7.1.4 단일 상속(single inheritance)
- C++에서는 여러 조상 클래스로부터 상속 받는 것이 가능한 다중 상속을 허용하지만, 자바에서는 단일 상속만을 허용한다.

### 7.1.5 Object클래스
- 모든 클래스는 Object 클래스를 상속 받는다.

## 7.2 오버라이딩
### 7.2.1 오버라이딩이란? 
- 조상으로 부터 상속 받은 메서드를 재정의하는 것

### 7.2.2 오버라이딩의 조건
- 조상이 내려준 메서드와 이름, 매개변수, 반환 타입이 같아야함 (즉 메서드 선언부가 서로 일치해야 함)
- 접근제어자는 조상클래스의 메서드 보다 좊은 범위로 변경할 수 없다.
- 예외는 조상 클래스의 메서드보다 많이 선언할 수 없다.
- 인스턴스메서드를 static메서드로 또는 그 반대로 변경할 수 없다.

### 7.2.3 오버로딩 VS 오버라이딩
- 오버로딩: 같은 클래스내의 동명 함수들을 정의하는 것 
- 오버라이딩: 부모로부터 상속 받은 메서드를 재정의하는 것

### 7.2.4 super
- super는 자손 클래스에서 조상 클래스로부터 상속받은 멤버를 참조하는데 사용되는 참조변수이다.
- 조상클래스에 선언된 멤버변수와 같은 이름의 멤버변수를 자손 클래스에서 중복해서 정의하는 것이 가능하며 참조변수 super를 이용해서 서로 구별할 수 있다. 
```java
class Test {
    public static void main(String[] args) {
        Child c = new Child();
        c.method();
    }
}

class Parent {
    int x = 200;

    public void method() {
        System.out.println(x);
    }
}

class Child extends Parent {
    int x = 10;

    public void method() {
        System.out.println(this.x);
        System.out.println(super.x);
        super.method();
    }
}
```
- 변수만이 아니라 메서드 역시 super를 써서 호출할 수 있다.

### 7.2.5 super - 조상클래스의 생성자
- Object클래스를 제외한 모든 클래스의 생성자 첫 줄에 생성자 this() 또는 super()를 호출해야한다. 그렇지 않으면 컴파일러가 자동으로 super()를 생성자의 첫줄에 삽입한다.
- 조상 클래스의 멤버변수는 조상의 생성자에 의해 초기화되도록 해야하는 것
- 인스턴스를 생성하면 자식 클래스에서 부모클래스 방향으로 거슬러 올라가면서 모든 조상 클래스의 생성자가 순서대로 호출된다. 아래 코드의 경우 Point3D -> Point -> Object 순으로 생성자가 호출된다.
```java
class Test {
    public static void main(String[] args) {
        Point3D p3 = new Point3D();
        System.out.printf("x: %d, y: %d, z: %d ", p3.x, p3.y, p3.z);
    }
}

class Point {
    int x = 10;
    int y = 20;

    Point(int x, int y) {
        // super() 가 생략되어있다. 여기서 super는 Object 클래스이다.
        this.x = x;
        this.y = y;
    }
}

class Point3D extends Point {
    int z = 30;

    Point3D() {
        this(100, 200, 300);
    }

    Point3D(int x, int y, int z) {
        super(x, y);
        this.z = z;
    }
}

```

## 7.3 package와 import
### 7.3.1 패키지
- 패키지란, 클래스의 묶음이다.
- 클래스가 물리적으로 하나의 클래스파일(.class)과 같이 패키지는 물리적으로 하나의 디렉토리이다.
- 하나의 소스파일에는 첫 번째 문장으로 단 한번의 패키지 선언만을 허용한다.
- 모든 클래스는 반드시 하나의 패키지에 속해야한다.
- 패키지는 점(.)을 구분자로 하여 계층 구조로 구성할 수 있다.
### 7.3.2 패키지 선언
- 클래스명과 구분을 위해 소문자로 명명 하는 것이 원칙이다.
- 자바에서는 패키지가 없을 경우 기본 패키지인 'unnamed package'에 포함된다.
```java
package 패키지명;
```
- 패키지 단위로 컴파일 하기
```bash
# javac -d [패키지루트dir] [소스위치]
javac -d . javabasic/chapter07/packageandimport/Test.java

# 실행시에는 패키지 경로를 붙여서 호출
java javabasic.chapter07.packageandimport.Test 

# 필요시, 생성한 패키지의 경로를 classpath로 추가하여 
# 어디서든 컴파일된 소스를 실행할 수있게 한다.
#
# 1) 실행할 때마다 지정
java -cp ~/dev/standardOfJava javabasic.chapter07.packageandimport.Test
#
# 2) ~/.zshrc 아래에 추가
export CLASSPATH=.:$HOME/dev/standardOfJava
```

### 7.3.3 import문
- 소스코드를 작성할 때 다른 패키지의 클래스를 사용하려면 패키지명이 포함된 클래스 이름을 사용해야 한다.
- import문으로 사용하고자 하는 클래스의 패키지를 미리 명시해주면 소스코드에 사용되는 클래스이름에서 패키지명은 생략할 수 있다.
- 컴파일 시에 컴파일러는 import문을 통해 소스파일에 사용된 클래스들의 패키지를 알아 낸 다음, 모든 클래스이름 앞에 패키지명을 붙여 준다.

### 7.3.4 import문의 선언
- 일반적인 소스파일(*.java)의 구성
  - 1) package 문
  - 2) import 문
  - 3) 클래스 선언
- 한 패키지에서 여러 클래스를 사용하는 경우 "패키지명.*" 과 같이 사용할 수 있으나, '*'를 사용하는 것이 하위 패키지의 클래스까지 포함하는 것은 아니므로 주의해야한다. 예를 들어 아래와 같다.
```java
import java.util.*
import java.text.*
import java.* //이 문장이 위의 두 문장을 대체할 수 없다.
```
- java.lang은 매우 빈번히 사용되는 중요한 클래스들이 속한 패키지이기 때문에 따로 import 문으로 지정하지 않아도 된다. - 소스 파일에 묵시적으로 import java.lang을 한다.

### 7.3.5 static import
- import 문을 사용하면 클래스의 패키지명을 생략할 수 있는 것과 같이 static import문을 사용하면 static멤버를 호출할 때 클래스 이름을 생략할 수 있다.
```java
import static java.lang.System.out;
import static java.lang.Math.*; 

class StaticImportEx1 {
    public static void main(String[] args) {
        // System.out.println(Math.random());
        out.println(random());

        // System.out.println("Math.PI :"+Math.PI)
        out.println("Math.PI :"+PI);
    }
}
```


## 7.4 제어자
### 7.4.1 제어자란? 
- 제어자는 클래스, 변수 또는 메서드의 선언부에 함께 사용되어 부가적인 의미를 부여한다.
- 제어자의 종류
  - 접근 제어자: public, protected, default, private
  - 그 외: static, final, abstract, native, transientm synchronized, volatile, strictfp

### 7.4.2 static - 클래스의, 공통적인
- static이 사용될 수 있는 곳: 멤버변수, 메서드, 초기화 블럭
- static 멤버변수
  - 모든 인스턴스에 공통적으로 사용되는 클래스변수.
  - 인스턴스를 생성하지 않아도 사용가능.
  - 클래스가 메모리에 로드 될 때 생성된다.
- static 메서드
  - 인스턴스를 생성하지 않아도 호출가능. static 메서드 내에서는 인스턴스 멤버들을 사용할 수 없다.

### 7.4.3 final - 마지막의 변경될 수 없는
- final 사용될 수 있는 곳: 클래스, 메서드, 멤버변수, 지역변수
- final 클래스
  - 상속으로 확장할 수 없는 클래스
  - 주로 생성자가 private
- final 메서드
  - 오버라이딩 할 수없는 메서드
- final 멤버변수, 지역변수
  - 재할당 할 수 없는 상수 변수
- 생성자를 이용한 final멤버 변수의 초기화
  - final 변수를 생성자 맥락에서 초기화함으로써, 각각의 인스턴스가 서로 다른 final 변수를 생성할 수 있게 하는 구조
```java
class Card {
    final int NUMBER;
    final String KIND;
    static int width = 100;
    static int height = 250;

    Card(String kind, int num) {
        KIND = kind;
        NUMBER = num;
    }

    Card() {
        this("HEART", 1);
    }

    public String toString() {
        return KIND + " " + NUMBER;
    }
}

class FinalCardTest {
    public static void main(String[] args) {
        Card c = new Card("HEART", 10);
        // c.NUMBER = 5; //에러
        System.out.println(c.KIND);
        System.out.println(c.NUMBER);
        System.out.println(c.toString());
    }
}
```
### 7.4.4 abstract - 추상의 미완성의
- abstract가 사용될 수 있는 곳: 클래스, 메서드
- abstract 클래스: 추상 메서드를 갖는 클래스
- abstract 메서드: 선언만 되고, 구현부는 작성하지 않은 추상 메서드
- abstract 클래스를 상속 받아서, 일부의 원하는 메서드만 오버라이딩해도 된다는 장점이 있다. 만약 이 클래스가 없다면 아무런 내용도 없는 메서드를 잔뜩 오버랑딩해야한다. 

### 7.4.5 접근 제어자(access modifier)
- 접근 제어자가 사용될 수 있는 곳 - 클래스, 멤버변수, 메서드, 생성자
- 접근 제어자 종류

| 제어자 | 같은클래스 | 같은패키지 | 자손클래스 | 전체 |
| :--- | :--- | :--- | :--- | :--- |
| public    | o | o | o | o |
| protected | o | o | o | x |
| default   | o | o | x | x |
| private   | o | x | x | x |

- 접근 제어가를 이용한 캡슐화
  - 외부로부터 데이터를 보호
  - 외부에는 불필요한, 내부적으로만 사용되는 부분을 감추기 위함

- 생성자와 접근 제어자
  - 보통 클래스의 접근 제어자와 생성자의 접근제어자는 동일하나, 다르게 정의할 수도 있다.
  - 생성자의 접근 제어자를 private으로 지정하면, 이 클래스를 외부에서 생성해서 사용할 수 없다. 하지만 클래스 내부적으로 생성한 인스턴스를 반환하는 public static 메서드를 정의해주면 이 경우에도 클래스를 외부에서 사용할 수 있게 된다. 아래는 그 예시이다.
```java
final class Singleton {
    private static Singleton s = new Singleton();

    private Singleton() {
        // ...
    }

    public static Singleton getInstance() {
        if (s == null)
            s = new Singleton();

        return s;
    }
}
```

### 7.4.6 제어자(modifier)의 조합

| 대상 | 사용가능한 제어자 |
|:---|:---|
| 클래스  | public, default, final, abstract |
| 메서드  | 모든접근제어자, static, final, abstract|
| 멤버변수 | 모든접근제어자, static, final |
| 지역변수 | final |

- 제어자를 조합해서 사용할 때 주의 사항
  - 메서드에 static, abstract 동시 사용 불가
    - static은 몸통이 있는 메서드만 사용가능
  - 클래스에 final, abstract 동시 사용 불가
    - final은 확장 불가를 의미하고, abstarct는 확장 필수를 의미하므로 의미 충돌
  - abstract 메서드의 접근제어가가 private일 수 없다.
    - abstract는 자손에게 상속 되어 구현되야하기 때문
  - 메서드에 private과 final을 같이 사용할 필요는 없다.
    - 접근 제어자가 final인 메서드는 오버라이딩할 수 없기 때문

## 7.5 다형성

### 7.5.1 다형성이란? 
- 조상클래스 타입의 참조변수로 자손클래스의 인스턴스를 참조할 수 있도록 한것

### 7.5.2 참조변수의 형변환
- 자식클래스 -> 부모클래스 형변환 명시 필요. 반대는 불필요
- 형변환은 참조변수의 타입을 변환하는 것이지 인스턴스를 변화하는 것은 아니기 때문에 참조변수의 형변환은 인스턴스에 아무런 영향을 미치지 않는다. 단지 참조변수의 형변환을 통해서, 참조하고 있는 인스턴스에서 사용할 수 있는 멤버의 범위(개수)를 조절하는 것뿐이다.
- 자식클래스의 인스턴스를 조상클래스 참조변수에 담을 수 있지만, 반대는 불가능


### 7.5.3 instanceof 연산자
- 어떤 타입에 대한 instanceof 연산의 결과가 true라는 것은 검사한 타입으로 형변환이 가능하다는 것을 의미한다.

### 7.5.4 참조변수와 인스턴스의 연결
- 부모의 멤버 변수를 재정의한 인스턴스의 경우 해당 변수는 인스턴스를 참조하는 참조 변수의 형태에 따라 값이 달라진다. 부모 클래스 형의 참조 변수에 의해 인스턴스 참조될 경우 부모 변수를 가져온다.
- 부모의 메서드를 오버라이딩한 인스턴스의 경우 해당 메서드는 인스턴스를 참조하는 참조 변수의 형태에 상관없이 항상 오버라이딩된 메서드를 가져온다.
- 참조변수의 타입에 따라 결과가 달라지는 경우는 조상 클래스의 멤버변수와 같은 이름의 멤버변수를 자손 클래스에 중복해서 정의한 경우뿐이다.

### 7.5.5 매개변수의 다형성
### 7.5.6 여러 종류의 객체를 배열로 다루기
```java

class Product {
    int price;
    int bonusPoint;

    Product(int price) {
        this.price = price;
        this.bonusPoint = (int) (price / 10.0);
    }

    Product() {
        price = 0;
        bonusPoint = 0;
    }
}

class Tv extends Product {
    Tv() {
        super(100);
    }

    public String toString() {
        return "Tv";
    }
}

class Computer extends Product {
    Computer() {
        super(200);
    }

    public String toString() {
        return "Computer";
    }
}

class Audio extends Product {
    Audio() {
        super(50);
    }

    public String toString() {
        return "Audio";
    }
}

class Buyer {
    int money = 1000;
    int bonusPoint = 0;
    Vector item = new Vector(); // 내부적으로 Object 배열을 갖는다.

    void buy(Product p) {
        if (money < p.price) {
            System.out.println("short of money..");
            return;
        }

        money -= p.price;
        bonusPoint += p.bonusPoint;
        item.add(p);
        System.out.println("you've purchased: " + p);
    }

    void refund(Product p) {
        if (item.remove(p)) {
            money += p.price;
            bonusPoint -= p.bonusPoint;
            System.out.println("you've refunded: " + p);
        } else {
            System.out.println("you haven't prurchased : " + p);
        }
    }

    void summary() {
        int sum = 0;
        String itemList = "";

        if (item.isEmpty()) {
            System.out.println("nothing purchased");
            return;
        }

        for (int i = 0; i < item.size(); i++) {
            Product p = (Product) item.get(i);
            sum += p.price;
            itemList += (i == 0) ? "" + p : ", " + p;
        }
        System.out.println("spending total: " + sum);
        System.out.println("Purchased List: " + itemList);
    }
}

class PolyArgumentTest3 {
    public static void main(String[] args) {
        Buyer b = new Buyer();
        Tv tv = new Tv();
        Computer computer = new Computer();
        Audio audio = new Audio();

        b.buy(tv);
        b.buy(computer);
        b.buy(audio);
        b.refund(tv);
        b.summary();
    }
}
```

## 7.6 추상클래스

### 7.6.1 추상클래스 란? 
- 추상클래스는 추상메서드를 포함하는 클래스로, 자식에 상속되어 추상메서드가 오버라이딩되어야만 완성될 수 있는 클래스이다.

### 7.6.2 추상메서드 란?
- 함수의 본문이 정의가 안되어 있는, 함수 선언부만있는 메서드이다.

### 7.6.3 추상클래스의 작성
- 추상화: 클래스간의 공통점을 찾아내서 공통의 조상을 만드는 작업
- 구체화: 상속을 통해 클래스를 구현, 확장하는 작업
- 추상메서드가 필요한 이유는, 자손에게 오버라이딩을 강요하여 자손의 형태가 공통을 따르게하기 위함이다.

```java
abstract class Unit {
    int x, y;
    abstract void move(int x, int y);
    void stop() {};
}

class Marine extends Unit {
    void move(int x, int y) {/*...*/};
    void stimPack() {/*...*/};
}

class Tank extends Unit {
    void move(int x, int y) {/*...*/};
    void changeMode() {/*...*/};
}

class Dropship extends Unit {
    void move(int x, int y) {/*...*/};
    void load() {/*...*/};
    void unload() {/*...*/};
}
```

## 7.7 인터페이스

### 7.7.1 인터페이스 란? 
- 오직 추상 메서드와 상수만을 멤버로 가질 수 있는 클래스

### 7.7.2 인터페이스의 작성
- 모든 멤버변수는 public static final이어야 하며, 이를 생략할 수 있다.
- 모든 메서드는 public abstract이어야 하며, 이를 생략할 수 있다. (단 static 메서드와 디폴트 메서드는 예외(JDK1.8부터))

### 7.7.3 인터페이스의 상속
- 인터페이스는 인터페이스만 상속 받을 수 있다. 다중상속이 가능하다.

### 7.7.4 인터페이스의 구현
```java
class 클래스이름 implements 인터페이스이름 {
    // 인터페이스에 정의된 추상메서드를 구현
}
```
```java
class FigherTest {
    public static void main(String[] args) {
        Fighter f = new Fighter();

        if (f instanceof Unit)
            System.out.println("f는 Unit 클래스의 자손입니다.");
        if (f instanceof Fightable)
            System.out.println("f는 Fightable 인터페이스를 구현했습니다.");
        if (f instanceof Movable)
            System.out.println("f는 Movable 인터페이스를 구현했습니다.");
        if (f instanceof Attackable)
            System.out.println("f는 Attackable 인터페이스를 구현했습니다.");
        if (f instanceof Object)
            System.out.println("f는 Object 클래스의 자손입니다.");

    }
}

class Fighter extends Unit implements Fightable {
    public void move(int x, int y) {
    };

    public void attack(Unit u) {
    };
}

class Unit {
    int currentHP;
    int x;
    int y;
}

interface Fightable extends Movable, Attackable {
}

interface Movable {
    void move(int x, int y);
}

interface Attackable {
    void attack(Unit u);
}
```

### 7.7.5 인터페이스를 이용한 다중 상속
- 인터페이스 다중 상속 할 수 있으나, 그냥 단일 상속하고 추가적으로 필요한건 멤버로 가져다 쓰렴
- 인터페이스는 다중 상속을 위한게 아님 ㅇㅇ

### 7.7.6 인터페이스를 이용한 다형성
- 인터페이스도 타입으로 볼 수 있다. 인터페이스를 구현한 자식 클래스를 인터페이스 형 변수에 담을 수 있다.
```java
interface Parseable {
    public abstract void parse(String fileName);
}

class ParserManager {
    public static Parseable getParser(String type) {
        if (type.equals("XML")) {
            return new XMLParser();
        } else {
            return new HTMLParser();
        }
    }
}

class XMLParser implements Parseable {
    public void parse(String fileName) {
        System.out.println(fileName + " - XML parsing completed");
    };
}

class HTMLParser implements Parseable {
    public void parse(String fileName) {
        System.out.println(fileName + " - HTML parsing completed");
    };
}

class ParserTest {
    public static void main(String[] args) {
        Parseable parser = ParserManager.getParser("XML");
        parser.parse("document.xml");
        parser = ParserManager.getParser("HTML");
        parser.parse("document2.html");
    }
}
```

### 7.7.7 인터페이스의 장점
- 개발시간 단축
- 표준화 가능
- 서로 관계가 없는 클래스 사이의 관계 맺기
- 독립적인 프로그래밍

- 이미 한 부모클래스를 상속하고 있는 자식 클래스에 상위 클래스를 추가하고 싶을 때, 인터페이스를 구현하게 함으로써 상위 클래스의 형태를 강제할 수 있으며
- 인터페이스를 구현하게 함으로써 형태를 강제하는 동시에 인터페이스의 구현체를 별도의 멤버로 자식 클래스에서 사용하게 함으로써 공통 메서드로 별도로 관리 할 수 있다.

### 7.7.8 인터페이스의 이해
- 인터페이스는 사용하는 쪽에서 제공하는 코드를 모르거나 더 나아가서는 독립적으로 작성될 수 있도록 한다. (독립적이란, 제공하는 쪽의 코드가 바뀌어도 사용하는 쪽에서는 뭘할 필요가 없음)
- Thread(Runnable target)의 예시
```
class A {
    void autoPlay(I i) {
        i.play();
    }
}

interface I {
    public abstract void play();
}

class B implements I {
    public void play() {
        System.out.println("play in B class");
    }
}

class C implements I {
    public void play() {
        System.out.println("play in C class");
    }
}

class InterfaceTest {
    public static void main(String[] args) {
        A a = new A();
        a.autoPlay(new B());
        a.autoPlay(new C());
    }
}
```

- 예2: JDBC Driver Manager
```java
class InterfaceTest3 {
    public static void main(String[] args) {
        A a = new A();
        a.methodA();
    }
}

class A {
    void methodA() {
        I i = InstanceManager.getInstance();
        i.methodB();
        System.out.println(i.toString());
    }
}

interface I {
    public abstract void methodB();
}

class B implements I{
    public void methodB() {
        System.out.println("methodB in B class");
    }
}

class InstanceManager {
    public static I getInstance() { // 나중에 B가 아닌 다른 클래스의 인스턴스로 바뀐다면, A 클래스는 수정이 필요 없고, getInstance 반환 클래스만 바꿔주면된다.
        return new B();
    }
}

```

### 7.7.9 디폴트 메서드와 static 메서드
- 디폴트 메서드는 추상 메서드의 기본적인 구현을 제공하는 메서드이다.
    - 여러 인터페이스의 디폴트 메서드간의 충돌 -> 인터페이스르 ㄹ구현한 클래스에서 디폴트 메서드를 오버라이딩해야한다.
    - 디폴트 메서드와 조상 클래스의 메서드 간의 충돌 -> 조상 클래스의 메서드가 상속되고, 디폴트 메서드는 무시된다.
```java

class DefaultMethodTest {
    public static void main(String[] args) {
        Child c = new Child();
        c.method1();
        c.method2();
        MyInstance.staticMethod();
        MyInstance2.staticMethod();
    }
}

class Child extends Parent implements MyInstance, MyInstance2 {
    public void method1() {
        System.out.println("method1() in Child");
    }
}

class Parent {
    public void method2() {
        System.out.println("method2() in Parent");
    }
}

interface MyInstance {
    default void method1() {
        System.out.println("method1() in MyInstance");
    }

    default void method2() {
        System.out.println("method2() in MyInstance");
    }

    static void staticMethod() {
        System.out.println("staticMethod() in MyInstance");
    }
}

interface MyInstance2 {
    default void method1() {
        System.out.println("method1() in MyInstance2");
    }

    static void staticMethod() {
        System.out.println("staticMethod() in MyInstance2");
    }
}
```

## 7.8 내부클래스

### 7.8.1 내부 클래스란
- 클래스 내에 선언된 클래스
- 내부 클래스의 장점
  - 내부 클래스에서 외부 클래스의 멤버들을 쉽게 접근 할 수 있다.
  - 코드의 복잡성을 줄일 수 있다(캡슐화)

### 7.8.2 내부 클래스의 종류와 특징
- 인스턴스 클래스: 클래스 멤버 위치, 클래스 멤버 처럼 다뤄짐
- 스태틱 클래스: 스태틱 멤버 위치, 스태틱 멤버 처럼 다뤄진다
- 지역 클래스: 외부 클래스의 메서드나 초기화 블럭 안에 선언, 선언된 영역 내부에서만 사용될 수 있다.
- 익명 클래스: 클래스 선언과 객체 생성을 동시에 하는 이름없는 일회용 클래스

### 7.8.2 내부 클래스의 선언
```java
class InnerTest1 {
    class InstanceInner {
        int iv = 100;
        static int cv = 100;
        final static int CONST = 100;
    }

    static class StaticInner {
        int iv = 200;
        static int cv = 200;
    }

    public void myMethod() {
        class LocalInner {
            int iv = 300;
            static int cv = 300;
            final static int CONST = 300;
        }

        System.out.println(LocalInner.cv);
        System.out.println(new LocalInner().iv);
    }

    public static void main(String[] args) {
        System.out.println(InstanceInner.CONST);
        System.out.println(StaticInner.cv);
        new InnerTest1().myMethod();
    }
}
```

### 7.8.3 내부 클래스의 제어자와 접근성
- 내부 클래스 중 인스턴스 클래스 내부에서는 외부 클래스의 멤버와 스태택 멤버 모두 사용가능
- 내부 클래스 중 스태택 클래스 내부에서는 외부 클래스의 스태택 멤버만 사용가능. 멤버 사용을 원할 경우 객체 생성 후 접근 가능.
- 내부 클래스 중 지역 클래스는 외부 클래스의 멤버와 스태택 멤버 모두 사용가능
- 내부 클래스 중 인스턴스 클래스의 this 와 외부클래스명.this로 내/외부 클래스의 this를 구별할 수 있다. 
- 내부 클래스 중 지역 클래스의 변수는 암묵적으로 final이 붙는다.

### 7.8.4 익명 클래스
```java
// from
class InnerEx7 {
    public static void main(String[] args) {
        Button b = new Button("start");
        b.addActionListener(new EventHandler());
    }
}

class EventHandler implements ActionListener {
    public void actionPerformed(ActionEvent e) {
        System.out.println("ActionEvent occured!");
    }
}

// to (익명 클래스 적용)
class InnerEx7 {
    public static void main(String[] args) {
        Button b = new Button("start");
        b.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.out.println("ActionEvent occured!");
            }
        });
    }
}
```

