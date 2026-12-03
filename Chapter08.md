# 8.예외처리

## 8.1 예외처리
## 8.1.1 프로그램 오류
- 오류: 프로그램이 실행 중 어떤 원인에 의해서 오작동을 하거나 비정상적으로 종료되는 경우
- 오류의 종류
  - 컴파일 에러
  - 런타임 에러
  - 논리적 에러
- 에러와 예외
  - 에러: 프로그램 코드에 의해서 수습될 수 없는 심각한 오류
  - 예외: 프로그램 코드에 의해서 수습될 수 있는 다소 미약한 오류

## 8.1.2 예외 클래스의 계층 구조
- Object
  - Throwable
    - Exception
      - RuntimeException: 프로그래머에 의해 발생하는 에러 (예: ArrayIndexOutOfBoundException, ClassCastException, NullPointerException, ArithmeticException)
      - IOException
      - ...
    - Error
      - OutOfMemoryError
      - ...

## 8.1.3 예외처리하기 try-catch문
- 예외처리 정의: 프로그램 실행 시 발생할 수 있는 예외에 대비한 코드를 작성하는 것
- 예외처리 목적: 프로그램의 비정상 종료를 막고, 정상적인 실행상태를 유지하는것
```java
class ExceptionEx1 {
    public static void main(String[] args) {
        try {
            //...
        }catch(Exception1 e) {
            //...
        }catch(Exception2 e) {
            //...
        }
    }
}
```
## 8.1.4 try-catch문에서의 흐름
- try 블럭 내에서 예외가 발생하면, try 블록 실행이 중단 되고, 일치하는 예외의 catch 블록이 실행된다.
- try 블럭 내에서 예외가 발생하지 않으면 try-catch문을 빠져나가서 수행을 계속한다.

## 8.1.5 예외의 발생과 catch블럭
- 생성된 예외 클래스에 대해 intanceof 연산결과가 true인 catch 블록이 없다면 예외 처리가 안됨
- 마지막 Exception 예외 객체에 대한 catch블록을 정의하면 놓지는 예외가 없게 된다.
- Exception 객체는 printStackTrace(), getMessage()와 같은 유용한 함수도 지원한다.
- 멀티 catch 블럭으로 여러 종류의 예외 객체를 하나의 catch 블록으로 처리할 수 있다.
  - 멀티 catch 블록의 예외객체 참조 변수는 공통 부모 객체형을 따른다.
  - 부모 자식 관계의 예외 객체를 멀티 catch 블록으로 이을 수 없다 -> 컴파일 오류. 불필요한 코드 방지
```java
try{

}catch(ExceptionA | ExceptionB e) {
    if(e instanceof ExceptionA) {
        ExceptionA e1 = (ExceptionA) e;
        e1.methodA();
    }
}
```
## 8.1.6 예외 발생시키기
```java
class ExceptionEx9 {
    public static void main(String args[]) {
        try {
            Exception e = new Exception();
            throw e;
        }catch(Exception e) {
            //...
        }
    }
}
```
- RuntimeException = unchecked 예외 = 예외처리 강제아님(프로그래머의 실수로 인한 것이므로, 최종 소스에서는 예외처리할 경우가 없음. 있을 경우 특수하거나 프로그램이 완성이 안된 것)
- Exception = checked 예외 = 예외처리 강제

## 8.1.7 메서드에 예외 선언하기
```java
void method() throws Exception1, Exception2, Exception {}
```
- 자바에서는 메서드를 작성할 때 메서드 내에서 발생할 가능성이 있는 예외를 메서드의 선언부에 명시하여 이 메서드를 사용하는 족에서는 이에 대한 처리를 하도록 강요하기 때문에 프로그래머들의 짐을 덜어주는 것은 물론이고 보다 견고한 프로그램 코드를 작성할 수 있도록 도와준다. 
- Java API문서를 통해 사용하고자하는 메서드의 선언부와 Throws를 보고 이 메서드에서는 어떤 에외가 발생할 수 있으며 반드시 처리해주어야하는 예외는 어떤 것들이 있는지 확인하는 것이 좋다.
- 사실 예외를 메서드의 throws에 명시하는 것은 예외 처리를 메서드를 호출하는 메서드에 예외 처리를 떠넘기는 것이다. 
- 결국 어느 한 곳에서는 반드시 try-catch문으로 예외처리를 해주어야한다.

```java
class ExceptionEx12 {
    public static void main(String[] args) {
        try {
            method1();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void method1() throws Exception {
        method2();
    }

    static void method2() throws Exception {
        throw new Exception();
    }
}

/* 결과: 
java.lang.Exception
        at javabasic.chapter07.packageandimport.ExceptionEx12.method2(Test.java:26)
        at javabasic.chapter07.packageandimport.ExceptionEx12.method1(Test.java:22)
        at javabasic.chapter07.packageandimport.ExceptionEx12.main(Test.java:15)
*/
```

## 8.1.8 finally 블럭
```java
class ExceptionEx15 {
    public static void main(String[] args) {
        File f = createFile(args[0]);
        System.out.println(f.getName() + "파일이 성공적으로 생성되었습니다.");
    }

    static File createFile(String fileName) {
        try {
            if (fileName == null || fileName.equals("")) {
                throw new Exception();
            }
        } catch (Exception e) {
            fileName = "제목없음.txt";
        } finally {
            File f = new File(fileName);
            createNewFile(f);
            return f;
        }
    }

    static void createNewFile(File f) {
        try {
            f.createNewFile();
        } catch (Exception e) {
            // ....
        }
    }
}
/*실행명령어
export CLASSPATH=/Users/myoungjikim/dev/standardOfJava
cd /Users/myoungjikim/dev/standardOfJava
javac -d . javabasic/chapter07/packageandimport/Test.java
java javabasic.chapter07.packageandimport.ExceptionEx15
*/
```

```java
class FinallyTest2 {
    public static void main(String[] args) {
        try {
            startInstall();
            copyFiles();
        } catch (Exception e) {
            // ...
        } finally {
            deleteTempFiles();
        }
    }

    static void startInstall() {
        /* 프로그램 설치에 필요한 준비를 하는 코드를 적는다. */
    }

    static void copyFiles() {
        /* 파일 복사 */
    }

    static void deleteTempFiles() {
        /* 임시 파일 삭제 */
    }
}
```

## 8.1.9 자동 자원 반환 - try-with-resources
- try 블록 내에서 생성한 객체의 close() 함수를 try 블록이 끝난 직후 호출해주는 문법이다.
- close()가 호출되고 나면, catch, finally 블록이 실행된다.
- try 블록 내에서 생성되려면 AutoClosable 인터페이스를 구현한 클래스이어야한다.
- close 함수 내부 예외만 발생하면, 일반 예외 처럼 처리 되지만(catch 절로 잡을 수도 있다)
- catch문 예외와 동시에 발생한 close 함수 내부에서 발생한 예외는 suppressed 예외로 출력된다.

```java
// try-with-resoucr 문법 이전
try {
    fis = new FileInputStream("score.dat");
    dis = new DataInputStream(fis);
}catch(Exception e) {
    ie.printStacktrace();
}finally {
    try {
        if(dis != null) {
            fis.close();
        } catch (IOException ie) {
            ie.printStacktrace();
        }
    }
}


// try-with-resource 문법 이후
try(FileInputStream fis = new FileInputStream("score.dat")
    DataInputStream dis = new DataInputStream(fis)) {

    while(true) {
        score = dis.readInt();
        System.out.println(score);
        sum += score;
    }
} catch(Exception e) {
    //...
} finally {
    //...
}
```

## 8.1.10 사용자정의 예외 만들기
- Exception을 상속 받아 사용자 정의 예외를 만들수 있다.
- RuntimeException을 상속 받아 처리 비강제적 예외도 정의할 수 있다.

## 8.1.11 예외 되던지기
- catch 블록 안에서 예외를 다시 바깥 함수로 던질 수 있다.
- 함수에 반환값이 있을 경우 catch 문에서도 반환값이 있어야하는데, 예외를 던질 경우 이를 생략할 수 있다.
```java
static int method1() throws Exception {
    try{
        System.out.println("method1()이 호출되었습니다.");
        return 0;
    }catch(Exception e) {
        e.printStacktrace();
        // return 1;
        throw new Exception();
    }
}
```

## 8.1.12 연결된 예외(chained exception)
- Exception 객체의 메서드 iniCause(Exception e) 함수를 통해서 생성된 예외 객체의 원인 예외 객체를 할당할 수 있다. -> 이로인해 부모 예외 객체를 사용하여 세부적으로 어떤 예외가 발생하는지 알 수 없는 상황 대신, 세부 예외 객체의 원인 객체를 통해 예외를 추적할 수 있으며, 상속 관계가 아닌 예외 끼리 묶어주는 것도 가능해진다.

```java

class ChainedExceptionEx {
    public static void main(String[] args) {
        try {
            install();
        } catch (InstallException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void install() throws InstallException {
        try {
            startInstall();
            copyFiles();
        } catch (SpaceException e) {
            InstallException ie = new InstallException("설치 중 예외 발생");
            ie.initCause(e);
            throw ie;
        } catch (MemoryException e) {
            InstallException ie = new InstallException("설치 중 예외 발생");
            ie.initCause(e);
            throw ie;
        } finally {
            deleteTempFile();
        }
    }

    static void startInstall() throws SpaceException, MemoryException {
        if (!enoughSpace()) {
            // throw new SpaceException("설치할 공간이 부족합니다..");
        }

        if (!enoughMemory()) {
            throw new MemoryException("메모리가 부족합니다..");
            // throw new RuntimeException(new MemoryException("메모리가 부족합니다.."));
        }
    };

    static void copyFiles() {
    };

    static void deleteTempFile() {
    };

    static boolean enoughSpace() {
        return false;
    }

    static boolean enoughMemory() {
        return false;
    }
}

class InstallException extends Exception {
    InstallException(String msg) {
        super(msg);
    }
}

class SpaceException extends Exception {
    SpaceException(String msg) {
        super(msg);
    }
}

class MemoryException extends Exception {
    MemoryException(String msg) {
        super(msg);
    }
}
```



