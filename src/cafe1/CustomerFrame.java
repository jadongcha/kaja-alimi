package cafe1;

import java.awt.*;
import javax.swing.*;
public class CustomerFrame extends JFrame {

    JButton listButton;
    JComboBox<String> cafeBox;
    JButton mbtiButton;
    JButton logoutButton;
    JPanel seatPanel;
    JLabel emptyCountLabel;
    JLabel pickupLabel;

    // 카페 목록에서 고른 카페로 화면 열기 (자리·메뉴·주문 표시는 다음 브랜치에서 연결)
    public CustomerFrame(Customer customer, Cafe cafe) {
        this();
    }

    public CustomerFrame() {
        setTitle("카자 알리미 - 손님");
        setSize(1000, 660);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.DARK_GRAY);
        add(panel);

        JPanel header = new JPanel();
        header.setLayout(null);
        header.setBackground(Color.BLACK);
        header.setBounds(0, 0, 1000, 55);
        panel.add(header);

        JLabel title = new JLabel("더베이크 · 손님");
        title.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        title.setBounds(20, 12, 300, 30);
        header.add(title);

        // 카페 목록(CafeListFrame)으로 돌아가기
        listButton = new JButton("카페 목록");
        listButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        listButton.setBackground(Color.LIGHT_GRAY);
        listButton.setForeground(Color.BLACK);
        listButton.setFocusPainted(false);
        listButton.setBounds(445, 12, 105, 32);
        header.add(listButton);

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

        mbtiButton = new JButton("카페 MBTI");
        mbtiButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        mbtiButton.setBackground(Color.ORANGE);
        mbtiButton.setForeground(Color.BLACK);
        mbtiButton.setFocusPainted(false);
        mbtiButton.setBounds(755, 12, 105, 32);
        header.add(mbtiButton);

        logoutButton = new JButton("로그아웃");
        logoutButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        logoutButton.setBackground(Color.LIGHT_GRAY);
        logoutButton.setForeground(Color.BLACK);
        logoutButton.setFocusPainted(false);
        logoutButton.setBounds(870, 12, 95, 32);
        header.add(logoutButton);

        JLabel line = new JLabel();
        line.setOpaque(true);
        line.setBackground(Color.ORANGE);
        line.setBounds(0, 55, 1000, 4);
        panel.add(line);

        JLabel seatTitle = new JLabel("자리 배치도");
        seatTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        seatTitle.setForeground(Color.WHITE);
        seatTitle.setBounds(20, 70, 200, 25);
        panel.add(seatTitle);

        seatPanel = new JPanel();
        seatPanel.setLayout(null);
        seatPanel.setBackground(Color.LIGHT_GRAY);
        seatPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
        seatPanel.setBounds(20, 98, 620, 440);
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
        usedBox.setBounds(22, 551, 16, 16);
        panel.add(usedBox);

        JLabel usedText = new JLabel("사용 중");
        usedText.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        usedText.setForeground(Color.WHITE);
        usedText.setBounds(44, 548, 60, 22);
        panel.add(usedText);

        JLabel emptyBox = new JLabel();
        emptyBox.setOpaque(true);
        emptyBox.setBackground(Color.GREEN);
        emptyBox.setBorder(BorderFactory.createLineBorder(Color.ORANGE));
        emptyBox.setBounds(112, 551, 16, 16);
        panel.add(emptyBox);

        JLabel emptyText = new JLabel("빈자리");
        emptyText.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        emptyText.setForeground(Color.WHITE);
        emptyText.setBounds(134, 548, 60, 22);
        panel.add(emptyText);

        emptyCountLabel = new JLabel("빈자리 4 / 8");
        emptyCountLabel.setOpaque(true);
        emptyCountLabel.setBackground(Color.ORANGE);
        emptyCountLabel.setForeground(Color.BLACK);
        emptyCountLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        emptyCountLabel.setHorizontalAlignment(JLabel.CENTER);
        emptyCountLabel.setBounds(520, 545, 120, 28);
        panel.add(emptyCountLabel);

        JLabel menuTitle = new JLabel("메뉴");
        menuTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        menuTitle.setForeground(Color.WHITE);
        menuTitle.setBounds(665, 70, 200, 25);
        panel.add(menuTitle);

        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(null);
        menuPanel.setBackground(Color.LIGHT_GRAY);
        menuPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
        menuPanel.setBounds(665, 98, 300, 200);
        panel.add(menuPanel);

        String[] menuNames = {"아메리카노", "카페라떼", "바닐라라떼", "레몬에이드", "소금빵"};
        String[] menuPrices = {"4,500원", "5,000원", "5,500원", "5,800원", "3,800원"};
        for (int i = 0; i < menuNames.length; i++) {
            JLabel name = new JLabel(menuNames[i]);
            name.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
            name.setForeground(Color.BLACK);
            name.setBounds(15, 12 + i * 36, 150, 30);
            menuPanel.add(name);

            JLabel price = new JLabel(menuPrices[i]);
            price.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
            price.setForeground(Color.BLACK);
            price.setHorizontalAlignment(JLabel.RIGHT);
            price.setBounds(180, 12 + i * 36, 100, 30);
            menuPanel.add(price);
        }

        JLabel waitTitle = new JLabel("대기 중 주문");
        waitTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        waitTitle.setForeground(Color.WHITE);
        waitTitle.setBounds(665, 312, 200, 25);
        panel.add(waitTitle);

        JPanel waitPanel = new JPanel();
        waitPanel.setLayout(null);
        waitPanel.setBackground(Color.LIGHT_GRAY);
        waitPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
        waitPanel.setBounds(665, 340, 300, 110);
        panel.add(waitPanel);

        JLabel waitText = new JLabel("앞에 3건 · 약 9분");
        waitText.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        waitText.setForeground(Color.DARK_GRAY);
        waitText.setBounds(15, 12, 250, 20);
        waitPanel.add(waitText);

        pickupLabel = new JLabel("14:32 픽업 예상");
        pickupLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 24));
        pickupLabel.setForeground(Color.BLACK);
        pickupLabel.setBounds(15, 36, 270, 35);
        waitPanel.add(pickupLabel);

        JLabel refreshText = new JLabel("30초마다 새로고침");
        refreshText.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 11));
        refreshText.setForeground(Color.DARK_GRAY);
        refreshText.setBounds(15, 78, 200, 20);
        waitPanel.add(refreshText);
    }

    public static void main(String[] args) {
        CustomerFrame frame = new CustomerFrame();
        frame.setVisible(true);
    }
}
