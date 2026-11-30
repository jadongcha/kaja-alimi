package cafe1;

import java.awt.*;
import javax.swing.*;
public class OwnerFrame extends JFrame {

    JComboBox<String> cafeBox;
    JButton addCafeButton;
    JButton deleteCafeButton;
    JButton cafeInfoButton;
    JButton logoutButton;

    JComboBox<String> seatTypeBox;
    JButton addSeatButton;
    JButton deleteSeatButton;
    JButton saveSeatButton;
    JPanel seatPanel;

    JTable menuTable;
    JTextField menuNameField;
    JTextField menuPriceField;
    JTextField menuTimeField;
    JButton menuAddButton;
    JButton menuEditButton;
    JButton menuDeleteButton;

    JButton orderDoneButton;

    // 로그인한 계정으로 화면 열기 (기능은 다음 브랜치에서 연결)
    public OwnerFrame(Owner owner) {
        this();
    }

    public OwnerFrame() {
        setTitle("카자 알리미 - 가게");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.DARK_GRAY);
        add(panel);

        // ===== 제목줄 =====
        JPanel header = new JPanel();
        header.setLayout(null);
        header.setBackground(Color.BLACK);
        header.setBounds(0, 0, 1100, 55);
        panel.add(header);

        JLabel title = new JLabel("더베이크 · 가게 관리");
        title.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        title.setBounds(20, 12, 300, 30);
        header.add(title);

        // 매장 정보 (음악 크기, 콘센트 등 카페 MBTI용 환경) -> CafeInfoFrame
        cafeInfoButton = new JButton("매장 정보");
        cafeInfoButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        cafeInfoButton.setBackground(Color.LIGHT_GRAY);
        cafeInfoButton.setForeground(Color.BLACK);
        cafeInfoButton.setFocusPainted(false);
        cafeInfoButton.setBounds(455, 12, 95, 32);
        header.add(cafeInfoButton);

        JLabel cafeLabel = new JLabel("카페");
        cafeLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        cafeLabel.setForeground(Color.WHITE);
        cafeLabel.setBounds(565, 15, 40, 25);
        header.add(cafeLabel);

        String[] cafes = {"더베이크", "북카페 쉼표", "카페 오늘"};
        cafeBox = new JComboBox<String>(cafes);
        cafeBox.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        cafeBox.setBackground(Color.LIGHT_GRAY);
        cafeBox.setBounds(600, 13, 140, 30);
        header.add(cafeBox);

        addCafeButton = new JButton("카페 추가");
        addCafeButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        addCafeButton.setBackground(Color.LIGHT_GRAY);
        addCafeButton.setForeground(Color.BLACK);
        addCafeButton.setFocusPainted(false);
        addCafeButton.setBounds(755, 12, 95, 32);
        header.add(addCafeButton);

        deleteCafeButton = new JButton("카페 삭제");
        deleteCafeButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        deleteCafeButton.setBackground(Color.LIGHT_GRAY);
        deleteCafeButton.setForeground(Color.BLACK);
        deleteCafeButton.setFocusPainted(false);
        deleteCafeButton.setBounds(858, 12, 95, 32);
        header.add(deleteCafeButton);

        logoutButton = new JButton("로그아웃");
        logoutButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        logoutButton.setBackground(Color.ORANGE);
        logoutButton.setForeground(Color.BLACK);
        logoutButton.setFocusPainted(false);
        logoutButton.setBounds(970, 12, 95, 32);
        header.add(logoutButton);

        JLabel line = new JLabel();
        line.setOpaque(true);
        line.setBackground(Color.ORANGE);
        line.setBounds(0, 55, 1100, 4);
        panel.add(line);

        // ===== 왼쪽: 자리 배치도 편집 =====
        JLabel seatTitle = new JLabel("자리 배치도 편집");
        seatTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        seatTitle.setForeground(Color.WHITE);
        seatTitle.setBounds(20, 70, 200, 25);
        panel.add(seatTitle);

        String[] seatTypes = {"1인석", "테이블(2~4인)", "소파석"};
        seatTypeBox = new JComboBox<String>(seatTypes);
        seatTypeBox.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        seatTypeBox.setBackground(Color.LIGHT_GRAY);
        seatTypeBox.setBounds(20, 100, 130, 32);
        panel.add(seatTypeBox);

        addSeatButton = new JButton("+ 자리 추가");
        addSeatButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        addSeatButton.setBackground(Color.ORANGE);
        addSeatButton.setForeground(Color.BLACK);
        addSeatButton.setFocusPainted(false);
        addSeatButton.setBounds(160, 100, 115, 32);
        panel.add(addSeatButton);

        deleteSeatButton = new JButton("선택 삭제");
        deleteSeatButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        deleteSeatButton.setBackground(Color.LIGHT_GRAY);
        deleteSeatButton.setForeground(Color.BLACK);
        deleteSeatButton.setFocusPainted(false);
        deleteSeatButton.setBounds(285, 100, 100, 32);
        panel.add(deleteSeatButton);

        saveSeatButton = new JButton("배치 저장");
        saveSeatButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        saveSeatButton.setBackground(Color.BLACK);
        saveSeatButton.setForeground(Color.WHITE);
        saveSeatButton.setFocusPainted(false);
        saveSeatButton.setBounds(530, 100, 110, 32);
        panel.add(saveSeatButton);

        seatPanel = new JPanel();
        seatPanel.setLayout(null);
        seatPanel.setBackground(Color.LIGHT_GRAY);
        seatPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
        seatPanel.setBounds(20, 142, 620, 440);
        panel.add(seatPanel);

        JLabel window = new JLabel();
        window.setOpaque(true);
        window.setBackground(Color.GREEN);
        window.setBounds(30, 2, 270, 6);
        seatPanel.add(window);

        JLabel windowText = new JLabel("창가");
        windowText.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 11));
        windowText.setForeground(Color.DARK_GRAY);
        windowText.setBounds(30, 10, 50, 20);
        seatPanel.add(windowText);

        String[] seatNames = {"1인석", "1인석", "1인석", "4인 테이블", "4인 테이블", "4인 테이블", "2인 테이블", "소파석"};
        int[][] seatPos = {
            {30, 40, 80, 60},
            {125, 40, 80, 60},
            {220, 40, 80, 60},
            {30, 140, 170, 100},
            {225, 140, 170, 100},
            {30, 270, 170, 100},
            {225, 270, 170, 100},
            {440, 40, 140, 330}
        };
        boolean[] used = {true, false, true, false, true, true, false, false};

        for (int i = 0; i < seatNames.length; i++) {
            JButton seat = new JButton(seatNames[i]);
            seat.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
            seat.setFocusPainted(false);
            seat.setBounds(seatPos[i][0], seatPos[i][1], seatPos[i][2], seatPos[i][3]);
            if (used[i]) {
                seat.setBackground(Color.GRAY);
                seat.setForeground(Color.WHITE);
                seat.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
            } else {
                seat.setBackground(Color.GREEN);
                seat.setForeground(Color.BLACK);
                seat.setBorder(BorderFactory.createLineBorder(Color.ORANGE, 2));
            }
            // 선택된 자리 표시 (예시로 4번째 자리)
            if (i == 3) {
                seat.setBorder(BorderFactory.createLineBorder(Color.BLACK, 4));
            }
            seatPanel.add(seat);
        }

        JLabel doorText = new JLabel("입구");
        doorText.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 11));
        doorText.setForeground(Color.DARK_GRAY);
        doorText.setHorizontalAlignment(JLabel.CENTER);
        doorText.setBounds(510, 408, 80, 20);
        seatPanel.add(doorText);

        JLabel door = new JLabel();
        door.setOpaque(true);
        door.setBackground(Color.ORANGE);
        door.setBounds(510, 432, 80, 6);
        seatPanel.add(door);

        JLabel usedBox = new JLabel();
        usedBox.setOpaque(true);
        usedBox.setBackground(Color.GRAY);
        usedBox.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        usedBox.setBounds(22, 597, 16, 16);
        panel.add(usedBox);

        JLabel usedText = new JLabel("사용 중");
        usedText.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        usedText.setForeground(Color.WHITE);
        usedText.setBounds(44, 594, 60, 22);
        panel.add(usedText);

        JLabel emptyBox = new JLabel();
        emptyBox.setOpaque(true);
        emptyBox.setBackground(Color.GREEN);
        emptyBox.setBorder(BorderFactory.createLineBorder(Color.ORANGE));
        emptyBox.setBounds(112, 597, 16, 16);
        panel.add(emptyBox);

        JLabel emptyText = new JLabel("빈자리");
        emptyText.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        emptyText.setForeground(Color.WHITE);
        emptyText.setBounds(134, 594, 60, 22);
        panel.add(emptyText);

        JLabel help = new JLabel("끌어서 옮기기 · 클릭하면 사용 중/빈자리 전환");
        help.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 11));
        help.setForeground(Color.LIGHT_GRAY);
        help.setBounds(200, 594, 300, 22);
        panel.add(help);

        JLabel emptyCount = new JLabel("빈자리 4 / 8");
        emptyCount.setOpaque(true);
        emptyCount.setBackground(Color.ORANGE);
        emptyCount.setForeground(Color.BLACK);
        emptyCount.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        emptyCount.setHorizontalAlignment(JLabel.CENTER);
        emptyCount.setBounds(520, 591, 120, 28);
        panel.add(emptyCount);

        // ===== 오른쪽: 메뉴 관리 =====
        JLabel menuTitle = new JLabel("메뉴 관리");
        menuTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        menuTitle.setForeground(Color.WHITE);
        menuTitle.setBounds(665, 70, 200, 25);
        panel.add(menuTitle);

        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(null);
        menuPanel.setBackground(Color.LIGHT_GRAY);
        menuPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
        menuPanel.setBounds(665, 100, 400, 300);
        panel.add(menuPanel);

        String[] columns = {"메뉴", "가격(원)", "제조(분)"};
        String[][] data = {
            {"아메리카노", "4500", "2"},
            {"카페라떼", "5000", "3"},
            {"바닐라라떼", "5500", "3"},
            {"레몬에이드", "5800", "4"},
            {"소금빵", "3800", "1"}
        };
        menuTable = new JTable(data, columns);
        menuTable.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        menuTable.setRowHeight(24);
        menuTable.setSelectionBackground(Color.GREEN);
        menuTable.setSelectionForeground(Color.BLACK);
        menuTable.getTableHeader().setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        menuTable.getTableHeader().setBackground(Color.BLACK);
        menuTable.getTableHeader().setForeground(Color.WHITE);
        JScrollPane scroll = new JScrollPane(menuTable);
        scroll.setBounds(15, 15, 370, 150);
        menuPanel.add(scroll);

        JLabel nameLabel = new JLabel("이름");
        nameLabel.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        nameLabel.setForeground(Color.BLACK);
        nameLabel.setBounds(15, 172, 100, 20);
        menuPanel.add(nameLabel);

        JLabel priceLabel = new JLabel("가격");
        priceLabel.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        priceLabel.setForeground(Color.BLACK);
        priceLabel.setBounds(175, 172, 100, 20);
        menuPanel.add(priceLabel);

        JLabel timeLabel = new JLabel("제조(분)");
        timeLabel.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        timeLabel.setForeground(Color.BLACK);
        timeLabel.setBounds(295, 172, 100, 20);
        menuPanel.add(timeLabel);

        menuNameField = new JTextField("카페라떼");
        menuNameField.setBounds(15, 192, 150, 30);
        menuPanel.add(menuNameField);

        menuPriceField = new JTextField("5000");
        menuPriceField.setBounds(175, 192, 110, 30);
        menuPanel.add(menuPriceField);

        menuTimeField = new JTextField("3");
        menuTimeField.setBounds(295, 192, 90, 30);
        menuPanel.add(menuTimeField);

        menuAddButton = new JButton("추가");
        menuAddButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        menuAddButton.setBackground(Color.ORANGE);
        menuAddButton.setForeground(Color.BLACK);
        menuAddButton.setFocusPainted(false);
        menuAddButton.setBounds(15, 240, 115, 40);
        menuPanel.add(menuAddButton);

        menuEditButton = new JButton("수정");
        menuEditButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        menuEditButton.setBackground(Color.LIGHT_GRAY);
        menuEditButton.setForeground(Color.BLACK);
        menuEditButton.setFocusPainted(false);
        menuEditButton.setBounds(140, 240, 115, 40);
        menuPanel.add(menuEditButton);

        menuDeleteButton = new JButton("삭제");
        menuDeleteButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        menuDeleteButton.setBackground(Color.LIGHT_GRAY);
        menuDeleteButton.setForeground(Color.BLACK);
        menuDeleteButton.setFocusPainted(false);
        menuDeleteButton.setBounds(265, 240, 120, 40);
        menuPanel.add(menuDeleteButton);

        // ===== 오른쪽: 대기 주문 =====
        JLabel orderTitle = new JLabel("대기 주문");
        orderTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        orderTitle.setForeground(Color.WHITE);
        orderTitle.setBounds(665, 412, 200, 25);
        panel.add(orderTitle);

        // 맨 앞 주문(제조 중)을 완료로 바꾸고 다음 주문을 제조 중으로
        orderDoneButton = new JButton("제조 완료");
        orderDoneButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        orderDoneButton.setBackground(Color.ORANGE);
        orderDoneButton.setForeground(Color.BLACK);
        orderDoneButton.setFocusPainted(false);
        orderDoneButton.setBounds(965, 408, 100, 28);
        panel.add(orderDoneButton);

        JPanel orderPanel = new JPanel();
        orderPanel.setLayout(null);
        orderPanel.setBackground(Color.LIGHT_GRAY);
        orderPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
        orderPanel.setBounds(665, 440, 400, 175);
        panel.add(orderPanel);

        String[] orderNo = {"A-101", "A-102", "A-103"};
        String[] orderItem = {"아메리카노 2", "카페라떼, 소금빵", "레몬에이드"};
        String[] orderTime = {"14:18", "14:21", "14:24"};
        String[] orderState = {"제조 중", "대기", "대기"};

        for (int i = 0; i < orderNo.length; i++) {
            int y = 12 + i * 36;

            JLabel no = new JLabel(orderNo[i]);
            no.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
            no.setForeground(Color.BLACK);
            no.setBounds(15, y, 60, 30);
            orderPanel.add(no);

            JLabel item = new JLabel(orderItem[i]);
            item.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
            item.setForeground(Color.BLACK);
            item.setBounds(80, y, 170, 30);
            orderPanel.add(item);

            JLabel time = new JLabel(orderTime[i]);
            time.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
            time.setForeground(Color.DARK_GRAY);
            time.setBounds(255, y, 50, 30);
            orderPanel.add(time);

            JLabel state = new JLabel(orderState[i]);
            state.setOpaque(true);
            state.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
            state.setHorizontalAlignment(JLabel.CENTER);
            state.setBounds(315, y + 4, 70, 22);
            if (orderState[i].equals("제조 중")) {
                state.setBackground(Color.ORANGE);
                state.setForeground(Color.BLACK);
            } else {
                state.setBackground(Color.WHITE);
                state.setForeground(Color.BLACK);
            }
            orderPanel.add(state);
        }

        JLabel remain = new JLabel("남은 주문 3건 · 약 9분");
        remain.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        remain.setForeground(Color.DARK_GRAY);
        remain.setBounds(15, 130, 200, 30);
        orderPanel.add(remain);

        JLabel pickup = new JLabel("14:32 픽업 예상");
        pickup.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        pickup.setForeground(Color.BLACK);
        pickup.setHorizontalAlignment(JLabel.RIGHT);
        pickup.setBounds(210, 130, 175, 30);
        orderPanel.add(pickup);
    }

    public static void main(String[] args) {
        OwnerFrame frame = new OwnerFrame();
        frame.setVisible(true);
    }
}
