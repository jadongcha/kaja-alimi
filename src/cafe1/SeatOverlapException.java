package cafe1;

// 자리 박스를 다른 박스 위에 놓았을 때
public class SeatOverlapException extends CafeException {
    public SeatOverlapException(String message) {
        super(message);
    }
}
