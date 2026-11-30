package cafe1;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Vector;

// 카페 하나. 자리, 메뉴, 대기 주문을 가진다 (has-a)
// 카페마다 클래스를 따로 만들지 않고, CafeRepository 의 Map<String, Cafe> 로 구분한다
public class Cafe {
    private String name;
    private String ownerId;
    private String address = "";
    private String openTime = "09:00";
    private String closeTime = "22:00";

    // 매장 환경 (카페 MBTI 계산용)
    private int musicLevel = 3;        // 1 조용함 ~ 5 활기참
    private int outletCount = 0;       // 콘센트 있는 자리 수
    private boolean wifi;
    private boolean wideTable;
    private boolean sofa;
    private boolean emotional;         // true = 감성(M), false = 실속(P)

    private Vector<Seat> seats = new Vector<Seat>();
    private Vector<MenuItem> menus = new Vector<MenuItem>();
    private Queue<Order> orders = new LinkedList<Order>();
    private int nextOrderNo = 101;

    public Cafe(String name, String ownerId) {
        this.name = name;
        this.ownerId = ownerId;
    }

    // ===== 자리 =====

    // [18] countEmptySeat - 빈자리 수를 센다
    public int countEmptySeat() {
        int count = 0;
        for (Seat seat : seats) {
            if (!seat.isOccupied()) count++;
        }
        return count;
    }

    // [35] calculateSeatScore - 배치도의 1인석과 단체석 수를 세어 혼자(S) / 함께(G)를 정한다
    // 돌려주는 값: [0] = 1인석 수, [1] = 단체석 수
    public int[] calculateSeatScore() {
        int single = 0;
        int group = 0;
        for (Seat seat : seats) {
            if (seat.isSingle()) single++;
            else group++;
        }
        return new int[] {single, group};
    }

    // 매장 환경과 자리 배치로 카페 MBTI 유형을 정한다 (점주가 직접 고르지 않음)
    public CafeType getCafeType() {
        CafeType type = new CafeType();

        // 소리: 음악 1~2 조용함, 4~5 활기참, 3 은 반반
        type.addScore(0, 'Q', 5 - musicLevel);
        type.addScore(0, 'E', musicLevel - 1);

        // 목적: 콘센트·와이파이·넓은 테이블 = 작업형, 소파 = 휴식형
        int work = (outletCount >= 3 ? 2 : (outletCount > 0 ? 1 : 0));
        if (wifi) work++;
        if (wideTable) work++;
        int rest = sofa ? 2 : 0;
        if (!wifi) rest++;
        type.addScore(1, 'W', work);
        type.addScore(1, 'R', rest);

        // 인원: 배치도에서 자동 계산
        int[] count = calculateSeatScore();
        type.addScore(2, 'S', count[0]);
        type.addScore(2, 'G', count[1]);

        // 분위기
        if (emotional) type.addScore(3, 'M', 1);
        else type.addScore(3, 'P', 1);

        return type;
    }

    public String getTypeText() {
        return getCafeType().decideUserType();
    }

    // ===== 주문과 대기시간 =====

    // [24] timeWaiting - 대기 주문의 제조 시간을 더해 대기시간을 구한다
    public Duration timeWaiting() {
        int minutes = 0;
        for (Order order : orders) {
            minutes += order.getPrepMinutes();
        }
        return Duration.ofMinutes(minutes);
    }

    // [25] timePickup - 현재 시각에 대기시간을 더해 픽업 시각을 구한다
    public LocalTime timePickup() {
        return LocalTime.now().plus(timeWaiting());
    }

    // [26] showRemainingOrder - 남은 주문 수
    public int showRemainingOrder() {
        return orders.size();
    }

    // 예시 주문 넣기 (makeSampleData 에서 사용). 대기 중인 주문이 없으면 바로 제조 중
    public Order addOrder(String customer, Vector<MenuItem> items) {
        Order order = new Order("A-" + nextOrderNo, customer, LocalDateTime.now());
        nextOrderNo++;
        for (MenuItem item : items) {
            order.addItem(item);
        }
        if (orders.isEmpty()) {
            order.setStatus(Order.MAKING);
        }
        orders.add(order);
        return order;
    }

    // 맨 앞 주문을 완료하고 다음 주문을 제조 중으로 바꾼다. 주문이 없으면 null
    public Order finishOrder() {
        Order done = orders.poll();
        Order next = orders.peek();
        if (next != null) {
            next.setStatus(Order.MAKING);
        }
        return done;
    }

    // 이름으로 메뉴 찾기 (없으면 null)
    public MenuItem findMenu(String menuName) {
        for (MenuItem item : menus) {
            if (item.getName().equals(menuName)) return item;
        }
        return null;
    }

    // ===== getter / setter =====
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getOwnerId() { return ownerId; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getOpenTime() { return openTime; }
    public void setOpenTime(String openTime) { this.openTime = openTime; }
    public String getCloseTime() { return closeTime; }
    public void setCloseTime(String closeTime) { this.closeTime = closeTime; }
    public int getMusicLevel() { return musicLevel; }
    public void setMusicLevel(int musicLevel) { this.musicLevel = musicLevel; }
    public int getOutletCount() { return outletCount; }
    public void setOutletCount(int outletCount) { this.outletCount = outletCount; }
    public boolean isWifi() { return wifi; }
    public void setWifi(boolean wifi) { this.wifi = wifi; }
    public boolean isWideTable() { return wideTable; }
    public void setWideTable(boolean wideTable) { this.wideTable = wideTable; }
    public boolean isSofa() { return sofa; }
    public void setSofa(boolean sofa) { this.sofa = sofa; }
    public boolean isEmotional() { return emotional; }
    public void setEmotional(boolean emotional) { this.emotional = emotional; }
    public Vector<Seat> getSeats() { return seats; }
    public Vector<MenuItem> getMenus() { return menus; }
    public Queue<Order> getOrders() { return orders; }
    public int getNextOrderNo() { return nextOrderNo; }
    public void setNextOrderNo(int nextOrderNo) { this.nextOrderNo = nextOrderNo; }

    // 콤보박스에 카페 이름이 보이도록
    public String toString() {
        return name;
    }
}
