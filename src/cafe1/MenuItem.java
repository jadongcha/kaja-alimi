package cafe1;

// 메뉴 하나 (이름, 가격, 제조 시간)
public class MenuItem {
    private String name;
    private int price;
    private int prepMinutes;   // 제조 시간(분) - 대기시간 계산에 쓰인다

    public MenuItem(String name, int price, int prepMinutes) {
        this.name = name;
        this.price = price;
        this.prepMinutes = prepMinutes;
    }

    public String getName() { return name; }
    public int getPrice() { return price; }
    public int getPrepMinutes() { return prepMinutes; }

    public void setName(String name) { this.name = name; }
    public void setPrice(int price) { this.price = price; }
    public void setPrepMinutes(int prepMinutes) { this.prepMinutes = prepMinutes; }

    // 4500 -> "4,500원"
    public String getPriceText() {
        return String.format("%,d원", price);
    }
}
