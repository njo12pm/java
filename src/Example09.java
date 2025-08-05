// 타입 변환
// 자동 변환 : 넓은 쪽으로 변환은 자바가 해준다
// 수동 변환 : 좁은 쪽으로 변환은 개발자 책임

// int와 int을 연산하면 그 타입은 뭐로 결정될까?
public class Example09 {
    public static void main(String[] args) {
        long a = 100;
        int b = (int)a;

        double f = 3.14;
        int c = (int)f;
    }
}
