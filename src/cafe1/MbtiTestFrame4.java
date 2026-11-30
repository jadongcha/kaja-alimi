package cafe1;

// 카페 MBTI 검사 4단계: 분위기 (실속 P / 감성 M) 질문 Q7, Q8 -> 마지막 질문에서 결과 보기
// 화면 모양과 동작은 MbtiTestFrame 을 그대로 물려받고, 단계 번호만 다르게 넘긴다
public class MbtiTestFrame4 extends MbtiTestFrame {

    public MbtiTestFrame4(Customer customer, int[] answers, int start) {
        super(customer, 3, answers, start);
    }

    public static void main(String[] args) {
        CafeApp.init();
        Customer sample = (Customer) CafeApp.users.findById("minseo");
        MbtiTestFrame4 frame = new MbtiTestFrame4(sample, newAnswers(), 6);
        frame.setVisible(true);
    }
}
