// 같은 타입을 연산하면 결과도 그 타입
public class Example10 {
    public static void main(String[] args) {
        int kor = 75;
        int eng = 70;
        int math = 70;
        int tot = kor +eng + math;
        double avg = tot/3;
        System.out.println(tot);
        System.out.println(avg);

        double avg2 = (double)tot/3;
        System.out.println(avg2);
    }
}
