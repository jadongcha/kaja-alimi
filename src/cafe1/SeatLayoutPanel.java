package cafe1;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

// 자리 배치도 패널 (가게 화면에서는 편집, 손님 화면에서는 보기만)
//  - paintComponent 로 창가와 입구를 그린다
//  - 자리 박스(SeatBox)를 끌어서 옮기고, 겹치거나 밖으로 나가면 원래 자리로 되돌린다
public class SeatLayoutPanel extends JPanel {
    public static final int WIDTH = 620;
    public static final int HEIGHT = 440;

    private Cafe cafe;
    private boolean editable;      // true = 가게 화면 (끌어서 옮기기 가능)
    private SeatListener listener;
    private Seat selected;         // 가게 화면에서 마지막으로 클릭한 자리

    public SeatLayoutPanel(boolean editable, SeatListener listener) {
        this.editable = editable;
        this.listener = listener;
        setLayout(null);
        setBackground(CafeColor.LIGHT_WOOD);
        setBorder(BorderFactory.createLineBorder(CafeColor.WOOD_LINE, 2));
    }

    // 카페를 바꾸면 그 카페의 자리로 다시 그린다
    public void setCafe(Cafe cafe) {
        this.cafe = cafe;
        this.selected = null;
        showSeats();
    }

    public Seat getSelected() {
        return selected;
    }

    // 자리 박스를 모두 지우고 새로 만든다
    public void showSeats() {
        removeAll();
        if (cafe != null) {
            for (Seat seat : cafe.getSeats()) {
                add(new SeatBox(seat));
            }
        }
        revalidate();
        repaint();
    }

    // 창가와 입구 그리기
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(CafeColor.LEAF_LIGHT);
        g.fillRect(30, 2, 270, 6);
        g.setColor(CafeColor.LEAF);
        g.fillRect(510, HEIGHT - 8, 80, 6);
        g.setColor(CafeColor.SUB_TEXT);
        g.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 11));
        g.drawString("창가", 30, 24);
        g.drawString("입구", 538, HEIGHT - 14);
        if (cafe == null) {
            g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
            g.drawString("카페를 먼저 추가해 주세요", 220, 220);
        }
    }

    // 창가 쪽(위쪽) 자리인지
    public static boolean isWindowSeat(Seat seat) {
        return seat.getY() < 110;
    }

    // [12] positionSaveOriginal - 박스를 끌기 전 위치를 저장한다
    private Point positionSaveOriginal(Seat seat) {
        return new Point(seat.getX(), seat.getY());
    }

    // [13] positionOverlap - 다른 박스와 겹치면 SeatOverlapException 을 던진다
    private void positionOverlap(Seat seat, Rectangle moved) throws SeatOverlapException {
        for (Seat other : cafe.getSeats()) {
            if (other != seat && other.getBounds().intersects(moved)) {
                throw new SeatOverlapException("다른 자리(" + other.getName() + ")와 겹쳐서 원래 자리로 돌아갑니다");
            }
        }
    }

    // [14] positionOutOfBounds - 박스가 배치도 밖으로 나갔는지
    private boolean positionOutOfBounds(Rectangle moved) {
        return moved.x < 2 || moved.y < 2
                || moved.x + moved.width > WIDTH - 2
                || moved.y + moved.height > HEIGHT - 2;
    }

    // 새 자리를 놓을 빈 곳 찾기 (위에서부터 훑어서 처음으로 안 겹치는 곳). 없으면 null
    public Point findEmptySpot(Seat seat) {
        for (int y = 30; y + seat.getH() <= HEIGHT - 20; y += 10) {
            for (int x = 20; x + seat.getW() <= WIDTH - 10; x += 10) {
                Rectangle r = new Rectangle(x - 5, y - 5, seat.getW() + 10, seat.getH() + 10);
                boolean overlap = false;
                for (Seat other : cafe.getSeats()) {
                    if (other.getBounds().intersects(r)) {
                        overlap = true;
                        break;
                    }
                }
                if (!overlap) return new Point(x, y);
            }
        }
        return null;
    }

    // ===== 자리 박스 하나 =====
    class SeatBox extends JLabel {
        private Seat seat;
        private Point original;      // 끌기 전 위치
        private Point pressPoint;    // 박스 안에서 누른 위치
        private boolean dragged;

        public SeatBox(Seat seat) {
            super(seat.getName(), CafeApp.icon(seat.getIconName()), JLabel.CENTER);
            this.seat = seat;
            setOpaque(true);
            setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
            setHorizontalTextPosition(JLabel.CENTER);
            setVerticalTextPosition(JLabel.BOTTOM);
            setBounds(seat.getX(), seat.getY(), seat.getW(), seat.getH());
            setCursor(new Cursor(editable ? Cursor.MOVE_CURSOR : Cursor.HAND_CURSOR));
            paintState();

            MouseAdapter mouse = new MouseAdapter() {
                public void mousePressed(MouseEvent e) {
                    pressPoint = e.getPoint();
                    dragged = false;
                    if (editable) {
                        original = positionSaveOriginal(SeatBox.this.seat);
                        selected = SeatBox.this.seat;
                        getParent().setComponentZOrder(SeatBox.this, 0); // 끄는 박스를 맨 위로
                        refreshBorders();
                    }
                }

                public void mouseDragged(MouseEvent e) {
                    if (!editable) return;
                    dragged = true;
                    setLocation(getX() + e.getX() - pressPoint.x, getY() + e.getY() - pressPoint.y);
                }

                // [AI 활용] 끌어 놓을 때 겹침/범위 검사 후 원위치 복구
                public void mouseReleased(MouseEvent e) {
                    if (!editable || !dragged) return;
                    Rectangle moved = getBounds();
                    try {
                        if (positionOutOfBounds(moved)) {
                            throw new SeatOverlapException("배치도 밖으로 나가서 원래 자리로 돌아갑니다");
                        }
                        positionOverlap(SeatBox.this.seat, moved);
                        SeatBox.this.seat.setLocation(moved.x, moved.y);   // 옮긴 위치 저장
                        listener.seatMoved(SeatBox.this.seat);
                    } catch (SeatOverlapException ex) {
                        setLocation(original);                             // 원래 위치로 되돌리기
                        SoundPlayer.play(SoundPlayer.ERROR);
                        JOptionPane.showMessageDialog(SeatLayoutPanel.this, ex.getMessage(),
                                "자리 이동", JOptionPane.WARNING_MESSAGE);
                    }
                }

                public void mouseClicked(MouseEvent e) {
                    if (dragged) return;
                    if (e.getClickCount() == 2) {
                        listener.seatDoubleClicked(SeatBox.this.seat);
                    } else {
                        listener.seatClicked(SeatBox.this.seat);
                    }
                }
            };
            addMouseListener(mouse);
            addMouseMotionListener(mouse);
        }

        // 사용 중 = 회색, 빈자리 = 초록, 선택한 자리 = 굵은 주황 테두리
        void paintState() {
            if (seat.isOccupied()) {
                setBackground(CafeColor.USED_SEAT);
                setForeground(CafeColor.CREAM);
            } else {
                setBackground(CafeColor.LEAF_LIGHT);
                setForeground(CafeColor.LEAF_DARK);
            }
            if (editable && seat == selected) {
                setBorder(BorderFactory.createLineBorder(CafeColor.LEAF, 4));
            } else {
                setBorder(BorderFactory.createLineBorder(CafeColor.DARK_BROWN, 2));
            }
        }
    }

    // 모든 박스의 색과 테두리를 다시 칠한다 (선택이나 상태가 바뀌었을 때)
    public void refreshBorders() {
        for (Component c : getComponents()) {
            if (c instanceof SeatBox) {
                ((SeatBox) c).paintState();
            }
        }
    }
}
