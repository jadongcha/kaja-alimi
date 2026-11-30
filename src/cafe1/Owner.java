package cafe1;

// 가게(점주) 계정: 자리, 메뉴, 주문을 관리한다
public class Owner extends User {

    public Owner(String id, String password, String name) {
        super(id, password, name);
    }

    public String getType() { return "OWNER"; }

    public String getTypeName() { return "가게"; }

    public void openMainScreen() {
        new OwnerFrame(this).setVisible(true);
    }
}
