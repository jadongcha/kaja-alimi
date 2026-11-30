package cafe1;

// 사용자(로그인 계정)의 부모 클래스. 가게(Owner)와 손님(Customer) 두 종류가 있다
public abstract class User {
    protected String id;
    protected String password;
    protected String name;

    public User(String id, String password, String name) {
        this.id = id;
        this.password = password;
        this.name = name;
    }

    public String getId() { return id; }
    public String getPassword() { return password; }
    public String getName() { return name; }

    // 파일 저장용 계정 종류 ("OWNER" / "CUSTOMER")
    public abstract String getType();

    // 화면에 보여줄 계정 종류
    public abstract String getTypeName();

    // 로그인 성공 후 첫 화면 열기 (가게 -> 가게 화면, 손님 -> 카페 목록)
    public abstract void openMainScreen();
}
