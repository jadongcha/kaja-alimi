package cafe1;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Vector;

// 주문 하나. 카페의 대기 주문 Queue 에 들어간다
public class Order {
    public static final String WAITING = "대기";
    public static final String MAKING = "제조 중";

    private String orderNo;
    private String customer;
    private Vector<MenuItem> items = new Vector<MenuItem>();
    private LocalDateTime orderTime;
    private String status = WAITING;

    public Order(String orderNo, String customer, LocalDateTime orderTime) {
        this.orderNo = orderNo;
        this.customer = customer;
        this.orderTime = orderTime;
    }

    public void addItem(MenuItem item) {
        items.add(item);
    }

    public String getOrderNo() { return orderNo; }
    public String getCustomer() { return customer; }
    public Vector<MenuItem> getItems() { return items; }
    public LocalDateTime getOrderTime() { return orderTime; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    // 이 주문을 만드는 데 걸리는 시간 = 메뉴 제조 시간의 합
    public int getPrepMinutes() {
        int sum = 0;
        for (MenuItem item : items) {
            sum += item.getPrepMinutes();
        }
        return sum;
    }

    // "아메리카노 2, 소금빵" 처럼 같은 메뉴는 묶어서 보여준다
    public String getItemText() {
        Vector<String> names = new Vector<String>();
        Vector<Integer> counts = new Vector<Integer>();
        for (MenuItem item : items) {
            int index = names.indexOf(item.getName());
            if (index == -1) {
                names.add(item.getName());
                counts.add(1);
            } else {
                counts.set(index, counts.get(index) + 1);
            }
        }
        String text = "";
        for (int i = 0; i < names.size(); i++) {
            if (i > 0) text += ", ";
            text += names.get(i);
            if (counts.get(i) > 1) text += " " + counts.get(i);
        }
        return text;
    }

    public String getTimeText() {
        return orderTime.format(DateTimeFormatter.ofPattern("HH:mm"));
    }
}
