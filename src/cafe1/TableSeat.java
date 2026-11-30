package cafe1;

// 2인 / 4인 테이블
public class TableSeat extends Seat {
    private int capacity;

    public TableSeat(int x, int y, int capacity) {
        super(x, y, capacity == 2 ? 120 : 170, 100);
        this.capacity = capacity;
    }

    public int getCapacity() { return capacity; }
    public String getName() { return capacity + "인 테이블"; }
    public String getKind() { return "TABLE"; }
    public String getIconName() { return "seat_table.png"; }
}
