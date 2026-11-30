package cafe1;

import java.awt.*;
import java.awt.event.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javax.swing.*;

// 손님 화면: 고른 카페의 자리 배치도, 메뉴, 대기 주문·픽업 예상 시각
public class CustomerFrame extends BaseFrame {

    Customer customer;
    Cafe cafe;

    JLabel title;
    JButton listButton;
    JComboBox<Cafe> cafeBox;
    JButton mbtiButton;
    JButton logoutButton;
    SeatLayoutPanel seatPanel;
    JPanel menuPanel;
    JLabel emptyCountLabel;
    JLabel pickupLabel;
    JLabel waitText;
    JLabel refreshText;
    JButton refreshButton;

    public CustomerFrame(Customer customer, Cafe cafe) {
        this.customer = customer;

        setTitle("카자 알리미 - 손님");
        setSize(1000, 660);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(CafeColor.BROWN);
        add(panel);

        JPanel header = new JPanel();
        header.setLayout(null);
        header.setBackground(CafeColor.DARK_BROWN);
        header.setBounds(0, 0, 1000, 55);
        panel.add(header);

        title = new JLabel("손님", CafeApp.icon("logo.png"), JLabel.LEFT);
        title.setIconTextGap(10);
        title.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        title.setForeground(CafeColor.CREAM);
        title.setBounds(15, 5, 420, 45);
        header.add(title);

        // 카페 목록(CafeListFrame)으로 돌아가기
        listButton = new JButton("카페 목록");
        listButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        listButton.setBackground(CafeColor.LIGHT_WOOD);
        listButton.setForeground(CafeColor.TEXT);
        listButton.setFocusPainted(false);
        listButton.setBounds(445, 12, 105, 32);
        header.add(listButton);

        JLabel cafeLabel = new JLabel("카페");
        cafeLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        cafeLabel.setForeground(CafeColor.CREAM);
        cafeLabel.setBounds(565, 15, 40, 25);
        header.add(cafeLabel);

        // 등록된 모든 카페 (Vector 로 콤보박스 만들기)
        cafeBox = new JComboBox<Cafe>(CafeApp.cafes.loadCafeList());
        cafeBox.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        cafeBox.setBackground(CafeColor.LIGHT_WOOD);
        cafeBox.setBounds(600, 13, 140, 30);
        header.add(cafeBox);

        mbtiButton = new JButton("카페 MBTI");
        mbtiButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        mbtiButton.setBackground(CafeColor.LEAF);
        mbtiButton.setForeground(Color.WHITE);
        mbtiButton.setFocusPainted(false);
        mbtiButton.setBounds(755, 12, 105, 32);
        header.add(mbtiButton);

        logoutButton = new JButton("로그아웃");
        logoutButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        logoutButton.setBackground(CafeColor.LIGHT_WOOD);
        logoutButton.setForeground(CafeColor.TEXT);
        logoutButton.setFocusPainted(false);
        logoutButton.setBounds(870, 12, 95, 32);
        header.add(logoutButton);

        JLabel line = new JLabel();
        line.setOpaque(true);
        line.setBackground(CafeColor.LEAF);
        line.setBounds(0, 55, 1000, 4);
        panel.add(line);

        JLabel seatTitle = new JLabel("자리 배치도 · 빈자리를 클릭해 보세요");
        seatTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        seatTitle.setForeground(CafeColor.CREAM);
        seatTitle.setBounds(20, 70, 400, 25);
        panel.add(seatTitle);

        // 배치도 패널 (보기 전용)
        seatPanel = new SeatLayoutPanel(false, new SeatListener() {
            public void seatClicked(Seat seat) {
                selectSeat(seat);
            }

            public void seatDoubleClicked(Seat seat) {
                selectSeat(seat);
            }

            public void seatMoved(Seat seat) {
            }
        });
        seatPanel.setBounds(20, 98, SeatLayoutPanel.WIDTH, SeatLayoutPanel.HEIGHT);
        panel.add(seatPanel);

        JLabel usedBox = new JLabel();
        usedBox.setOpaque(true);
        usedBox.setBackground(CafeColor.USED_SEAT);
        usedBox.setBorder(BorderFactory.createLineBorder(CafeColor.DARK_BROWN));
        usedBox.setBounds(22, 551, 16, 16);
        panel.add(usedBox);

        JLabel usedText = new JLabel("사용 중");
        usedText.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        usedText.setForeground(CafeColor.CREAM);
        usedText.setBounds(44, 548, 60, 22);
        panel.add(usedText);

        JLabel emptyBox = new JLabel();
        emptyBox.setOpaque(true);
        emptyBox.setBackground(CafeColor.LEAF_LIGHT);
        emptyBox.setBorder(BorderFactory.createLineBorder(CafeColor.DARK_BROWN));
        emptyBox.setBounds(112, 551, 16, 16);
        panel.add(emptyBox);

        JLabel emptyText = new JLabel("빈자리");
        emptyText.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        emptyText.setForeground(CafeColor.CREAM);
        emptyText.setBounds(134, 548, 60, 22);
        panel.add(emptyText);

        emptyCountLabel = new JLabel("빈자리 0 / 0");
        emptyCountLabel.setOpaque(true);
        emptyCountLabel.setBackground(CafeColor.LEAF);
        emptyCountLabel.setForeground(Color.WHITE);
        emptyCountLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        emptyCountLabel.setHorizontalAlignment(JLabel.CENTER);
        emptyCountLabel.setBounds(520, 545, 120, 28);
        panel.add(emptyCountLabel);

        JLabel menuTitle = new JLabel("메뉴");
        menuTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        menuTitle.setForeground(CafeColor.CREAM);
        menuTitle.setBounds(665, 70, 200, 25);
        panel.add(menuTitle);

        // 메뉴는 개수가 바뀌므로 스크롤 패널 안에 넣는다
        menuPanel = new JPanel();
        menuPanel.setLayout(null);
        menuPanel.setBackground(CafeColor.LIGHT_WOOD);
        JScrollPane menuScroll = new JScrollPane(menuPanel);
        menuScroll.setBorder(BorderFactory.createLineBorder(CafeColor.WOOD_LINE, 2));
        menuScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        menuScroll.getVerticalScrollBar().setUnitIncrement(16);
        menuScroll.setBounds(665, 98, 300, 200);
        panel.add(menuScroll);

        JLabel waitTitle = new JLabel("대기 중 주문");
        waitTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        waitTitle.setForeground(CafeColor.CREAM);
        waitTitle.setBounds(665, 312, 200, 25);
        panel.add(waitTitle);

        JPanel waitPanel = new JPanel();
        waitPanel.setLayout(null);
        waitPanel.setBackground(CafeColor.LIGHT_WOOD);
        waitPanel.setBorder(BorderFactory.createLineBorder(CafeColor.WOOD_LINE, 2));
        waitPanel.setBounds(665, 340, 300, 110);
        panel.add(waitPanel);

        waitText = new JLabel("");
        waitText.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        waitText.setForeground(CafeColor.SUB_TEXT);
        waitText.setBounds(15, 12, 250, 20);
        waitPanel.add(waitText);

        // 이미지: 시계 아이콘
        pickupLabel = new JLabel("", CafeApp.icon("clock.png"), JLabel.LEFT);
        pickupLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 24));
        pickupLabel.setForeground(CafeColor.LEAF_DARK);
        pickupLabel.setBounds(15, 36, 270, 35);
        waitPanel.add(pickupLabel);

        refreshText = new JLabel("");
        refreshText.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 11));
        refreshText.setForeground(CafeColor.SUB_TEXT);
        refreshText.setBounds(15, 78, 170, 20);
        waitPanel.add(refreshText);

        // 지금은 버튼으로 새로고침 (나중에 스레드로 30초마다 자동 새로고침)
        refreshButton = new JButton("새로고침");
        refreshButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        refreshButton.setBackground(CafeColor.PAPER);
        refreshButton.setForeground(CafeColor.TEXT);
        refreshButton.setFocusPainted(false);
        refreshButton.setBounds(195, 74, 90, 26);
        waitPanel.add(refreshButton);

        JLabel orderNotice = new JLabel("<html>앞에 밀린 주문의 제조 시간을 더해서<br>지금 주문하면 언제 받을지 알려드려요.</html>");
        orderNotice.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        orderNotice.setForeground(CafeColor.LIGHT_WOOD);
        orderNotice.setBounds(665, 458, 300, 40);
        panel.add(orderNotice);

        addEvents();
        cafeBox.setSelectedItem(cafe);
        showCafeInfo(cafe);
    }

    // 버튼 이벤트 연결
    private void addEvents() {
        logoutButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                logout();
            }
        });
        listButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new CafeListFrame(customer).setVisible(true);
            }
        });
        // 검사한 적이 있으면 결과를, 없으면 검사를 연다
        mbtiButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                if (customer.getMyType() == null) {
                    new MbtiTestFrame(customer).setVisible(true);
                } else {
                    new MbtiResultFrame(customer, customer.getMyType(), false).setVisible(true);
                }
            }
        });
        refreshButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                refreshScreen();
                restartRefreshThread();
            }
        });
        cafeBox.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Cafe selected = (Cafe) cafeBox.getSelectedItem();
                if (selected != null && selected != cafe) {
                    showCafeInfo(selected);
                }
            }
        });
    }

    // [10] showCafeInfo - 고른 카페의 자리, 메뉴, 주문을 보여준다
    void showCafeInfo(Cafe selected) {
        cafe = selected;
        title.setText(cafe.getName() + " · 손님");
        seatPanel.setCafe(cafe);
        countEmptySeat();
        showMenuInfo();
        showWaiting();
    }

    // [24][25][26] 앞에 밀린 주문 수, 대기시간, 픽업 예상 시각
    void showWaiting() {
        int count = cafe.showRemainingOrder();            // [26]
        long minutes = cafe.timeWaiting().toMinutes();    // [24]
        if (count == 0) {
            waitText.setText("앞에 밀린 주문이 없어요");
        } else {
            waitText.setText("앞에 " + count + "건 · 약 " + minutes + "분");
        }
        pickupLabel.setText(cafe.timePickup().format(DateTimeFormatter.ofPattern("HH:mm")) + " 픽업 예상");   // [25]
        refreshText.setText("확인 " + LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")));
    }

    // [20] showMenuInfo - 메뉴 이름과 가격을 보여준다
    void showMenuInfo() {
        menuPanel.removeAll();
        int i = 0;
        for (MenuItem item : cafe.getMenus()) {
            JLabel name = new JLabel(item.getName());
            name.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
            name.setForeground(CafeColor.TEXT);
            name.setBounds(15, 8 + i * 36, 150, 30);
            menuPanel.add(name);

            JLabel price = new JLabel(item.getPriceText());
            price.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
            price.setForeground(CafeColor.TEXT);
            price.setHorizontalAlignment(JLabel.RIGHT);
            price.setBounds(160, 8 + i * 36, 110, 30);
            menuPanel.add(price);
            i++;
        }
        if (i == 0) {
            JLabel none = new JLabel("등록된 메뉴가 없어요");
            none.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
            none.setForeground(CafeColor.SUB_TEXT);
            none.setBounds(15, 10, 250, 30);
            menuPanel.add(none);
        }
        menuPanel.setPreferredSize(new Dimension(270, 16 + Math.max(1, i) * 36));
        menuPanel.revalidate();
        menuPanel.repaint();
    }

    // 손님이 자리를 클릭했을 때
    void selectSeat(Seat seat) {
        try {
            notAvailableSeatWarning(seat);
            SoundPlayer.play(SoundPlayer.CLICK);
            String where = SeatLayoutPanel.isWindowSeat(seat) ? "창가" : "안쪽";
            JOptionPane.showMessageDialog(this, where + " " + seat.getName() + " 자리가 비어 있어요.\n"
                    + "도착하면 이 자리에 앉아 보세요!", "빈자리", JOptionPane.INFORMATION_MESSAGE);
        } catch (SeatOccupiedException e) {
            SoundPlayer.play(SoundPlayer.ERROR);
            JOptionPane.showMessageDialog(this, e.getMessage(), "사용 중인 자리", JOptionPane.WARNING_MESSAGE);
        }
    }

    // [19] notAvailableSeatWarning - 사용 중인 자리를 고르면 SeatOccupiedException 으로 경고한다
    void notAvailableSeatWarning(Seat seat) throws SeatOccupiedException {
        if (seat.isOccupied()) {
            throw new SeatOccupiedException("이미 사용 중인 자리예요.\n초록색 빈자리를 골라 주세요.");
        }
    }

    // [18] 빈자리 수 표시
    void countEmptySeat() {
        emptyCountLabel.setText("빈자리 " + cafe.countEmptySeat() + " / " + cafe.getSeats().size());
    }

    // [27] 새로고침 (스레드에서 30초마다 호출)
    public void refreshScreen() {
        seatPanel.showSeats();
        countEmptySeat();
        showMenuInfo();
        showWaiting();
    }

    public static void main(String[] args) {
        CafeApp.init();
        Customer sample = (Customer) CafeApp.users.findById("minseo");
        CustomerFrame frame = new CustomerFrame(sample, CafeApp.cafes.loadCafeList().get(0));
        frame.setVisible(true);
    }
}
