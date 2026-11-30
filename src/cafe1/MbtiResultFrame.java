package cafe1;

import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Vector;
import javax.swing.*;

// 카페 MBTI 결과 화면
// 왼쪽: 나의 유형과 네 기준 점수 / 오른쪽: 내 유형에 맞는 카페 추천 (빈자리 많은 순)
public class MbtiResultFrame extends BaseFrame {

    Customer customer;
    CafeType type;
    String myType;

    JLabel typeLabel;
    JLabel rightTitle;
    JButton retryButton;
    JButton goCafeButton;

    // newResult = true 이면 방금 검사한 결과라서 저장한다
    public MbtiResultFrame(Customer customer, CafeType type, boolean newResult) {
        this.customer = customer;
        this.type = type;
        this.myType = type.decideUserType();     // [32] decideUserType

        if (newResult) {
            saveAndShowTestResult();
        }

        setTitle("카자 알리미 - 카페 MBTI 결과");
        setSize(980, 600);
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
        header.setBounds(0, 0, 980, 55);
        panel.add(header);

        JLabel title = new JLabel("카페 MBTI 결과", CafeApp.icon("mbti.png"), JLabel.LEFT);
        title.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        title.setForeground(CafeColor.CREAM);
        title.setBounds(20, 12, 300, 30);
        header.add(title);

        JLabel line = new JLabel();
        line.setOpaque(true);
        line.setBackground(CafeColor.LEAF);
        line.setBounds(0, 55, 980, 4);
        panel.add(line);

        // ===== 왼쪽: 나의 유형 =====
        JLabel leftTitle = new JLabel(newResult ? "검사 결과" : "지난 검사 결과 (" + customer.getTestDate() + ")");
        leftTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        leftTitle.setForeground(CafeColor.CREAM);
        leftTitle.setBounds(20, 70, 300, 25);
        panel.add(leftTitle);

        JPanel myBox = new JPanel();
        myBox.setLayout(null);
        myBox.setBackground(CafeColor.LIGHT_WOOD);
        myBox.setBorder(BorderFactory.createLineBorder(CafeColor.WOOD_LINE, 2));
        myBox.setBounds(20, 98, 320, 430);
        panel.add(myBox);

        JLabel myTypeText = new JLabel(customer.getName() + " 님의 카페 유형");
        myTypeText.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        myTypeText.setForeground(CafeColor.SUB_TEXT);
        myTypeText.setBounds(22, 18, 280, 20);
        myBox.add(myTypeText);

        typeLabel = new JLabel(myType);
        typeLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 46));
        typeLabel.setForeground(CafeColor.LEAF_DARK);
        typeLabel.setBounds(22, 40, 250, 55);
        myBox.add(typeLabel);

        JLabel nickname = new JLabel(CafeType.getNickname(myType));
        nickname.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        nickname.setForeground(CafeColor.TEXT);
        nickname.setBounds(22, 98, 280, 25);
        myBox.add(nickname);

        // 기준 4개 점수 막대 (왼쪽 글자 쪽으로 얼마나 기울었는지)
        for (int i = 0; i < 4; i++) {
            int y = 140 + i * 55;

            JLabel l = new JLabel(CafeType.LEFT_NAME[i] + " " + CafeType.LEFT[i]);
            l.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
            l.setForeground(CafeColor.TEXT);
            l.setBounds(22, y, 150, 20);
            myBox.add(l);

            JLabel r = new JLabel(CafeType.RIGHT[i] + " " + CafeType.RIGHT_NAME[i]);
            r.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 11));
            r.setForeground(CafeColor.SUB_TEXT);
            r.setHorizontalAlignment(JLabel.RIGHT);
            r.setBounds(190, y, 107, 20);
            myBox.add(r);

            JProgressBar bar = new JProgressBar(0, 100);
            bar.setValue(type.getLeftPercent(i));
            bar.setForeground(CafeColor.LEAF);
            bar.setBackground(CafeColor.PAPER);
            bar.setBorder(BorderFactory.createLineBorder(CafeColor.WOOD_LINE));
            bar.setBounds(22, y + 24, 275, 12);
            myBox.add(bar);
        }

        JLabel desc = new JLabel("<html>" + CafeType.getDescription(myType) + "</html>");
        desc.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        desc.setForeground(CafeColor.SUB_TEXT);
        desc.setBounds(22, 365, 285, 50);
        myBox.add(desc);

        // ===== 오른쪽: 맞는 카페 =====
        rightTitle = new JLabel("");
        rightTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        rightTitle.setForeground(CafeColor.CREAM);
        rightTitle.setBounds(365, 70, 580, 25);
        panel.add(rightTitle);

        showRecommend(panel);

        // ===== 아래 버튼 =====
        retryButton = new JButton("다시 검사하기");
        retryButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        retryButton.setBackground(CafeColor.LIGHT_WOOD);
        retryButton.setForeground(CafeColor.TEXT);
        retryButton.setFocusPainted(false);
        retryButton.setBounds(365, 465, 280, 50);
        panel.add(retryButton);

        goCafeButton = new JButton("카페 목록 보기");
        goCafeButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        goCafeButton.setBackground(CafeColor.LEAF);
        goCafeButton.setForeground(Color.WHITE);
        goCafeButton.setFocusPainted(false);
        goCafeButton.setBounds(660, 465, 280, 50);
        panel.add(goCafeButton);

        retryButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new MbtiTestFrame(MbtiResultFrame.this.customer).setVisible(true);
            }
        });
        goCafeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new CafeListFrame(MbtiResultFrame.this.customer).setVisible(true);
            }
        });
    }

    // [36] saveAndShowTestResult - 검사 결과를 저장해 두고 다음 로그인 때 카페 목록 화면에서 다시 보여준다
    void saveAndShowTestResult() {
        String today = LocalDate.now().format(DateTimeFormatter.ofPattern("MM/dd"));
        customer.setMyType(type, today);
        CafeApp.save();
        SoundPlayer.play(SoundPlayer.DING);
    }

    // [33] showMatchingCafe - 내 유형과 같은 유형의 카페 (빈자리 많은 순)
    Vector<Cafe> showMatchingCafe() {
        Vector<Cafe> result = new Vector<Cafe>();
        for (Cafe cafe : CafeApp.cafes.loadCafeList()) {
            if (cafe.getTypeText().equals(myType)) {
                result.add(cafe);
            }
        }
        result.sort((a, b) -> b.countEmptySeat() - a.countEmptySeat());
        return result;
    }

    // [34] showSecondMatchingCafe - 같은 유형이 없으면 글자가 가장 많이 일치하는 카페
    Vector<Cafe> showSecondMatchingCafe() {
        Vector<Cafe> result = new Vector<Cafe>();
        int best = 0;
        for (Cafe cafe : CafeApp.cafes.loadCafeList()) {
            best = Math.max(best, CafeType.countMatch(myType, cafe.getTypeText()));
        }
        if (best == 0) return result;
        for (Cafe cafe : CafeApp.cafes.loadCafeList()) {
            if (CafeType.countMatch(myType, cafe.getTypeText()) == best) {
                result.add(cafe);
            }
        }
        result.sort((a, b) -> b.countEmptySeat() - a.countEmptySeat());
        return result;
    }

    // 추천 카페를 최대 3장 카드로 보여준다
    // [AI 활용] 같은 유형 -> 없으면 가장 많이 일치하는 유형 -> 남는 칸은 일치 순으로 채우기
    void showRecommend(JPanel panel) {
        Vector<Cafe> list = showMatchingCafe();
        if (!list.isEmpty()) {
            rightTitle.setText(myType + " 유형과 똑같은 카페 · 빈자리 많은 순");
        } else {
            list = showSecondMatchingCafe();
            if (list.isEmpty()) {
                rightTitle.setText("아직 등록된 카페가 없어요");
            } else {
                int match = CafeType.countMatch(myType, list.get(0).getTypeText());
                rightTitle.setText("같은 유형이 없어서 " + match + "글자 일치하는 카페를 추천해요");
            }
        }
        // 3장이 안 되면 나머지 카페를 일치 순으로 채운다
        if (list.size() < 3) {
            Vector<Cafe> others = CafeApp.cafes.loadCafeList();
            others.removeAll(list);
            others.sort((a, b) -> CafeType.countMatch(myType, b.getTypeText()) - CafeType.countMatch(myType, a.getTypeText()));
            for (Cafe c : others) {
                if (list.size() == 3) break;
                list.add(c);
            }
        }

        for (int i = 0; i < list.size() && i < 3; i++) {
            panel.add(makeCard(list.get(i), i, 98 + i * 118));
        }
    }

    // 추천 카페 카드 한 장. 누르면 그 카페 손님 화면으로 간다
    private JPanel makeCard(final Cafe cafe, int rank, int y) {
        String cafeType = cafe.getTypeText();
        int match = CafeType.countMatch(myType, cafeType);
        int empty = cafe.countEmptySeat();
        int all = cafe.getSeats().size();

        JPanel card = new JPanel();
        card.setLayout(null);
        card.setBackground(CafeColor.PAPER);
        card.setBounds(365, y, 575, 105);
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        if (rank == 0 && match == 4) {
            card.setBorder(BorderFactory.createLineBorder(CafeColor.LEAF, 3)); // 제일 잘 맞는 카페
        } else {
            card.setBorder(BorderFactory.createLineBorder(CafeColor.WOOD_LINE, 2));
        }

        JLabel icon = new JLabel(CafeApp.icon("cafe.png"));
        icon.setBounds(12, 8, 48, 48);
        card.add(icon);

        JLabel name = new JLabel(cafe.getName());
        name.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        name.setForeground(CafeColor.TEXT);
        name.setBounds(70, 10, 300, 25);
        card.add(name);

        JLabel typeTag = new JLabel(cafeType + " · 일치 " + match + "/4");
        typeTag.setOpaque(true);
        typeTag.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        typeTag.setHorizontalAlignment(JLabel.CENTER);
        typeTag.setBounds(400, 14, 155, 22);
        typeTag.setBackground(match == 4 ? CafeColor.LEAF : (match >= 3 ? CafeColor.LEAF_LIGHT : CafeColor.LIGHT_WOOD));
        typeTag.setForeground(CafeColor.TEXT);
        card.add(typeTag);

        String waitText = cafe.showRemainingOrder() == 0 ? "바로 픽업 가능"
                : "대기 약 " + cafe.timeWaiting().toMinutes() + "분 · "
                        + cafe.timePickup().format(DateTimeFormatter.ofPattern("HH:mm")) + " 픽업";
        JLabel info = new JLabel(waitText + " · 콘센트석 " + cafe.getOutletCount());
        info.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        info.setForeground(CafeColor.SUB_TEXT);
        info.setBounds(70, 38, 400, 20);
        card.add(info);

        JLabel seatText = new JLabel("빈자리");
        seatText.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        seatText.setForeground(CafeColor.SUB_TEXT);
        seatText.setBounds(18, 70, 50, 20);
        card.add(seatText);

        JProgressBar seatBar = new JProgressBar(0, Math.max(1, all));
        seatBar.setValue(empty);
        seatBar.setForeground(CafeColor.LEAF);
        seatBar.setBackground(CafeColor.PAPER);
        seatBar.setBorder(BorderFactory.createLineBorder(CafeColor.WOOD_LINE));
        seatBar.setBounds(70, 74, 400, 12);
        card.add(seatBar);

        JLabel seatCount = new JLabel(empty == 0 ? "만석" : empty + " / " + all);
        seatCount.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        seatCount.setForeground(empty == 0 ? CafeColor.ERROR : CafeColor.TEXT);
        seatCount.setHorizontalAlignment(JLabel.RIGHT);
        seatCount.setBounds(480, 68, 75, 22);
        card.add(seatCount);

        card.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                dispose();
                new CustomerFrame(customer, cafe).setVisible(true);
            }
        });
        return card;
    }

    public static void main(String[] args) {
        CafeApp.init();
        Customer sample = (Customer) CafeApp.users.findById("minseo");
        CafeType type = new CafeType();
        type.addScore(0, 'Q', 3);
        type.addScore(1, 'W', 3);
        type.addScore(2, 'S', 2);
        type.addScore(3, 'P', 1);
        MbtiResultFrame frame = new MbtiResultFrame(sample, type, false);
        frame.setVisible(true);
    }
}
