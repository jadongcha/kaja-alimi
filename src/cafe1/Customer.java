package cafe1;

// 손님 계정: 자리와 대기시간을 확인하고, 카페 MBTI 결과를 저장해 둔다
public class Customer extends User {
    private CafeType myType;   // 검사 전이면 null
    private String testDate;   // 검사한 날짜 (예: 11/30)

    public Customer(String id, String password, String name) {
        super(id, password, name);
    }

    public String getType() { return "CUSTOMER"; }

    public String getTypeName() { return "손님"; }

    public void openMainScreen() {
        new CafeListFrame(this).setVisible(true);
    }

    public CafeType getMyType() { return myType; }
    public String getTestDate() { return testDate; }

    public void setMyType(CafeType myType, String testDate) {
        this.myType = myType;
        this.testDate = testDate;
    }
}
