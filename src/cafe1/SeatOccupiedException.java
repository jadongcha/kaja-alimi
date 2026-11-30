package cafe1;

// 사용 중인 자리를 고르거나 지우려 할 때
public class SeatOccupiedException extends CafeException {
    public SeatOccupiedException(String message) {
        super(message);
    }
}
