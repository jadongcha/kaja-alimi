package cafe1;

import java.awt.*;
import javax.swing.*;
public class MbtiResultFrame extends JFrame {

    JLabel typeLabel;
    JButton retryButton;
    JButton goCafeButton;

    public MbtiResultFrame() {
        setTitle("카페 MBTI 결과");
        setSize(980, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.DARK_GRAY);
        add(panel);

        JPanel header = new JPanel();
        header.setLayout(null);
        header.setBackground(Color.BLACK);
        header.setBounds(0, 0, 980, 55);
        panel.add(header);

        JLabel title = new JLabel("카페 MBTI 결과");
        title.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        title.setBounds(20, 12, 300, 30);
        header.add(title);

        JLabel line = new JLabel();
        line.setOpaque(true);
        line.setBackground(Color.ORANGE);
        line.setBounds(0, 55, 980, 4);
        panel.add(line);

        // ===== 왼쪽: 나의 유형 =====
        JLabel leftTitle = new JLabel("검사 결과");
        leftTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        leftTitle.setForeground(Color.WHITE);
        leftTitle.setBounds(20, 70, 200, 25);
        panel.add(leftTitle);

        JPanel myBox = new JPanel();
        myBox.setLayout(null);
        myBox.setBackground(Color.LIGHT_GRAY);
        myBox.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
        myBox.setBounds(20, 98, 320, 430);
        panel.add(myBox);

        JLabel myTypeText = new JLabel("나의 카페 유형");
        myTypeText.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        myTypeText.setForeground(Color.DARK_GRAY);
        myTypeText.setBounds(22, 18, 200, 20);
        myBox.add(myTypeText);

        typeLabel = new JLabel("default");
        typeLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 46));
        typeLabel.setForeground(Color.BLACK);
        typeLabel.setBounds(22, 40, 250, 55);
        myBox.add(typeLabel);

        JLabel nickname = new JLabel("default");
        nickname.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        nickname.setForeground(Color.BLACK);
        nickname.setBounds(22, 98, 250, 25);
        myBox.add(nickname);

        // 기준 4개 점수 막대
        String[] leftNames = {"조용함 Q", "작업형 W", "혼자 S", "실속 P"};
        String[] rightNames = {"E 활기참", "R 휴식형", "G 함께", "M 감성"};
        int[] scores = {80, 70, 75, 60};

        for (int i = 0; i < 4; i++) {
            int y = 140 + i * 55;

            JLabel l = new JLabel(leftNames[i]);
            l.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
            l.setForeground(Color.BLACK);
            l.setBounds(22, y, 150, 20);
            myBox.add(l);

            JLabel r = new JLabel(rightNames[i]);
            r.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 11));
            r.setForeground(Color.DARK_GRAY);
            r.setHorizontalAlignment(JLabel.RIGHT);
            r.setBounds(190, y, 107, 20);
            myBox.add(r);

            JProgressBar bar = new JProgressBar(0, 100);
            bar.setValue(scores[i]);
            bar.setForeground(Color.ORANGE);
            bar.setBackground(Color.WHITE);
            bar.setBorder(BorderFactory.createLineBorder(Color.GRAY));
            bar.setBounds(22, y + 24, 275, 12);
            myBox.add(bar);
        }

        JLabel desc = new JLabel("<html>조용하고 콘센트 많은 1인석 위주의<br>실속형 카페가 잘 맞아요.</html>");
        desc.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        desc.setForeground(Color.DARK_GRAY);
        desc.setBounds(22, 370, 280, 40);
        myBox.add(desc);

        // ===== 오른쪽: 맞는 카페 =====
        JLabel rightTitle = new JLabel("default에 맞는 카페 · 빈자리 많은 순");
        rightTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        rightTitle.setForeground(Color.WHITE);
        rightTitle.setBounds(365, 70, 400, 25);
        panel.add(rightTitle);

        String[] cafeNames = {"더베이크", "북카페 쉼표", "카페 오늘"};
        String[] cafeTypes = {"default · 일치 4/4", "default · 일치 3/4", "default · 일치 3/4"};
        String[] cafeInfos = {
            "대기 약 6분 · 14:26 픽업 · 콘센트석 3",
            "대기 약 4분 · 14:24 픽업 · 콘센트석 2",
            "대기 약 12분 · 14:32 픽업 · 콘센트석 0"
        };
        int[] emptySeats = {5, 3, 1};
        int[] allSeats = {12, 10, 8};

        for (int i = 0; i < 3; i++) {
            JPanel card = new JPanel();
            card.setLayout(null);
            card.setBackground(Color.LIGHT_GRAY);
            card.setBounds(365, 98 + i * 118, 575, 105);
            if (i == 0) {
                card.setBorder(BorderFactory.createLineBorder(Color.ORANGE, 3)); // 제일 잘 맞는 카페
            } else {
                card.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
            }
            panel.add(card);

            JLabel name = new JLabel(cafeNames[i]);
            name.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
            name.setForeground(Color.BLACK);
            name.setBounds(18, 12, 200, 25);
            card.add(name);

            JLabel type = new JLabel(cafeTypes[i]);
            type.setOpaque(true);
            type.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
            type.setHorizontalAlignment(JLabel.CENTER);
            type.setBounds(400, 14, 155, 22);
            if (i == 0) {
                type.setBackground(Color.ORANGE);
                type.setForeground(Color.BLACK);
            } else {
                type.setBackground(Color.GREEN);
                type.setForeground(Color.BLACK);
            }
            card.add(type);

            JLabel info = new JLabel(cafeInfos[i]);
            info.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
            info.setForeground(Color.DARK_GRAY);
            info.setBounds(18, 40, 450, 20);
            card.add(info);

            JLabel seatText = new JLabel("빈자리");
            seatText.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
            seatText.setForeground(Color.DARK_GRAY);
            seatText.setBounds(18, 70, 50, 20);
            card.add(seatText);

            JProgressBar seatBar = new JProgressBar(0, allSeats[i]);
            seatBar.setValue(emptySeats[i]);
            seatBar.setForeground(Color.ORANGE);
            seatBar.setBackground(Color.WHITE);
            seatBar.setBorder(BorderFactory.createLineBorder(Color.GRAY));
            seatBar.setBounds(70, 74, 400, 12);
            card.add(seatBar);

            JLabel seatCount = new JLabel(emptySeats[i] + " / " + allSeats[i]);
            seatCount.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
            seatCount.setForeground(Color.BLACK);
            seatCount.setHorizontalAlignment(JLabel.RIGHT);
            seatCount.setBounds(480, 68, 75, 22);
            card.add(seatCount);
        }

        // ===== 아래 버튼 =====
        retryButton = new JButton("다시 검사하기");
        retryButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        retryButton.setBackground(Color.LIGHT_GRAY);
        retryButton.setForeground(Color.BLACK);
        retryButton.setFocusPainted(false);
        retryButton.setBounds(365, 465, 280, 50);
        panel.add(retryButton);

        goCafeButton = new JButton("카페 보러 가기");
        goCafeButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        goCafeButton.setBackground(Color.ORANGE);
        goCafeButton.setForeground(Color.BLACK);
        goCafeButton.setFocusPainted(false);
        goCafeButton.setBounds(660, 465, 280, 50);
        panel.add(goCafeButton);
    }

    public static void main(String[] args) {
        MbtiResultFrame frame = new MbtiResultFrame();
        frame.setVisible(true);
    }
}
