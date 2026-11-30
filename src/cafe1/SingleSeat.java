package cafe1;

// 1인석
public class SingleSeat extends Seat {

    public SingleSeat(int x, int y) {
        super(x, y, 80, 60);
    }

    public int getCapacity() { return 1; }
    public String getName() { return "1인석"; }
    public String getKind() { return "SINGLE"; }
    public String getIconName() { return "seat_single.png"; }
}
