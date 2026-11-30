package cafe1;

import java.awt.*;
import javax.swing.*;

// 사용자 로그인 -> [이 화면] -> 카페 고르면 CustomerFrame
// 왼쪽: 카페 MBTI (검사 시작 / 지난 결과) + 정렬·필터
// 오른쪽: 등록된 카페 목록 (빈자리, 대기시간, 유형 일치)
public class CafeListFrame extends JFrame {

    JLabel welcomeLabel;
    JButton logoutButton;

    JLabel myTypeLabel;
    JButton mbtiStartButton;
    JButton mbtiResultButton;

    JTextField searchField;
    JComboBox<String> sortBox;
    JCheckBox emptyOnlyCheck;
    JCheckBox myTypeOnlyCheck;

    JPanel listPanel;
    JButton[] goButtons;

    // 로그인한 계정으로 화면 열기 (기능은 다음 브랜치에서 연결)
    public CafeListFrame(Customer customer) {
        this();
    }

    public CafeListFrame() {
        setTitle("카자 알리미 - 카페 목록");
        setSize(1000, 660);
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
        header.setBounds(0, 0, 1000, 55);
        panel.add(header);

        JLabel title = new JLabel("카자 알리미");
        title.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        title.setBounds(20, 12, 300, 30);
        header.add(title);

        welcomeLabel = new JLabel("minseo 님, 어디로 가볼까요?");
        welcomeLabel.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        welcomeLabel.setForeground(Color.WHITE);
        welcomeLabel.setHorizontalAlignment(JLabel.RIGHT);
        welcomeLabel.setBounds(560, 12, 290, 32);
        header.add(welcomeLabel);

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

        // ===== 왼쪽 위: 카페 MBTI =====
        JLabel mbtiTitle = new JLabel("카페 MBTI");
        mbtiTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        mbtiTitle.setForeground(Color.WHITE);
        mbtiTitle.setBounds(20, 70, 200, 25);
        panel.add(mbtiTitle);

        JPanel mbtiBox = new JPanel();
        mbtiBox.setLayout(null);
        mbtiBox.setBackground(Color.LIGHT_GRAY);
        mbtiBox.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
        mbtiBox.setBounds(20, 98, 300, 250);
        panel.add(mbtiBox);

        JLabel myTypeText = new JLabel("나의 카페 유형 (11/20 검사)");
        myTypeText.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        myTypeText.setForeground(Color.DARK_GRAY);
        myTypeText.setBounds(20, 15, 260, 20);
        mbtiBox.add(myTypeText);

        // 검사 결과를 저장해 두고 다음 로그인 때 보여줌 (기획 36번)
        // 검사한 적이 없으면 "아직 검사 전이에요" 로 바꿔서 보여주면 됨
        myTypeLabel = new JLabel("default");
        myTypeLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 38));
        myTypeLabel.setForeground(Color.BLACK);
        myTypeLabel.setBounds(20, 35, 200, 48);
        mbtiBox.add(myTypeLabel);

        JLabel nickname = new JLabel("default");
        nickname.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        nickname.setForeground(Color.BLACK);
        nickname.setBounds(20, 85, 200, 22);
        mbtiBox.add(nickname);

        JLabel mbtiDesc = new JLabel("<html>몇 가지 질문에 답하면 나에게 맞는<br>카페 유형을 알려드려요.</html>");
        mbtiDesc.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        mbtiDesc.setForeground(Color.DARK_GRAY);
        mbtiDesc.setBounds(20, 110, 260, 36);
        mbtiBox.add(mbtiDesc);

        mbtiStartButton = new JButton("카페 MBTI 검사하기");
        mbtiStartButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        mbtiStartButton.setBackground(Color.ORANGE);
        mbtiStartButton.setForeground(Color.BLACK);
        mbtiStartButton.setFocusPainted(false);
        mbtiStartButton.setBounds(20, 155, 260, 38);
        mbtiBox.add(mbtiStartButton);

        mbtiResultButton = new JButton("지난 결과 보기");
        mbtiResultButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        mbtiResultButton.setBackground(Color.WHITE);
        mbtiResultButton.setForeground(Color.BLACK);
        mbtiResultButton.setFocusPainted(false);
        mbtiResultButton.setBounds(20, 200, 260, 32);
        mbtiBox.add(mbtiResultButton);

        // ===== 왼쪽 아래: 찾기 · 정렬 =====
        JLabel filterTitle = new JLabel("찾기 · 정렬");
        filterTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        filterTitle.setForeground(Color.WHITE);
        filterTitle.setBounds(20, 360, 200, 25);
        panel.add(filterTitle);

        JPanel filterBox = new JPanel();
        filterBox.setLayout(null);
        filterBox.setBackground(Color.LIGHT_GRAY);
        filterBox.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
        filterBox.setBounds(20, 388, 300, 200);
        panel.add(filterBox);

        JLabel searchLabel = new JLabel("카페 이름");
        searchLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        searchLabel.setForeground(Color.BLACK);
        searchLabel.setBounds(20, 12, 100, 20);
        filterBox.add(searchLabel);

        searchField = new JTextField();
        searchField.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        searchField.setBounds(20, 34, 260, 30);
        filterBox.add(searchField);

        JLabel sortLabel = new JLabel("정렬");
        sortLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        sortLabel.setForeground(Color.BLACK);
        sortLabel.setBounds(20, 72, 100, 20);
        filterBox.add(sortLabel);

        String[] sorts = {"내 유형과 잘 맞는 순", "빈자리 많은 순", "대기시간 짧은 순"};
        sortBox = new JComboBox<String>(sorts);
        sortBox.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        sortBox.setBackground(Color.WHITE);
        sortBox.setBounds(20, 94, 260, 30);
        filterBox.add(sortBox);

        emptyOnlyCheck = new JCheckBox("빈자리 있는 카페만");
        emptyOnlyCheck.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        emptyOnlyCheck.setForeground(Color.BLACK);
        emptyOnlyCheck.setBackground(Color.LIGHT_GRAY);
        emptyOnlyCheck.setSelected(true);
        emptyOnlyCheck.setBounds(16, 134, 260, 24);
        filterBox.add(emptyOnlyCheck);

        myTypeOnlyCheck = new JCheckBox("내 유형과 3글자 이상 일치");
        myTypeOnlyCheck.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        myTypeOnlyCheck.setForeground(Color.BLACK);
        myTypeOnlyCheck.setBackground(Color.LIGHT_GRAY);
        myTypeOnlyCheck.setBounds(16, 162, 260, 24);
        filterBox.add(myTypeOnlyCheck);

        // ===== 오른쪽: 카페 목록 =====
        String[] cafeNames = {"더베이크", "북카페 쉼표", "카페 오늘", "모퉁이 로스터리"};
        String[] cafeTypes = {"default", "default", "default", "default"};
        int[] match = {4, 3, 3, 0};
        String[] waitInfos = {
            "앞에 2건 · 대기 약 6분 · 14:26 픽업",
            "앞에 1건 · 대기 약 4분 · 14:24 픽업",
            "앞에 4건 · 대기 약 12분 · 14:32 픽업",
            "앞에 0건 · 바로 픽업 가능"
        };
        int[] emptySeats = {5, 3, 1, 0};
        int[] allSeats = {12, 10, 8, 14};

        JLabel listTitle = new JLabel("카페 목록 · " + cafeNames.length + "곳");
        listTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        listTitle.setForeground(Color.WHITE);
        listTitle.setBounds(345, 70, 300, 25);
        panel.add(listTitle);

        // 카페가 많아지면 스크롤되도록 JScrollPane 안에 넣음
        listPanel = new JPanel();
        listPanel.setLayout(null);
        listPanel.setBackground(Color.LIGHT_GRAY);
        listPanel.setPreferredSize(new Dimension(590, 15 + cafeNames.length * 118));

        JScrollPane listScroll = new JScrollPane(listPanel);
        listScroll.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
        listScroll.getVerticalScrollBar().setUnitIncrement(16);
        listScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        listScroll.setBounds(345, 98, 620, 490);
        panel.add(listScroll);

        goButtons = new JButton[cafeNames.length];

        for (int i = 0; i < cafeNames.length; i++) {
            boolean full = emptySeats[i] == 0;

            JPanel card = new JPanel();
            card.setLayout(null);
            card.setBackground(Color.WHITE);
            card.setBounds(12, 12 + i * 118, 565, 106);
            if (i == 0) {
                card.setBorder(BorderFactory.createLineBorder(Color.ORANGE, 3)); // 제일 잘 맞는 카페
            } else {
                card.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
            }
            listPanel.add(card);

            JLabel name = new JLabel(cafeNames[i]);
            name.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));
            name.setForeground(Color.BLACK);
            name.setBounds(18, 10, 200, 25);
            card.add(name);

            JLabel type = new JLabel(cafeTypes[i] + " · 일치 " + match[i] + "/4");
            type.setOpaque(true);
            type.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
            type.setHorizontalAlignment(JLabel.CENTER);
            type.setBounds(220, 12, 130, 22);
            if (match[i] == 4) {
                type.setBackground(Color.ORANGE);
                type.setForeground(Color.BLACK);
            } else if (match[i] >= 3) {
                type.setBackground(Color.GREEN);
                type.setForeground(Color.BLACK);
            } else {
                type.setBackground(Color.WHITE);
                type.setForeground(Color.BLACK);
            }
            card.add(type);

            JLabel info = new JLabel(waitInfos[i]);
            info.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
            info.setForeground(Color.DARK_GRAY);
            info.setBounds(18, 40, 400, 20);
            card.add(info);

            JLabel seatText = new JLabel("빈자리");
            seatText.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
            seatText.setForeground(Color.DARK_GRAY);
            seatText.setBounds(18, 72, 50, 20);
            card.add(seatText);

            JProgressBar seatBar = new JProgressBar(0, allSeats[i]);
            seatBar.setValue(emptySeats[i]);
            seatBar.setForeground(Color.ORANGE);
            seatBar.setBackground(Color.WHITE);
            seatBar.setBorder(BorderFactory.createLineBorder(Color.GRAY));
            seatBar.setBounds(70, 76, 260, 12);
            card.add(seatBar);

            JLabel seatCount = new JLabel(full ? "만석" : emptySeats[i] + " / " + allSeats[i]);
            seatCount.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
            seatCount.setForeground(full ? Color.RED : Color.BLACK);
            seatCount.setBounds(340, 70, 70, 22);
            card.add(seatCount);

            goButtons[i] = new JButton("보러 가기");
            goButtons[i].setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
            goButtons[i].setFocusPainted(false);
            goButtons[i].setBounds(428, 30, 120, 46);
            if (full) {
                goButtons[i].setBackground(Color.LIGHT_GRAY);
                goButtons[i].setForeground(Color.DARK_GRAY);
            } else {
                goButtons[i].setBackground(Color.ORANGE);
                goButtons[i].setForeground(Color.BLACK);
            }
            card.add(goButtons[i]);
        }
    }

    public static void main(String[] args) {
        CafeListFrame frame = new CafeListFrame();
        frame.setVisible(true);
    }
}
