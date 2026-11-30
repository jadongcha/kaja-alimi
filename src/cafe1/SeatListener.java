package cafe1;

// 배치도에서 자리를 클릭/더블클릭/옮겼을 때 화면에 알려주는 인터페이스
public interface SeatListener {
    void seatClicked(Seat seat);
    void seatDoubleClicked(Seat seat);
    void seatMoved(Seat seat);
}
