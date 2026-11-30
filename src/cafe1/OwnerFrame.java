package cafe1;

import java.awt.*;
import java.awt.event.*;
import java.time.format.DateTimeFormatter;
import java.util.Vector;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

// 가게(점주) 화면: 자리 배치 편집, 메뉴 관리, 대기 주문 처리
public class OwnerFrame extends BaseFrame {

    Owner owner;
    Cafe cafe;             // 지금 보고 있는 카페 (없으면 null)

    JLabel title;
    JComboBox<Cafe> cafeBox;
    JButton addCafeButton;
    JButton deleteCafeButton;
    JButton cafeInfoButton;
    JButton logoutButton;

    JComboBox<String> seatTypeBox;
    JButton addSeatButton;
    JButton deleteSeatButton;
    JButton saveSeatButton;
    SeatLayoutPanel seatPanel;
    JLabel emptyCount;

    JTable menuTable;
    DefaultTableModel menuModel;
    JTextField menuNameField;
    JTextField menuPriceField;
    JTextField menuTimeField;
    JButton menuAddButton;
    JButton menuEditButton;
    JButton menuDeleteButton;

    JButton orderTakeButton;
    JButton orderDoneButton;
    JPanel orderPanel;

    public OwnerFrame(Owner owner) {
        this.owner = owner;

        setTitle("카자 알리미 - 가게");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(CafeColor.BROWN);
        add(panel);

        // ===== 제목줄 =====
        JPanel header = new JPanel();
        header.setLayout(null);
        header.setBackground(CafeColor.DARK_BROWN);
        header.setBounds(0, 0, 1100, 55);
        panel.add(header);

        title = new JLabel("가게 관리", CafeApp.icon("logo.png"), JLabel.LEFT);
        title.setIconTextGap(10);
        title.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        title.setForeground(CafeColor.CREAM);
        title.setBounds(15, 5, 420, 45);
        header.add(title);

        // 매장 정보 (음악 크기, 콘센트 등 카페 MBTI용 환경) -> CafeInfoFrame
        cafeInfoButton = new JButton("매장 정보");
        cafeInfoButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        cafeInfoButton.setBackground(CafeColor.LIGHT_WOOD);
        cafeInfoButton.setForeground(CafeColor.TEXT);
        cafeInfoButton.setFocusPainted(false);
        cafeInfoButton.setBounds(455, 12, 95, 32);
        header.add(cafeInfoButton);

        JLabel cafeLabel = new JLabel("카페");
        cafeLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        cafeLabel.setForeground(CafeColor.CREAM);
        cafeLabel.setBounds(565, 15, 40, 25);
        header.add(cafeLabel);

        // 이 점주의 카페만 콤보박스에 넣는다 (Vector 사용)
        cafeBox = new JComboBox<Cafe>(new Vector<Cafe>());
        cafeBox.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        cafeBox.setBackground(CafeColor.LIGHT_WOOD);
        cafeBox.setBounds(600, 13, 140, 30);
        header.add(cafeBox);

        addCafeButton = new JButton("카페 추가");
        addCafeButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        addCafeButton.setBackground(CafeColor.LIGHT_WOOD);
        addCafeButton.setForeground(CafeColor.TEXT);
        addCafeButton.setFocusPainted(false);
        addCafeButton.setBounds(755, 12, 95, 32);
        header.add(addCafeButton);

        deleteCafeButton = new JButton("카페 삭제");
        deleteCafeButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        deleteCafeButton.setBackground(CafeColor.LIGHT_WOOD);
        deleteCafeButton.setForeground(CafeColor.TEXT);
        deleteCafeButton.setFocusPainted(false);
        deleteCafeButton.setBounds(858, 12, 95, 32);
        header.add(deleteCafeButton);

        logoutButton = new JButton("로그아웃");
        logoutButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        logoutButton.setBackground(CafeColor.LEAF);
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFocusPainted(false);
        logoutButton.setBounds(970, 12, 95, 32);
        header.add(logoutButton);

        JLabel line = new JLabel();
        line.setOpaque(true);
        line.setBackground(CafeColor.LEAF);
        line.setBounds(0, 55, 1100, 4);
        panel.add(line);

        // ===== 왼쪽: 자리 배치도 편집 =====
        JLabel seatTitle = new JLabel("자리 배치도 편집");
        seatTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        seatTitle.setForeground(CafeColor.CREAM);
        seatTitle.setBounds(20, 70, 200, 25);
        panel.add(seatTitle);

        String[] seatTypes = {"1인석", "2인 테이블", "4인 테이블", "소파석"};
        seatTypeBox = new JComboBox<String>(seatTypes);
        seatTypeBox.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        seatTypeBox.setBackground(CafeColor.LIGHT_WOOD);
        seatTypeBox.setBounds(20, 100, 130, 32);
        panel.add(seatTypeBox);

        addSeatButton = new JButton("+ 자리 추가");
        addSeatButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        addSeatButton.setBackground(CafeColor.LEAF);
        addSeatButton.setForeground(Color.WHITE);
        addSeatButton.setFocusPainted(false);
        addSeatButton.setBounds(160, 100, 115, 32);
        panel.add(addSeatButton);

        deleteSeatButton = new JButton("선택 삭제");
        deleteSeatButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        deleteSeatButton.setBackground(CafeColor.LIGHT_WOOD);
        deleteSeatButton.setForeground(CafeColor.TEXT);
        deleteSeatButton.setFocusPainted(false);
        deleteSeatButton.setBounds(285, 100, 100, 32);
        panel.add(deleteSeatButton);

        saveSeatButton = new JButton("배치 저장");
        saveSeatButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        saveSeatButton.setBackground(CafeColor.DARK_BROWN);
        saveSeatButton.setForeground(CafeColor.CREAM);
        saveSeatButton.setFocusPainted(false);
        saveSeatButton.setBounds(530, 100, 110, 32);
        panel.add(saveSeatButton);

        // 배치도 패널 (끌어서 옮기기 가능)
        seatPanel = new SeatLayoutPanel(true, new SeatListener() {
            public void seatClicked(Seat seat) {
                // 클릭하면 선택만 된다 (삭제할 자리 고르기)
            }

            public void seatDoubleClicked(Seat seat) {
                changeSeatState(seat);
            }

            public void seatMoved(Seat seat) {
                SoundPlayer.play(SoundPlayer.CLICK);
            }
        });
        seatPanel.setBounds(20, 142, SeatLayoutPanel.WIDTH, SeatLayoutPanel.HEIGHT);
        panel.add(seatPanel);

        JLabel usedBox = new JLabel();
        usedBox.setOpaque(true);
        usedBox.setBackground(CafeColor.USED_SEAT);
        usedBox.setBorder(BorderFactory.createLineBorder(CafeColor.DARK_BROWN));
        usedBox.setBounds(22, 597, 16, 16);
        panel.add(usedBox);

        JLabel usedText = new JLabel("사용 중");
        usedText.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        usedText.setForeground(CafeColor.CREAM);
        usedText.setBounds(44, 594, 60, 22);
        panel.add(usedText);

        JLabel emptyBox = new JLabel();
        emptyBox.setOpaque(true);
        emptyBox.setBackground(CafeColor.LEAF_LIGHT);
        emptyBox.setBorder(BorderFactory.createLineBorder(CafeColor.DARK_BROWN));
        emptyBox.setBounds(112, 597, 16, 16);
        panel.add(emptyBox);

        JLabel emptyText = new JLabel("빈자리");
        emptyText.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        emptyText.setForeground(CafeColor.CREAM);
        emptyText.setBounds(134, 594, 60, 22);
        panel.add(emptyText);

        JLabel help = new JLabel("끌어서 옮기기 · 클릭 선택 · 더블클릭 사용 중/빈자리 전환");
        help.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 11));
        help.setForeground(CafeColor.LIGHT_WOOD);
        help.setBounds(200, 594, 310, 22);
        panel.add(help);

        emptyCount = new JLabel("빈자리 0 / 0");
        emptyCount.setOpaque(true);
        emptyCount.setBackground(CafeColor.LEAF);
        emptyCount.setForeground(Color.WHITE);
        emptyCount.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        emptyCount.setHorizontalAlignment(JLabel.CENTER);
        emptyCount.setBounds(520, 591, 120, 28);
        panel.add(emptyCount);

        // ===== 오른쪽: 메뉴 관리 =====
        JLabel menuTitle = new JLabel("메뉴 관리");
        menuTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        menuTitle.setForeground(CafeColor.CREAM);
        menuTitle.setBounds(665, 70, 200, 25);
        panel.add(menuTitle);

        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(null);
        menuPanel.setBackground(CafeColor.LIGHT_WOOD);
        menuPanel.setBorder(BorderFactory.createLineBorder(CafeColor.WOOD_LINE, 2));
        menuPanel.setBounds(665, 100, 400, 300);
        panel.add(menuPanel);

        // 표 안을 직접 고치지 못하게 하고, 아래 입력칸으로만 수정한다
        String[] columns = {"메뉴", "가격(원)", "제조(분)"};
        menuModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        menuTable = new JTable(menuModel);
        menuTable.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        menuTable.setRowHeight(24);
        menuTable.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        menuTable.setSelectionBackground(CafeColor.LEAF_LIGHT);
        menuTable.setSelectionForeground(CafeColor.TEXT);
        menuTable.getTableHeader().setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        menuTable.getTableHeader().setBackground(CafeColor.DARK_BROWN);
        menuTable.getTableHeader().setForeground(CafeColor.CREAM);
        menuTable.getTableHeader().setReorderingAllowed(false);
        JScrollPane scroll = new JScrollPane(menuTable);
        scroll.setBounds(15, 15, 370, 150);
        menuPanel.add(scroll);

        JLabel nameLabel = new JLabel("이름");
        nameLabel.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        nameLabel.setForeground(CafeColor.TEXT);
        nameLabel.setBounds(15, 172, 100, 20);
        menuPanel.add(nameLabel);

        JLabel priceLabel = new JLabel("가격");
        priceLabel.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        priceLabel.setForeground(CafeColor.TEXT);
        priceLabel.setBounds(175, 172, 100, 20);
        menuPanel.add(priceLabel);

        JLabel timeLabel = new JLabel("제조(분)");
        timeLabel.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        timeLabel.setForeground(CafeColor.TEXT);
        timeLabel.setBounds(295, 172, 100, 20);
        menuPanel.add(timeLabel);

        menuNameField = new JTextField();
        menuNameField.setBounds(15, 192, 150, 30);
        menuPanel.add(menuNameField);

        menuPriceField = new JTextField();
        menuPriceField.setBounds(175, 192, 110, 30);
        menuPanel.add(menuPriceField);

        menuTimeField = new JTextField();
        menuTimeField.setBounds(295, 192, 90, 30);
        menuPanel.add(menuTimeField);

        menuAddButton = new JButton("추가");
        menuAddButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        menuAddButton.setBackground(CafeColor.LEAF);
        menuAddButton.setForeground(Color.WHITE);
        menuAddButton.setFocusPainted(false);
        menuAddButton.setBounds(15, 240, 115, 40);
        menuPanel.add(menuAddButton);

        menuEditButton = new JButton("수정");
        menuEditButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        menuEditButton.setBackground(CafeColor.LIGHT_WOOD);
        menuEditButton.setForeground(CafeColor.TEXT);
        menuEditButton.setFocusPainted(false);
        menuEditButton.setBounds(140, 240, 115, 40);
        menuPanel.add(menuEditButton);

        menuDeleteButton = new JButton("삭제");
        menuDeleteButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        menuDeleteButton.setBackground(CafeColor.LIGHT_WOOD);
        menuDeleteButton.setForeground(CafeColor.TEXT);
        menuDeleteButton.setFocusPainted(false);
        menuDeleteButton.setBounds(265, 240, 120, 40);
        menuPanel.add(menuDeleteButton);

        // ===== 오른쪽: 대기 주문 =====
        JLabel orderTitle = new JLabel("대기 주문");
        orderTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        orderTitle.setForeground(CafeColor.CREAM);
        orderTitle.setBounds(665, 412, 200, 25);
        panel.add(orderTitle);

        // 메뉴 표에서 고른 메뉴(Ctrl+클릭으로 여러 개)로 새 주문을 받는다
        orderTakeButton = new JButton("주문 받기");
        orderTakeButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        orderTakeButton.setBackground(CafeColor.LIGHT_WOOD);
        orderTakeButton.setForeground(CafeColor.TEXT);
        orderTakeButton.setFocusPainted(false);
        orderTakeButton.setBounds(855, 408, 100, 28);
        panel.add(orderTakeButton);

        // 맨 앞 주문(제조 중)을 완료로 바꾸고 다음 주문을 제조 중으로
        orderDoneButton = new JButton("제조 완료");
        orderDoneButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        orderDoneButton.setBackground(CafeColor.LEAF);
        orderDoneButton.setForeground(Color.WHITE);
        orderDoneButton.setFocusPainted(false);
        orderDoneButton.setBounds(965, 408, 100, 28);
        panel.add(orderDoneButton);

        orderPanel = new JPanel();
        orderPanel.setLayout(null);
        orderPanel.setBackground(CafeColor.LIGHT_WOOD);
        orderPanel.setBorder(BorderFactory.createLineBorder(CafeColor.WOOD_LINE, 2));
        orderPanel.setBounds(665, 440, 400, 175);
        panel.add(orderPanel);

        JLabel orderHelp = new JLabel("메뉴 표에서 고르고(Ctrl+클릭 여러 개) [주문 받기]");
        orderHelp.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 11));
        orderHelp.setForeground(CafeColor.LIGHT_WOOD);
        orderHelp.setBounds(665, 618, 400, 20);
        panel.add(orderHelp);

        addEvents();
        loadOwnerCafes(null);
    }

    // 버튼 이벤트 연결
    private void addEvents() {
        logoutButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                logout();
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
        addCafeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new CafeInfoFrame(owner, null, OwnerFrame.this).setVisible(true);
            }
        });
        cafeInfoButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new CafeInfoFrame(owner, cafe, OwnerFrame.this).setVisible(true);
            }
        });
        deleteCafeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                deleteCafeList();
            }
        });
        addSeatButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addSeat();
            }
        });
        deleteSeatButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                deleteSeat();
            }
        });
        saveSeatButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                saveSeat();
            }
        });
        // 표에서 메뉴를 고르면 입력칸에 채워 준다
        menuTable.getSelectionModel().addListSelectionListener(e -> {
            int row = menuTable.getSelectedRow();
            if (row >= 0 && cafe != null && row < cafe.getMenus().size()) {
                MenuItem item = cafe.getMenus().get(row);
                menuNameField.setText(item.getName());
                menuPriceField.setText("" + item.getPrice());
                menuTimeField.setText("" + item.getPrepMinutes());
            }
        });
        menuAddButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addMenu();
            }
        });
        menuEditButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updateMenu();
            }
        });
        menuDeleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                deleteMenu();
            }
        });
        orderTakeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                takeOrder();
            }
        });
        orderDoneButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                finishOrder();
            }
        });
    }

    // 이 점주의 카페 목록을 콤보박스에 다시 넣고, select 카페(없으면 첫 카페)를 보여준다
    void loadOwnerCafes(Cafe select) {
        Vector<Cafe> myCafes = CafeApp.cafes.loadCafeList(owner.getId());
        cafeBox.removeAllItems();
        for (Cafe c : myCafes) {
            cafeBox.addItem(c);
        }
        cafe = null;
        if (myCafes.isEmpty()) {
            showCafeInfo(null);
        } else {
            Cafe target = (select != null && myCafes.contains(select)) ? select : myCafes.get(0);
            cafeBox.setSelectedItem(target);
            showCafeInfo(target);
        }
    }

    // [10] showCafeInfo - 고른 카페의 자리, 메뉴, 주문을 보여준다
    void showCafeInfo(Cafe selected) {
        cafe = selected;
        boolean hasCafe = cafe != null;
        title.setText(hasCafe ? cafe.getName() + " · 가게 관리" : owner.getName() + " · 가게 관리");
        seatPanel.setCafe(cafe);
        addSeatButton.setEnabled(hasCafe);
        deleteSeatButton.setEnabled(hasCafe);
        saveSeatButton.setEnabled(hasCafe);
        cafeInfoButton.setEnabled(hasCafe);
        deleteCafeButton.setEnabled(hasCafe);
        menuAddButton.setEnabled(hasCafe);
        menuEditButton.setEnabled(hasCafe);
        menuDeleteButton.setEnabled(hasCafe);
        orderTakeButton.setEnabled(hasCafe);
        orderDoneButton.setEnabled(hasCafe);
        countEmptySeat();
        showMenuInfo();
        showOrders();
    }

    // 대기 주문 목록 (앞에서 3건) + 남은 주문 수 + 픽업 예상 시각
    void showOrders() {
        orderPanel.removeAll();
        if (cafe == null) {
            orderPanel.repaint();
            return;
        }
        int i = 0;
        for (Order order : cafe.getOrders()) {
            if (i == 3) break;
            int y = 12 + i * 36;

            JLabel no = new JLabel(order.getOrderNo());
            no.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
            no.setForeground(CafeColor.TEXT);
            no.setBounds(15, y, 60, 30);
            orderPanel.add(no);

            JLabel item = new JLabel(order.getItemText());
            item.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
            item.setForeground(CafeColor.TEXT);
            item.setToolTipText(order.getItemText());
            item.setBounds(80, y, 170, 30);
            orderPanel.add(item);

            JLabel time = new JLabel(order.getTimeText());
            time.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
            time.setForeground(CafeColor.SUB_TEXT);
            time.setBounds(255, y, 50, 30);
            orderPanel.add(time);

            JLabel state = new JLabel(order.getStatus());
            state.setOpaque(true);
            state.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
            state.setHorizontalAlignment(JLabel.CENTER);
            state.setBounds(315, y + 4, 70, 22);
            if (order.getStatus().equals(Order.MAKING)) {
                state.setBackground(CafeColor.LEAF);
            } else {
                state.setBackground(CafeColor.PAPER);
            }
            state.setForeground(CafeColor.TEXT);
            orderPanel.add(state);
            i++;
        }
        if (i == 0) {
            JLabel none = new JLabel("대기 중인 주문이 없어요");
            none.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
            none.setForeground(CafeColor.SUB_TEXT);
            none.setBounds(15, 12, 300, 30);
            orderPanel.add(none);
        }

        int remainCount = cafe.showRemainingOrder();
        String more = remainCount > 3 ? " (외 " + (remainCount - 3) + "건)" : "";
        JLabel remain = new JLabel("남은 주문 " + remainCount + "건 · 약 " + cafe.timeWaiting().toMinutes() + "분" + more);
        remain.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        remain.setForeground(CafeColor.SUB_TEXT);
        remain.setBounds(15, 130, 220, 30);
        orderPanel.add(remain);

        JLabel pickup = new JLabel(cafe.timePickup().format(DateTimeFormatter.ofPattern("HH:mm")) + " 픽업 예상");
        pickup.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        pickup.setForeground(CafeColor.LEAF_DARK);
        pickup.setHorizontalAlignment(JLabel.RIGHT);
        pickup.setBounds(210, 130, 175, 30);
        orderPanel.add(pickup);

        orderPanel.revalidate();
        orderPanel.repaint();
    }

    // 메뉴 표에서 고른 메뉴들로 새 주문을 받는다
    void takeOrder() {
        int[] rows = menuTable.getSelectedRows();
        if (rows.length == 0) {
            SoundPlayer.play(SoundPlayer.ERROR);
            JOptionPane.showMessageDialog(this, "주문할 메뉴를 메뉴 표에서 먼저 고르세요.\n(Ctrl 을 누르고 클릭하면 여러 개)",
                    "주문 받기", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Vector<MenuItem> items = new Vector<MenuItem>();
        for (int row : rows) {
            items.add(cafe.getMenus().get(row));
        }
        Order order = cafe.addOrder("매장 손님", items);
        clearMenuFields();
        showOrders();
        CafeApp.save();
        SoundPlayer.play(SoundPlayer.DING);
        JOptionPane.showMessageDialog(this, order.getOrderNo() + " 주문: " + order.getItemText() + "\n"
                + cafe.timePickup().format(DateTimeFormatter.ofPattern("HH:mm")) + " 픽업 예상",
                "주문 받기", JOptionPane.INFORMATION_MESSAGE);
    }

    // 맨 앞 주문 제조 완료
    void finishOrder() {
        Order done = cafe.finishOrder();
        if (done == null) {
            SoundPlayer.play(SoundPlayer.ERROR);
            JOptionPane.showMessageDialog(this, "대기 중인 주문이 없어요.", "제조 완료", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        showOrders();
        CafeApp.save();
        SoundPlayer.play(SoundPlayer.DING);
    }

    // [9] deleteCafeList - 카페를 목록에서 삭제 (확인창)
    void deleteCafeList() {
        String message = cafe.getName() + " 카페를 삭제할까요?\n자리 " + cafe.getSeats().size() + "개, 메뉴 "
                + cafe.getMenus().size() + "개, 대기 주문 " + cafe.showRemainingOrder() + "건도 함께 지워지고 되돌릴 수 없어요.";
        int answer = JOptionPane.showConfirmDialog(this, message, "카페 삭제", JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
        if (answer != JOptionPane.YES_OPTION) return;
        CafeApp.cafes.deleteCafeList(cafe.getName());
        CafeApp.save();
        SoundPlayer.play(SoundPlayer.CLICK);
        loadOwnerCafes(null);
    }

    // [11] addSeat - 추가 버튼을 누르면 새 자리 박스를 만든다
    void addSeat() {
        Seat seat;
        switch (seatTypeBox.getSelectedIndex()) {
            case 0: seat = new SingleSeat(0, 0); break;
            case 1: seat = new TableSeat(0, 0, 2); break;
            case 2: seat = new TableSeat(0, 0, 4); break;
            default: seat = new SofaSeat(0, 0); break;
        }
        Point spot = seatPanel.findEmptySpot(seat);
        if (spot == null) {
            SoundPlayer.play(SoundPlayer.ERROR);
            JOptionPane.showMessageDialog(this, "배치도에 빈 공간이 없어요.\n다른 자리를 옮기거나 지운 뒤 추가해 주세요.",
                    "자리 추가", JOptionPane.WARNING_MESSAGE);
            return;
        }
        seat.setLocation(spot.x, spot.y);
        cafe.getSeats().add(seat);
        seatPanel.showSeats();
        countEmptySeat();
        SoundPlayer.play(SoundPlayer.CLICK);
    }

    // [15] deleteSeat - 선택한 자리를 삭제한다. 사용 중인 자리는 삭제할 수 없다
    void deleteSeat() {
        Seat seat = seatPanel.getSelected();
        if (seat == null) {
            JOptionPane.showMessageDialog(this, "삭제할 자리를 먼저 클릭해 주세요.", "자리 삭제",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        try {
            if (seat.isOccupied()) {
                throw new SeatOccupiedException("사용 중인 자리는 삭제할 수 없어요.\n더블클릭해서 빈자리로 바꾼 뒤 삭제해 주세요.");
            }
            cafe.getSeats().remove(seat);
            seatPanel.setCafe(cafe);
            countEmptySeat();
            SoundPlayer.play(SoundPlayer.CLICK);
        } catch (SeatOccupiedException e) {
            SoundPlayer.play(SoundPlayer.ERROR);
            JOptionPane.showMessageDialog(this, e.getMessage(), "자리 삭제", JOptionPane.WARNING_MESSAGE);
        }
    }

    // [16] saveSeat - 저장 버튼을 누르면 자리 배치를 저장한다
    void saveSeat() {
        CafeApp.save();
        SoundPlayer.play(SoundPlayer.DING);
        JOptionPane.showMessageDialog(this, "자리 배치를 저장했어요.", "배치 저장", JOptionPane.INFORMATION_MESSAGE);
    }

    // [17] changeSeatState - 자리를 (더블)클릭하면 사용 중 / 비어 있음을 바꾼다
    void changeSeatState(Seat seat) {
        seat.setOccupied(!seat.isOccupied());
        seatPanel.refreshBorders();
        countEmptySeat();
        SoundPlayer.play(SoundPlayer.CLICK);
    }

    // [18] countEmptySeat - 빈자리 수를 세어 보여준다
    void countEmptySeat() {
        if (cafe == null) {
            emptyCount.setText("빈자리 0 / 0");
        } else {
            emptyCount.setText("빈자리 " + cafe.countEmptySeat() + " / " + cafe.getSeats().size());
        }
    }

    // [20] showMenuInfo - 메뉴 이름, 가격, 제조 시간을 표에 보여준다
    void showMenuInfo() {
        menuModel.setRowCount(0);
        if (cafe == null) return;
        for (MenuItem item : cafe.getMenus()) {
            menuModel.addRow(new Object[] {item.getName(), item.getPrice(), item.getPrepMinutes()});
        }
    }

    // 입력칸 값을 읽어 메뉴로 만든다. 잘못 입력했으면 메시지를 띄우고 null
    // 가격과 제조 시간은 숫자만 받는다
    private MenuItem readMenuFields() {
        String name = menuNameField.getText().trim();
        if (name.isEmpty()) {
            showMenuError("메뉴 이름을 입력하세요.");
            return null;
        }
        if (name.contains("|") || name.contains(",") || name.contains(":")) {
            showMenuError("메뉴 이름에 | , : 는 쓸 수 없어요.");
            return null;
        }
        try {
            int price = Integer.parseInt(menuPriceField.getText().trim());
            int time = Integer.parseInt(menuTimeField.getText().trim());
            if (price <= 0 || time <= 0) {
                showMenuError("가격과 제조 시간은 0보다 커야 해요.");
                return null;
            }
            if (time > 60) {
                showMenuError("제조 시간은 60분 이하로 입력하세요.");
                return null;
            }
            return new MenuItem(name, price, time);
        } catch (NumberFormatException e) {
            showMenuError("가격과 제조 시간은 숫자만 입력하세요.");
            return null;
        }
    }

    private void showMenuError(String message) {
        SoundPlayer.play(SoundPlayer.ERROR);
        JOptionPane.showMessageDialog(this, message, "메뉴", JOptionPane.WARNING_MESSAGE);
    }

    private void clearMenuFields() {
        menuNameField.setText("");
        menuPriceField.setText("");
        menuTimeField.setText("");
        menuTable.clearSelection();
    }

    // [21] addMenu - 메뉴를 추가한다
    void addMenu() {
        MenuItem item = readMenuFields();
        if (item == null) return;
        if (cafe.findMenu(item.getName()) != null) {
            showMenuError("이미 있는 메뉴예요. 수정하려면 표에서 고른 뒤 [수정]을 누르세요.");
            return;
        }
        cafe.getMenus().add(item);
        showMenuInfo();
        clearMenuFields();
        CafeApp.save();
        SoundPlayer.play(SoundPlayer.CLICK);
    }

    // [22] updateMenu - 표에서 고른 메뉴를 입력칸 값으로 수정한다
    void updateMenu() {
        int row = menuTable.getSelectedRow();
        if (row < 0) {
            showMenuError("수정할 메뉴를 표에서 먼저 고르세요.");
            return;
        }
        MenuItem input = readMenuFields();
        if (input == null) return;
        MenuItem item = cafe.getMenus().get(row);
        MenuItem same = cafe.findMenu(input.getName());
        if (same != null && same != item) {
            showMenuError("같은 이름의 메뉴가 이미 있어요.");
            return;
        }
        item.setName(input.getName());
        item.setPrice(input.getPrice());
        item.setPrepMinutes(input.getPrepMinutes());
        showMenuInfo();
        clearMenuFields();
        CafeApp.save();
        SoundPlayer.play(SoundPlayer.CLICK);
    }

    // [23] deleteMenu - 표에서 고른 메뉴를 삭제한다
    void deleteMenu() {
        int row = menuTable.getSelectedRow();
        if (row < 0) {
            showMenuError("삭제할 메뉴를 표에서 먼저 고르세요.");
            return;
        }
        MenuItem item = cafe.getMenus().get(row);
        int answer = JOptionPane.showConfirmDialog(this, item.getName() + " 메뉴를 삭제할까요?", "메뉴 삭제",
                JOptionPane.YES_NO_OPTION);
        if (answer != JOptionPane.YES_OPTION) return;
        cafe.getMenus().remove(row);
        showMenuInfo();
        clearMenuFields();
        CafeApp.save();
        SoundPlayer.play(SoundPlayer.CLICK);
    }

    // [27] 새로고침 (나중에 스레드에서 부를 예정)
    public void refreshScreen() {
        seatPanel.showSeats();
        countEmptySeat();
        showMenuInfo();
        showOrders();
    }

    public static void main(String[] args) {
        CafeApp.init();
        OwnerFrame frame = new OwnerFrame((Owner) CafeApp.users.findById("bake_owner"));
        frame.setVisible(true);
    }
}
