#9.lang패키지와 유용한 클래스

## 1. java.lang 패키지

### 1.1 Object 클래스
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