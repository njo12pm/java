// 자바의 기본타입
//          1byte     2byte     4byte     8byte
// 정수      byte      short     (int)       long
// 실수                          float     double
// boolean  boolean
// char               char
public class Example07 {
    public static void main(String[] args) {

        // 리터럴 : 값을 바로 적는 것
        int a = 10;
        double f = 3.14;

        // 자바에서 리터럴과 변수는 다른 영역에 생성된다
        // 리터럴도 타입을 가진다

        // 정수 리터럴의 기본타입은 int -> int는 100억을 가질 수 없다
        // 리터럴의 타입을 long으로 하려면 마지막에 L을 적는다
        // long b = 10000000000ㅣ;

        // 표현범위가 넓은 값을 좁은 변수에 대입할 수 없다
        // 값이 잘리는 것을 용납하지 않는다
        // int a = 10000000000L;         // 오류
        // int b = 3.14;                 // 오류
    }
}
