package cafe1;

import java.awt.Rectangle;

// 자리 박스의 부모 클래스. 1인석, 테이블, 소파석이 이 클래스를 상속한다
public abstract class Seat {
    protected int x, y, w, h;      // 배치도 안에서의 위치와 크기
    protected boolean occupied;    // true = 사용 중

    public Seat(int x, int y, int w, int h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getW() { return w; }
    public int getH() { return h; }

    public void setLocation(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // 파일에서 불러올 때 저장된 크기로 맞춘다
    public void setSize(int w, int h) {
        this.w = w;
        this.h = h;
    }

    public boolean isOccupied() { return occupied; }
    public void setOccupied(boolean occupied) { this.occupied = occupied; }

    // 겹침 검사에 쓰는 사각형
    public Rectangle getBounds() {
        return new Rectangle(x, y, w, h);
    }

    // 몇 명 앉는 자리인지
    public abstract int getCapacity();

    // 박스에 쓰는 이름 (예: "4인 테이블")
    public abstract String getName();

    // 파일 저장용 종류 이름
    public abstract String getKind();

    // 박스에 붙일 아이콘 파일 이름
    public abstract String getIconName();

    // 1인석이면 true (카페 MBTI 혼자/함께 계산에 사용)
    public boolean isSingle() {
        return getCapacity() == 1;
    }
}
