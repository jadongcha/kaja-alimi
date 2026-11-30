package cafe1;

// 이 앱에서 나는 예외의 부모 클래스
// catch (CafeException e) 하나로 메시지를 띄울 수도 있고, 종류별로 따로 잡을 수도 있다
public class CafeException extends Exception {
    public CafeException(String message) {
        super(message);
    }
}
