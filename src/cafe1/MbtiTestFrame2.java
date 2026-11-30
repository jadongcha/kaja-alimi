package cafe1;

// 카페 MBTI 검사 2단계: 목적 (작업형 W / 휴식형 R) 질문 Q3, Q4
// 화면 모양과 동작은 MbtiTestFrame 을 그대로 물려받고, 단계 번호만 다르게 넘긴다
public class MbtiTestFrame2 extends MbtiTestFrame {

    public MbtiTestFrame2(Customer customer, int[] answers, int start) {
        super(customer, 1, answers, start);
    }

    public static void main(String[] args) {
        CafeApp.init();
        Customer sample = (Customer) CafeApp.users.findById("minseo");
        MbtiTestFrame2 frame = new MbtiTestFrame2(sample, newAnswers(), 2);
        frame.setVisible(true);
    }
}
