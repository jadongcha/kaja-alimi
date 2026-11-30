package cafe1;

// 카페 MBTI 검사 3단계: 인원 (혼자 S / 함께 G) 질문 Q5, Q6
// 화면 모양과 동작은 MbtiTestFrame 을 그대로 물려받고, 단계 번호만 다르게 넘긴다
public class MbtiTestFrame3 extends MbtiTestFrame {

    public MbtiTestFrame3(Customer customer, int[] answers, int start) {
        super(customer, 2, answers, start);
    }

    public static void main(String[] args) {
        CafeApp.init();
        Customer sample = (Customer) CafeApp.users.findById("minseo");
        MbtiTestFrame3 frame = new MbtiTestFrame3(sample, newAnswers(), 4);
        frame.setVisible(true);
    }
}
