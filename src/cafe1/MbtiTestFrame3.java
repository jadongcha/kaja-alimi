package cafe1;

import java.awt.*;
import javax.swing.*;
public class MbtiTestFrame3 extends JFrame {

    JLabel numberLabel;
    JProgressBar progressBar;
    JLabel questionLabel;
    JRadioButton[] answers = new JRadioButton[4];
    JButton prevButton;
    JButton nextButton;

    public MbtiTestFrame3() {
        setTitle("카페 MBTI 검사");
        setSize(820, 560);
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
        header.setBounds(0, 0, 820, 55);
        panel.add(header);

        JLabel title = new JLabel("카페 MBTI 검사");
        title.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        title.setBounds(20, 12, 300, 30);
        header.add(title);

        numberLabel = new JLabel("3 / 8");
        numberLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        numberLabel.setForeground(Color.WHITE);
        numberLabel.setHorizontalAlignment(JLabel.RIGHT);
        numberLabel.setBounds(680, 12, 100, 30);
        header.add(numberLabel);

        JLabel line = new JLabel();
        line.setOpaque(true);
        line.setBackground(Color.ORANGE);
        line.setBounds(0, 55, 820, 4);
        panel.add(line);

        // ===== 질문 박스 =====
        JPanel box = new JPanel();
        box.setLayout(null);
        box.setBackground(Color.LIGHT_GRAY);
        box.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
        box.setBounds(20, 75, 765, 425);
        panel.add(box);

        // 진행 막대 (8문제 중 3번째)
        progressBar = new JProgressBar(0, 8);
        progressBar.setValue(3);
        progressBar.setForeground(Color.ORANGE);
        progressBar.setBackground(Color.WHITE);
        progressBar.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        progressBar.setBounds(25, 25, 715, 14);
        box.add(progressBar);

        JLabel category = new JLabel("목적 · 작업형(W) / 휴식형(R)");
        category.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        category.setForeground(Color.BLACK);
        category.setBounds(25, 52, 300, 20);
        box.add(category);

        questionLabel = new JLabel("Q3. 카페에 가는 주된 목적은 무엇인가요?");
        questionLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 22));
        questionLabel.setForeground(Color.BLACK);
        questionLabel.setBounds(25, 74, 700, 35);
        box.add(questionLabel);

        // 보기 4개 (하나만 고를 수 있게 ButtonGroup으로 묶음)
        String[] answerTexts = {"공부나 작업을 하러", "친구와 수다 떨러", "혼자 편하게 쉬러", "사진 찍고 데이트하러"};
        int[][] answerPos = {
            {25, 125, 350, 100},
            {390, 125, 350, 100},
            {25, 240, 350, 100},
            {390, 240, 350, 100}
        };
        ButtonGroup group = new ButtonGroup();

        for (int i = 0; i < 4; i++) {
            answers[i] = new JRadioButton("  " + answerTexts[i]);
            answers[i].setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 15));
            answers[i].setForeground(Color.BLACK);
            answers[i].setBackground(Color.WHITE);
            answers[i].setFocusPainted(false);
            answers[i].setBorderPainted(true);
            answers[i].setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
            answers[i].setBounds(answerPos[i][0], answerPos[i][1], answerPos[i][2], answerPos[i][3]);
            group.add(answers[i]);
            box.add(answers[i]);
        }

        // 첫 번째 보기가 선택된 모습
        answers[0].setSelected(true);
        answers[0].setBackground(Color.GREEN);
        answers[0].setForeground(Color.BLACK);
        answers[0].setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        answers[0].setBorder(BorderFactory.createLineBorder(Color.ORANGE, 3));

        // 이전 / 다음 버튼
        prevButton = new JButton("이전");
        prevButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        prevButton.setBackground(Color.LIGHT_GRAY);
        prevButton.setForeground(Color.BLACK);
        prevButton.setFocusPainted(false);
        prevButton.setBounds(25, 360, 120, 42);
        box.add(prevButton);

        nextButton = new JButton("다음");
        nextButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        nextButton.setBackground(Color.ORANGE);
        nextButton.setForeground(Color.BLACK);
        nextButton.setFocusPainted(false);
        nextButton.setBounds(620, 360, 120, 42);
        box.add(nextButton);
    }

    public static void main(String[] args) {
        MbtiTestFrame3 frame = new MbtiTestFrame3();
        frame.setVisible(true);
    }
}
