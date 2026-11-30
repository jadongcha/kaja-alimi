package cafe1;

// 없는 아이디, 틀린 비밀번호, 계정 종류 불일치
public class LoginFailedException extends CafeException {
    public LoginFailedException(String message) {
        super(message);
    }
}
