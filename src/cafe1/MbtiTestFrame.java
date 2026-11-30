package cafe1;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

// 카페 MBTI 검사 1단계 화면 (소리: 조용함 Q / 활기참 E)
// 질문은 기준마다 2개씩 모두 8개이고, 단계마다 화면 클래스가 하나씩 있다
//   MbtiTestFrame  : 1단계 소리    (Q1, Q2)
//   MbtiTestFrame2 : 2단계 목적    (Q3, Q4)
//   MbtiTestFrame3 : 3단계 인원    (Q5, Q6)
//   MbtiTestFrame4 : 4단계 분위기  (Q7, Q8)
// 2~4단계 화면은 이 클래스를 상속해서 단계 번호만 다르게 넘긴다
public class MbtiTestFrame extends BaseFrame {

    // ===== 질문 데이터 =====
    static final String[] CATEGORY = {
        "소리 · 조용함(Q) / 활기참(E)",
        "목적 · 작업형(W) / 휴식형(R)",
        "인원 · 혼자(S) / 함께(G)",
        "분위기 · 실속(P) / 감성(M)"
    };
    static final String[] QUESTIONS = {
        "카페에서 흘러나오는 음악은 어느 정도가 좋나요?",
        "옆 테이블 대화 소리가 들리면?",
        "카페에 가는 주된 목적은 무엇인가요?",
        "자리를 고를 때 가장 먼저 보는 것은?",
        "보통 카페에 누구와 가나요?",
        "더 편하게 느껴지는 자리는?",
        "카페를 고를 때 더 중요한 건?",
        "카페에서 사진을 찍나요?"
    };
    static final String[][] ANSWERS = {
        {"거의 안 들리게", "잔잔하게 깔리는 정도", "적당히 신나게", "크게 틀어도 좋아요"},
        {"집중이 깨져서 싫어요", "조금 신경 쓰여요", "별로 상관없어요", "북적이는 분위기가 좋아요"},
        {"공부나 과제를 하러", "노트북으로 할 일 정리하러", "혼자 편하게 쉬러", "친구와 수다 떨러"},
        {"콘센트가 있는지", "테이블이 넓은지", "의자가 푹신한지", "창밖 풍경이 좋은지"},
        {"혼자", "한 명과 둘이서", "친구 서너 명과", "여럿이 모임으로"},
        {"벽을 보는 1인석", "작은 2인 테이블", "넓은 4인 테이블", "여럿이 앉는 소파석"},
        {"저렴한 가격", "음료가 빨리 나오는 것", "예쁜 인테리어", "특별한 시그니처 메뉴"},
        {"거의 안 찍어요", "가끔 음료만 찍어요", "자주 찍어요", "사진 찍으러 가요"}
    };
    // 보기마다 어느 글자에 몇 점을 더하는지 (보기 0,1 = 왼쪽 글자 / 보기 2,3 = 오른쪽 글자)
    static final int[] POINTS = {2, 1, 1, 2};

    Customer customer;
    int stage;          // 0 ~ 3
    int[] answers;      // 질문 8개의 답 (-1 = 아직 안 고름). 다음 단계 화면으로 그대로 넘긴다
    int current;        // 지금 보고 있는 질문 번호 (0 ~ 7)

    JLabel numberLabel;
    JProgressBar progressBar;
    JLabel category;
    JLabel questionLabel;
    JRadioButton[] answerButtons = new JRadioButton[4];
    ButtonGroup group;
    JButton prevButton;
    JButton nextButton;

    // 처음 검사를 시작할 때
    public MbtiTestFrame(Customer customer) {
        this(customer, 0, newAnswers(), 0);
    }

    // 단계 화면을 열 때 (2~4단계 클래스가 super 로 부른다)
    protected MbtiTestFrame(Customer customer, int stage, int[] answers, int start) {
        this.customer = customer;
        this.stage = stage;
        this.answers = answers;

        setTitle("카자 알리미 - 카페 MBTI 검사 " + (stage + 1) + "/4단계");
        setSize(820, 560);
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
        header.setBounds(0, 0, 820, 55);
        panel.add(header);

        JLabel title = new JLabel("카페 MBTI 검사", CafeApp.icon("mbti.png"), JLabel.LEFT);
        title.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        title.setForeground(CafeColor.CREAM);
        title.setBounds(20, 12, 300, 30);
        header.add(title);

        numberLabel = new JLabel("");
        numberLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        numberLabel.setForeground(CafeColor.CREAM);
        numberLabel.setHorizontalAlignment(JLabel.RIGHT);
        numberLabel.setBounds(680, 12, 100, 30);
        header.add(numberLabel);

        JLabel line = new JLabel();
        line.setOpaque(true);
        line.setBackground(CafeColor.LEAF);
        line.setBounds(0, 55, 820, 4);
        panel.add(line);

        // ===== 질문 박스 =====
        JPanel box = new JPanel();
        box.setLayout(null);
        box.setBackground(CafeColor.LIGHT_WOOD);
        box.setBorder(BorderFactory.createLineBorder(CafeColor.WOOD_LINE, 2));
        box.setBounds(20, 75, 765, 425);
        panel.add(box);

        // 진행 막대 (8문제 중 몇 번째)
        progressBar = new JProgressBar(0, QUESTIONS.length);
        progressBar.setForeground(CafeColor.LEAF);
        progressBar.setBackground(CafeColor.PAPER);
        progressBar.setBorder(BorderFactory.createLineBorder(CafeColor.WOOD_LINE));
        progressBar.setBounds(25, 25, 715, 14);
        box.add(progressBar);

        category = new JLabel(CATEGORY[stage]);
        category.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        category.setForeground(CafeColor.TEXT);
        category.setBounds(25, 52, 300, 20);
        box.add(category);

        questionLabel = new JLabel("");
        questionLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 22));
        questionLabel.setForeground(CafeColor.TEXT);
        questionLabel.setBounds(25, 74, 700, 35);
        box.add(questionLabel);

        // 보기 4개 (하나만 고를 수 있게 ButtonGroup으로 묶음)
        int[][] answerPos = {
            {25, 125, 350, 100},
            {390, 125, 350, 100},
            {25, 240, 350, 100},
            {390, 240, 350, 100}
        };
        group = new ButtonGroup();

        for (int i = 0; i < 4; i++) {
            answerButtons[i] = new JRadioButton("");
            answerButtons[i].setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 15));
            answerButtons[i].setForeground(CafeColor.TEXT);
            answerButtons[i].setFocusPainted(false);
            answerButtons[i].setBorderPainted(true);
            answerButtons[i].setBounds(answerPos[i][0], answerPos[i][1], answerPos[i][2], answerPos[i][3]);
            group.add(answerButtons[i]);
            box.add(answerButtons[i]);

            final int choice = i;
            answerButtons[i].addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    MbtiTestFrame.this.answers[current] = choice;
                    SoundPlayer.play(SoundPlayer.CLICK);
                    paintAnswers();
                }
            });
        }

        // 이전 / 다음 버튼
        prevButton = new JButton("이전");
        prevButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        prevButton.setBackground(CafeColor.LIGHT_WOOD);
        prevButton.setForeground(CafeColor.TEXT);
        prevButton.setFocusPainted(false);
        prevButton.setBounds(25, 360, 120, 42);
        box.add(prevButton);

        nextButton = new JButton("다음");
        nextButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        nextButton.setBackground(CafeColor.LEAF);
        nextButton.setForeground(Color.WHITE);
        nextButton.setFocusPainted(false);
        nextButton.setBounds(620, 360, 120, 42);
        box.add(nextButton);

        prevButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                goPrev();
            }
        });
        nextButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                goNext();
            }
        });

        showQuestion(start);
    }

    static int[] newAnswers() {
        int[] answers = new int[QUESTIONS.length];
        for (int i = 0; i < answers.length; i++) {
            answers[i] = -1;
        }
        return answers;
    }

    // [30] showQuestion - 질문을 하나씩 보여준다
    void showQuestion(int index) {
        current = index;
        numberLabel.setText((index + 1) + " / " + QUESTIONS.length);
        progressBar.setValue(index + 1);
        questionLabel.setText("Q" + (index + 1) + ". " + QUESTIONS[index]);
        group.clearSelection();
        for (int i = 0; i < 4; i++) {
            answerButtons[i].setText("  " + ANSWERS[index][i]);
            if (answers[index] == i) {
                answerButtons[i].setSelected(true);   // 이전으로 돌아왔을 때 고른 답 다시 표시
            }
        }
        boolean lastQuestion = index == QUESTIONS.length - 1;
        nextButton.setText(lastQuestion ? "결과 보기" : "다음");
        paintAnswers();
    }

    // 고른 보기는 초록 + 주황 테두리
    void paintAnswers() {
        for (int i = 0; i < 4; i++) {
            if (answerButtons[i].isSelected()) {
                answerButtons[i].setBackground(CafeColor.LEAF_LIGHT);
                answerButtons[i].setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
                answerButtons[i].setBorder(BorderFactory.createLineBorder(CafeColor.LEAF, 3));
            } else {
                answerButtons[i].setBackground(CafeColor.PAPER);
                answerButtons[i].setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 15));
                answerButtons[i].setBorder(BorderFactory.createLineBorder(CafeColor.WOOD_LINE, 2));
            }
        }
    }

    void goNext() {
        if (answers[current] == -1) {
            SoundPlayer.play(SoundPlayer.ERROR);
            JOptionPane.showMessageDialog(this, "답을 하나 골라 주세요.", "카페 MBTI", JOptionPane.WARNING_MESSAGE);
            return;
        }
        boolean firstOfStage = current == stage * 2;
        if (firstOfStage) {
            showQuestion(current + 1);
        } else if (stage < 3) {
            dispose();
            openStage(stage + 1, current + 1);    // 다음 단계 화면으로
        } else {
            finishTest();
        }
    }

    void goPrev() {
        boolean firstOfStage = current == stage * 2;
        if (!firstOfStage) {
            showQuestion(current - 1);
        } else if (stage > 0) {
            dispose();
            openStage(stage - 1, current - 1);    // 이전 단계 화면으로
        } else {
            int answer = JOptionPane.showConfirmDialog(this, "검사를 그만두고 카페 목록으로 갈까요?", "카페 MBTI",
                    JOptionPane.YES_NO_OPTION);
            if (answer == JOptionPane.YES_OPTION) {
                dispose();
                new CafeListFrame(customer).setVisible(true);
            }
        }
    }

    // 단계 번호에 맞는 화면 클래스를 연다
    void openStage(int nextStage, int start) {
        MbtiTestFrame frame;
        switch (nextStage) {
            case 0: frame = new MbtiTestFrame(customer, 0, answers, start); break;
            case 1: frame = new MbtiTestFrame2(customer, answers, start); break;
            case 2: frame = new MbtiTestFrame3(customer, answers, start); break;
            default: frame = new MbtiTestFrame4(customer, answers, start); break;
        }
        frame.setVisible(true);
    }

    // 모든 질문에 답하면 점수를 더해 유형을 정하고 결과 화면으로
    void finishTest() {
        CafeType type = new CafeType();
        for (int q = 0; q < QUESTIONS.length; q++) {
            int axis = q / 2;
            int choice = answers[q];
            char letter = choice < 2 ? CafeType.LEFT[axis] : CafeType.RIGHT[axis];
            type.addScore(axis, letter, POINTS[choice]);     // [31] addScore
        }
        dispose();
        new MbtiResultFrame(customer, type, true).setVisible(true);
    }

    public static void main(String[] args) {
        CafeApp.init();
        MbtiTestFrame frame = new MbtiTestFrame((Customer) CafeApp.users.findById("minseo"));
        frame.setVisible(true);
    }
}
