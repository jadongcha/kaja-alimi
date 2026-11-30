package cafe1;

// 소파석 (단체석)
public class SofaSeat extends Seat {

    public SofaSeat(int x, int y) {
        super(x, y, 140, 200);
    }

    public int getCapacity() { return 6; }
    public String getName() { return "소파석"; }
    public String getKind() { return "SOFA"; }
    public String getIconName() { return "seat_sofa.png"; }
}
