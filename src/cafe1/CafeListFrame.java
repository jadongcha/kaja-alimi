package cafe1;

import java.awt.*;
import java.awt.event.*;
import java.time.Duration;
import java.util.Vector;
import javax.swing.*;

// 사용자 로그인 -> [이 화면] -> 카페 고르면 CustomerFrame
// 왼쪽: 카페 MBTI (검사 시작 / 지난 결과) + 정렬·필터
// 오른쪽: 등록된 카페 목록 (빈자리, 대기시간, 유형 일치)
public class CafeListFrame extends BaseFrame {

    Customer customer;

    JLabel welcomeLabel;
    JButton logoutButton;

    JLabel myTypeText;
    JLabel myTypeLabel;
    JLabel nickname;
    JLabel mbtiDesc;
    JButton mbtiStartButton;
    JButton mbtiResultButton;

    JTextField searchField;
    JComboBox<String> sortBox;
    JCheckBox emptyOnlyCheck;
    JCheckBox myTypeOnlyCheck;

    JLabel listTitle;
    JPanel listPanel;
    JScrollPane listScroll;

    public CafeListFrame(Customer customer) {
        this.customer = customer;

        setTitle("카자 알리미 - 카페 목록");
        setSize(1000, 660);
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
        header.setBounds(0, 0, 1000, 55);
        panel.add(header);

        JLabel title = new JLabel("카자 알리미", CafeApp.icon("logo.png"), JLabel.LEFT);
        title.setIconTextGap(10);
        title.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        title.setForeground(CafeColor.CREAM);
        title.setBounds(15, 5, 300, 45);
        header.add(title);

        welcomeLabel = new JLabel(customer.getName() + " 님, 어디로 가볼까요?");
        welcomeLabel.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        welcomeLabel.setForeground(CafeColor.CREAM);
        welcomeLabel.setHorizontalAlignment(JLabel.RIGHT);
        welcomeLabel.setBounds(560, 12, 290, 32);
        header.add(welcomeLabel);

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

        // ===== 왼쪽 위: 카페 MBTI =====
        JLabel mbtiTitle = new JLabel("카페 MBTI");
        mbtiTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        mbtiTitle.setForeground(CafeColor.CREAM);
        mbtiTitle.setBounds(20, 70, 200, 25);
        panel.add(mbtiTitle);

        JPanel mbtiBox = new JPanel();
        mbtiBox.setLayout(null);
        mbtiBox.setBackground(CafeColor.LIGHT_WOOD);
        mbtiBox.setBorder(BorderFactory.createLineBorder(CafeColor.WOOD_LINE, 2));
        mbtiBox.setBounds(20, 98, 300, 250);
        panel.add(mbtiBox);

        myTypeText = new JLabel("나의 카페 유형");
        myTypeText.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        myTypeText.setForeground(CafeColor.SUB_TEXT);
        myTypeText.setBounds(20, 15, 260, 20);
        mbtiBox.add(myTypeText);

        myTypeLabel = new JLabel("");
        myTypeLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 38));
        myTypeLabel.setForeground(CafeColor.LEAF_DARK);
        myTypeLabel.setBounds(20, 35, 260, 48);
        mbtiBox.add(myTypeLabel);

        nickname = new JLabel("");
        nickname.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        nickname.setForeground(CafeColor.TEXT);
        nickname.setBounds(20, 85, 260, 22);
        mbtiBox.add(nickname);

        mbtiDesc = new JLabel("<html>몇 가지 질문에 답하면 나에게 맞는<br>카페 유형을 알려드려요.</html>");
        mbtiDesc.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        mbtiDesc.setForeground(CafeColor.SUB_TEXT);
        mbtiDesc.setBounds(20, 110, 260, 36);
        mbtiBox.add(mbtiDesc);

        // 이미지: 전구 아이콘
        mbtiStartButton = new JButton("카페 MBTI 검사하기", CafeApp.icon("mbti.png"));
        mbtiStartButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        mbtiStartButton.setBackground(CafeColor.LEAF);
        mbtiStartButton.setForeground(Color.WHITE);
        mbtiStartButton.setFocusPainted(false);
        mbtiStartButton.setBounds(20, 155, 260, 38);
        mbtiBox.add(mbtiStartButton);

        mbtiResultButton = new JButton("지난 결과 보기");
        mbtiResultButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        mbtiResultButton.setBackground(CafeColor.PAPER);
        mbtiResultButton.setForeground(CafeColor.TEXT);
        mbtiResultButton.setFocusPainted(false);
        mbtiResultButton.setBounds(20, 200, 260, 32);
        mbtiBox.add(mbtiResultButton);

        // ===== 왼쪽 아래: 찾기 · 정렬 =====
        JLabel filterTitle = new JLabel("찾기 · 정렬");
        filterTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        filterTitle.setForeground(CafeColor.CREAM);
        filterTitle.setBounds(20, 360, 200, 25);
        panel.add(filterTitle);

        JPanel filterBox = new JPanel();
        filterBox.setLayout(null);
        filterBox.setBackground(CafeColor.LIGHT_WOOD);
        filterBox.setBorder(BorderFactory.createLineBorder(CafeColor.WOOD_LINE, 2));
        filterBox.setBounds(20, 388, 300, 200);
        panel.add(filterBox);

        JLabel searchLabel = new JLabel("카페 이름");
        searchLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        searchLabel.setForeground(CafeColor.TEXT);
        searchLabel.setBounds(20, 12, 100, 20);
        filterBox.add(searchLabel);

        searchField = new JTextField();
        searchField.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        searchField.setBounds(20, 34, 260, 30);
        filterBox.add(searchField);

        JLabel sortLabel = new JLabel("정렬");
        sortLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        sortLabel.setForeground(CafeColor.TEXT);
        sortLabel.setBounds(20, 72, 100, 20);
        filterBox.add(sortLabel);

        String[] sorts = {"내 유형과 잘 맞는 순", "빈자리 많은 순", "대기시간 짧은 순"};
        sortBox = new JComboBox<String>(sorts);
        sortBox.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        sortBox.setBackground(CafeColor.PAPER);
        sortBox.setBounds(20, 94, 260, 30);
        filterBox.add(sortBox);

        emptyOnlyCheck = new JCheckBox("빈자리 있는 카페만");
        emptyOnlyCheck.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        emptyOnlyCheck.setForeground(CafeColor.TEXT);
        emptyOnlyCheck.setBackground(CafeColor.LIGHT_WOOD);
        emptyOnlyCheck.setBounds(16, 134, 260, 24);
        filterBox.add(emptyOnlyCheck);

        myTypeOnlyCheck = new JCheckBox("내 유형과 3글자 이상 일치");
        myTypeOnlyCheck.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        myTypeOnlyCheck.setForeground(CafeColor.TEXT);
        myTypeOnlyCheck.setBackground(CafeColor.LIGHT_WOOD);
        myTypeOnlyCheck.setBounds(16, 162, 260, 24);
        filterBox.add(myTypeOnlyCheck);

        // ===== 오른쪽: 카페 목록 =====
        listTitle = new JLabel("카페 목록");
        listTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        listTitle.setForeground(CafeColor.CREAM);
        listTitle.setBounds(345, 70, 400, 25);
        panel.add(listTitle);

        // 카페가 많아지면 스크롤되도록 JScrollPane 안에 넣음
        listPanel = new JPanel();
        listPanel.setLayout(null);
        listPanel.setBackground(CafeColor.LIGHT_WOOD);

        listScroll = new JScrollPane(listPanel);
        listScroll.setBorder(BorderFactory.createLineBorder(CafeColor.WOOD_LINE, 2));
        listScroll.getVerticalScrollBar().setUnitIncrement(16);
        listScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        listScroll.setBounds(345, 98, 620, 490);
        panel.add(listScroll);

        // ===== 이벤트 =====
        logoutButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                logout();
            }
        });
        mbtiStartButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new MbtiTestFrame(customer).setVisible(true);
            }
        });
        mbtiResultButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new MbtiResultFrame(customer, customer.getMyType(), false).setVisible(true);
            }
        });
        // 글자를 칠 때마다 바로 검색
        searchField.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                loadCafeList();
            }
        });
        sortBox.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                loadCafeList();
            }
        });
        ItemListener filterListener = new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
                loadCafeList();
            }
        };
        emptyOnlyCheck.addItemListener(filterListener);
        myTypeOnlyCheck.addItemListener(filterListener);

        showMyType();
        loadCafeList();
    }

    // 저장해 둔 카페 MBTI 결과를 왼쪽 위에 보여준다 (검사 전이면 안내 문구)
    void showMyType() {
        CafeType type = customer.getMyType();
        if (type == null) {
            myTypeText.setText("나의 카페 유형");
            myTypeLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
            myTypeLabel.setText("아직 검사 전이에요");
            nickname.setText("");
            mbtiDesc.setText("<html>몇 가지 질문에 답하면 나에게 맞는<br>카페 유형을 알려드려요.</html>");
            mbtiResultButton.setEnabled(false);
            myTypeOnlyCheck.setEnabled(false);
            myTypeOnlyCheck.setSelected(false);
        } else {
            String typeText = type.decideUserType();
            myTypeText.setText("나의 카페 유형 (" + customer.getTestDate() + " 검사)");
            myTypeLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 38));
            myTypeLabel.setText(typeText);
            nickname.setText(CafeType.getNickname(typeText));
            mbtiDesc.setText("<html>" + CafeType.getDescription(typeText) + "</html>");
            mbtiResultButton.setEnabled(true);
            myTypeOnlyCheck.setEnabled(true);
        }
    }

    // [7] loadCafeList - 등록된 카페 목록을 불러와 검색·필터·정렬한 뒤 카드로 보여준다
    void loadCafeList() {
        Vector<Cafe> cafes = CafeApp.cafes.loadCafeList();
        final String myType = customer.getMyType() == null ? null : customer.getMyType().decideUserType();
        String keyword = searchField.getText().trim();

        // 검색어와 체크박스로 거르기
        Vector<Cafe> result = new Vector<Cafe>();
        for (Cafe cafe : cafes) {
            if (!keyword.isEmpty() && !cafe.getName().contains(keyword)) continue;
            if (emptyOnlyCheck.isSelected() && cafe.countEmptySeat() == 0) continue;
            if (myTypeOnlyCheck.isSelected() && myType != null
                    && CafeType.countMatch(myType, cafe.getTypeText()) < 3) continue;
            result.add(cafe);
        }

        // 정렬 (수업 시간에 배운 람다식 사용)
        int sort = sortBox.getSelectedIndex();
        if (sort == 0 && myType != null) {
            // 일치하는 글자가 많은 순, 같으면 빈자리 많은 순
            result.sort((a, b) -> {
                int diff = CafeType.countMatch(myType, b.getTypeText()) - CafeType.countMatch(myType, a.getTypeText());
                if (diff != 0) return diff;
                return b.countEmptySeat() - a.countEmptySeat();
            });
        } else if (sort == 2) {
            result.sort((a, b) -> a.timeWaiting().compareTo(b.timeWaiting()));
        } else {
            result.sort((a, b) -> b.countEmptySeat() - a.countEmptySeat());
        }

        // 카드 다시 그리기
        listPanel.removeAll();
        for (int i = 0; i < result.size(); i++) {
            CafeCardPanel card = new CafeCardPanel(result.get(i), myType);
            card.setBounds(12, 12 + i * 118, 565, 106);
            listPanel.add(card);
        }
        if (result.isEmpty()) {
            JLabel none = new JLabel("조건에 맞는 카페가 없어요", JLabel.CENTER);
            none.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
            none.setForeground(CafeColor.SUB_TEXT);
            none.setBounds(12, 40, 565, 30);
            listPanel.add(none);
        }
        listTitle.setText("카페 목록 · " + result.size() + "곳");
        listPanel.setPreferredSize(new Dimension(590, 15 + Math.max(1, result.size()) * 118));
        listPanel.revalidate();
        listPanel.repaint();
    }

    // [10] showCafeInfo - 카페를 고르면 그 카페의 자리, 메뉴, 주문을 보여주는 손님 화면을 연다
    void showCafeInfo(Cafe cafe) {
        dispose();
        new CustomerFrame(customer, cafe).setVisible(true);
    }

    // [27] 새로고침 (나중에 스레드에서 부를 예정)
    public void refreshScreen() {
        loadCafeList();
    }

    // ===== 카페 카드 한 장 (패널 클래스) =====
    class CafeCardPanel extends JPanel {

        public CafeCardPanel(final Cafe cafe, String myType) {
            setLayout(null);
            setBackground(CafeColor.PAPER);

            String cafeType = cafe.getTypeText();
            int match = myType == null ? -1 : CafeType.countMatch(myType, cafeType);
            int empty = cafe.countEmptySeat();
            int all = cafe.getSeats().size();
            boolean full = empty == 0;

            if (match == 4) {
                setBorder(BorderFactory.createLineBorder(CafeColor.LEAF, 3)); // 내 유형과 똑같은 카페
            } else {
                setBorder(BorderFactory.createLineBorder(CafeColor.WOOD_LINE, 2));
            }

            // 이미지: 카페 아이콘
            JLabel icon = new JLabel(CafeApp.icon("cafe.png"));
            icon.setBounds(12, 10, 48, 48);
            add(icon);

            JLabel name = new JLabel(cafe.getName());
            name.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));
            name.setForeground(CafeColor.TEXT);
            name.setBounds(70, 10, 190, 25);
            add(name);

            JLabel type = new JLabel(match < 0 ? cafeType : cafeType + " · 일치 " + match + "/4");
            type.setOpaque(true);
            type.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
            type.setHorizontalAlignment(JLabel.CENTER);
            type.setBounds(270, 12, 140, 22);
            if (match == 4) {
                type.setBackground(CafeColor.LEAF);
            } else if (match >= 3) {
                type.setBackground(CafeColor.LEAF_LIGHT);
            } else {
                type.setBackground(CafeColor.LIGHT_WOOD);
            }
            type.setForeground(CafeColor.TEXT);
            add(type);

            Duration wait = cafe.timeWaiting();
            String waitText;
            if (cafe.showRemainingOrder() == 0) {
                waitText = "앞에 0건 · 바로 픽업 가능";
            } else {
                waitText = "앞에 " + cafe.showRemainingOrder() + "건 · 대기 약 " + wait.toMinutes() + "분 · "
                        + cafe.timePickup().format(java.time.format.DateTimeFormatter.ofPattern("HH:mm")) + " 픽업";
            }
            JLabel info = new JLabel(waitText);
            info.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
            info.setForeground(CafeColor.SUB_TEXT);
            info.setBounds(70, 38, 340, 20);
            add(info);

            JLabel seatText = new JLabel("빈자리");
            seatText.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
            seatText.setForeground(CafeColor.SUB_TEXT);
            seatText.setBounds(18, 72, 50, 20);
            add(seatText);

            JProgressBar seatBar = new JProgressBar(0, Math.max(1, all));
            seatBar.setValue(empty);
            seatBar.setForeground(CafeColor.LEAF);
            seatBar.setBackground(CafeColor.PAPER);
            seatBar.setBorder(BorderFactory.createLineBorder(CafeColor.WOOD_LINE));
            seatBar.setBounds(70, 76, 260, 12);
            add(seatBar);

            JLabel seatCount = new JLabel(full ? "만석" : empty + " / " + all);
            seatCount.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
            seatCount.setForeground(full ? CafeColor.ERROR : CafeColor.TEXT);
            seatCount.setBounds(340, 70, 70, 22);
            add(seatCount);

            JButton goButton = new JButton("보러 가기");
            goButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
            goButton.setFocusPainted(false);
            goButton.setBounds(428, 30, 120, 46);
            if (full) {
                goButton.setBackground(CafeColor.LIGHT_WOOD);
                goButton.setForeground(CafeColor.SUB_TEXT);
            } else {
                goButton.setBackground(CafeColor.LEAF);
                goButton.setForeground(Color.WHITE);
            }
            add(goButton);

            goButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    showCafeInfo(cafe);
                }
            });
        }
    }

    public static void main(String[] args) {
        CafeApp.init();
        Customer sample = (Customer) CafeApp.users.findById("minseo");
        CafeListFrame frame = new CafeListFrame(sample);
        frame.setVisible(true);
    }
}
