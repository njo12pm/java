// 숫자의 개수는 무한대 -> 프로그래밍 언어가 저장 불가능
// - 정수는 일정한 범위를 자르자 ex)-100 ~ 100
// - 실수는 근사값을 저장한다
public class Example06 {
    public static void main(String[] args) {
        double pi = 3.14;
        int 반지름 = 5;
        double 면적 = pi * 반지름 * 반지름;
        System.out.println(면적);
        System.out.println("면적");
    }
}
