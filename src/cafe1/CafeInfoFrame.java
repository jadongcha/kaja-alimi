package cafe1;

import java.awt.*;
import javax.swing.*;

// 가게 화면의 "카페 추가" / "매장 정보" -> 이 화면
// 점주가 매장 환경을 입력하면 카페 MBTI 유형이 자동으로 정해진다
//   소리(Q/E)   : 음악 크기 슬라이더
//   목적(W/R)   : 콘센트 자리 수, 와이파이, 넓은 테이블 / 소파·편한 의자
//   인원(S/G)   : 자리 배치도의 1인석·단체석 수로 자동 계산 (직접 입력 X)
//   분위기(M/P) : 감성 / 실속 선택
public class CafeInfoFrame extends JFrame {

    JTextField nameField;
    JTextField addressField;
    JTextField openField;
    JTextField closeField;

    JSlider musicSlider;
    JSpinner outletSpinner;
    JCheckBox wifiCheck;
    JCheckBox wideTableCheck;
    JCheckBox sofaCheck;
    JLabel seatAutoLabel;
    JRadioButton moodRadio;
    JRadioButton practicalRadio;

    JLabel typeLabel;
    JButton saveButton;
    JButton cancelButton;

    public CafeInfoFrame() {
        setTitle("카자 알리미 - 매장 정보");
        setSize(900, 620);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.DARK_GRAY);
        add(panel);

        JPanel header = new JPanel();
        header.setLayout(null);
        header.setBackground(Color.BLACK);
        header.setBounds(0, 0, 900, 55);
        panel.add(header);

        JLabel title = new JLabel("카페 등록 · 매장 정보");
        title.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        title.setBounds(20, 12, 400, 30);
        header.add(title);

        JLabel line = new JLabel();
        line.setOpaque(true);
        line.setBackground(Color.ORANGE);
        line.setBounds(0, 55, 900, 4);
        panel.add(line);

        // ===== 왼쪽: 기본 정보 =====
        JLabel basicTitle = new JLabel("기본 정보");
        basicTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        basicTitle.setForeground(Color.WHITE);
        basicTitle.setBounds(20, 70, 200, 25);
        panel.add(basicTitle);

        JPanel basicBox = new JPanel();
        basicBox.setLayout(null);
        basicBox.setBackground(Color.LIGHT_GRAY);
        basicBox.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
        basicBox.setBounds(20, 98, 320, 330);
        panel.add(basicBox);

        JLabel nameLabel = new JLabel("카페 이름");
        nameLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        nameLabel.setForeground(Color.BLACK);
        nameLabel.setBounds(20, 15, 200, 20);
        basicBox.add(nameLabel);

        nameField = new JTextField("더베이크");
        nameField.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        nameField.setBounds(20, 37, 280, 32);
        basicBox.add(nameField);

        JLabel addressLabel = new JLabel("위치 (3단계 거리별 카페용)");
        addressLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        addressLabel.setForeground(Color.BLACK);
        addressLabel.setBounds(20, 82, 280, 20);
        basicBox.add(addressLabel);

        addressField = new JTextField("학교 정문 앞");
        addressField.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        addressField.setBounds(20, 104, 280, 32);
        basicBox.add(addressField);

        JLabel timeLabel = new JLabel("영업시간");
        timeLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        timeLabel.setForeground(Color.BLACK);
        timeLabel.setBounds(20, 149, 200, 20);
        basicBox.add(timeLabel);

        openField = new JTextField("09:00");
        openField.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        openField.setHorizontalAlignment(JTextField.CENTER);
        openField.setBounds(20, 171, 120, 32);
        basicBox.add(openField);

        JLabel wave = new JLabel("~");
        wave.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        wave.setForeground(Color.BLACK);
        wave.setHorizontalAlignment(JLabel.CENTER);
        wave.setBounds(140, 171, 40, 32);
        basicBox.add(wave);

        closeField = new JTextField("22:00");
        closeField.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        closeField.setHorizontalAlignment(JTextField.CENTER);
        closeField.setBounds(180, 171, 120, 32);
        basicBox.add(closeField);

        JLabel timeHelp = new JLabel("시:분 형식(HH:mm)으로 입력");
        timeHelp.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 11));
        timeHelp.setForeground(Color.DARK_GRAY);
        timeHelp.setBounds(20, 207, 280, 18);
        basicBox.add(timeHelp);

        JLabel seatNote = new JLabel("<html>자리 배치와 메뉴는 저장한 뒤<br>가게 화면에서 편집할 수 있어요.</html>");
        seatNote.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        seatNote.setForeground(Color.DARK_GRAY);
        seatNote.setBounds(20, 250, 280, 40);
        basicBox.add(seatNote);

        // ===== 왼쪽 아래: 자동으로 정해진 유형 =====
        JPanel typeBox = new JPanel();
        typeBox.setLayout(null);
        typeBox.setBackground(Color.GREEN);
        typeBox.setBorder(BorderFactory.createLineBorder(Color.ORANGE, 2));
        typeBox.setBounds(20, 440, 320, 110);
        panel.add(typeBox);

        JLabel typeText = new JLabel("이 카페의 MBTI 유형 (자동)");
        typeText.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        typeText.setForeground(Color.BLACK);
        typeText.setBounds(20, 12, 280, 20);
        typeBox.add(typeText);

        typeLabel = new JLabel("default");
        typeLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 40));
        typeLabel.setForeground(Color.BLACK);
        typeLabel.setBounds(20, 34, 200, 50);
        typeBox.add(typeLabel);

        JLabel typeNick = new JLabel("조용한 카공 카페");
        typeNick.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        typeNick.setForeground(Color.BLACK);
        typeNick.setBounds(20, 82, 280, 20);
        typeBox.add(typeNick);

        // ===== 오른쪽: 매장 환경 (카페 MBTI) =====
        JLabel envTitle = new JLabel("매장 환경 · 카페 MBTI 기준");
        envTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        envTitle.setForeground(Color.WHITE);
        envTitle.setBounds(365, 70, 400, 25);
        panel.add(envTitle);

        JPanel envBox = new JPanel();
        envBox.setLayout(null);
        envBox.setBackground(Color.LIGHT_GRAY);
        envBox.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
        envBox.setBounds(365, 98, 500, 390);
        panel.add(envBox);

        // 1. 소리 Q / E
        JLabel soundTitle = new JLabel("소리 · 매장 음악과 대화 소리는?");
        soundTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        soundTitle.setForeground(Color.BLACK);
        soundTitle.setBounds(20, 14, 400, 20);
        envBox.add(soundTitle);

        JLabel quiet = new JLabel("조용함 Q");
        quiet.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        quiet.setForeground(Color.DARK_GRAY);
        quiet.setBounds(20, 44, 70, 20);
        envBox.add(quiet);

        musicSlider = new JSlider(1, 5, 2);
        musicSlider.setMajorTickSpacing(1);
        musicSlider.setPaintTicks(true);
        musicSlider.setSnapToTicks(true);
        musicSlider.setBackground(Color.LIGHT_GRAY);
        musicSlider.setBounds(90, 38, 300, 40);
        envBox.add(musicSlider);

        JLabel loud = new JLabel("E 활기참");
        loud.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        loud.setForeground(Color.DARK_GRAY);
        loud.setBounds(400, 44, 80, 20);
        envBox.add(loud);

        // 2. 목적 W / R
        JLabel purposeTitle = new JLabel("목적 · 작업하기 좋은 환경인가요?");
        purposeTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        purposeTitle.setForeground(Color.BLACK);
        purposeTitle.setBounds(20, 92, 400, 20);
        envBox.add(purposeTitle);

        JLabel outletLabel = new JLabel("콘센트 있는 자리 수");
        outletLabel.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        outletLabel.setForeground(Color.BLACK);
        outletLabel.setBounds(20, 120, 150, 28);
        envBox.add(outletLabel);

        // 숫자만 받도록 JSpinner 사용 (0 ~ 50개)
        outletSpinner = new JSpinner(new SpinnerNumberModel(3, 0, 50, 1));
        outletSpinner.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        outletSpinner.setBounds(170, 120, 70, 28);
        envBox.add(outletSpinner);

        wifiCheck = new JCheckBox("와이파이");
        wifiCheck.setSelected(true);
        wideTableCheck = new JCheckBox("넓은 테이블");
        wideTableCheck.setSelected(true);
        sofaCheck = new JCheckBox("소파 · 편한 의자");
        JCheckBox[] checks = {wifiCheck, wideTableCheck, sofaCheck};
        int[] checkX = {16, 130, 260};
        for (int i = 0; i < checks.length; i++) {
            checks[i].setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
            checks[i].setForeground(Color.BLACK);
            checks[i].setBackground(Color.LIGHT_GRAY);
            checks[i].setBounds(checkX[i], 156, (i == 2) ? 170 : 110, 26);
            envBox.add(checks[i]);
        }

        // 3. 인원 S / G (자동)
        JLabel groupTitle = new JLabel("인원 · 1인석과 단체석 비율 (배치도에서 자동)");
        groupTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        groupTitle.setForeground(Color.BLACK);
        groupTitle.setBounds(20, 198, 450, 20);
        envBox.add(groupTitle);

        seatAutoLabel = new JLabel("1인석 7 · 단체석 5  →  혼자(S)");
        seatAutoLabel.setOpaque(true);
        seatAutoLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        seatAutoLabel.setBackground(Color.WHITE);
        seatAutoLabel.setForeground(Color.BLACK);
        seatAutoLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        seatAutoLabel.setHorizontalAlignment(JLabel.CENTER);
        seatAutoLabel.setBounds(20, 224, 460, 32);
        envBox.add(seatAutoLabel);

        // 4. 분위기 M / P
        JLabel moodTitle = new JLabel("분위기 · 어떤 카페에 가까운가요?");
        moodTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        moodTitle.setForeground(Color.BLACK);
        moodTitle.setBounds(20, 272, 400, 20);
        envBox.add(moodTitle);

        moodRadio = new JRadioButton("<html>감성(M)<br><font size=2>인테리어 · 사진 찍기 좋은 곳</font></html>");
        practicalRadio = new JRadioButton("<html>실속(P)<br><font size=2>가격 · 빠른 음료</font></html>");
        practicalRadio.setSelected(true);
        JRadioButton[] moods = {moodRadio, practicalRadio};
        ButtonGroup moodGroup = new ButtonGroup();
        for (int i = 0; i < moods.length; i++) {
            moods[i].setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
            moods[i].setFocusPainted(false);
            moods[i].setBounds(20 + i * 235, 300, 225, 60);
            if (moods[i].isSelected()) {
                moods[i].setBackground(Color.GREEN);
                moods[i].setForeground(Color.BLACK);
                moods[i].setBorderPainted(true);
                moods[i].setBorder(BorderFactory.createLineBorder(Color.ORANGE, 2));
            } else {
                moods[i].setBackground(Color.WHITE);
                moods[i].setForeground(Color.BLACK);
                moods[i].setBorderPainted(true);
                moods[i].setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
            }
            moodGroup.add(moods[i]);
            envBox.add(moods[i]);
        }

        // ===== 아래 버튼 =====
        cancelButton = new JButton("취소");
        cancelButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        cancelButton.setBackground(Color.LIGHT_GRAY);
        cancelButton.setForeground(Color.BLACK);
        cancelButton.setFocusPainted(false);
        cancelButton.setBounds(365, 500, 150, 50);
        panel.add(cancelButton);

        saveButton = new JButton("저장");
        saveButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        saveButton.setBackground(Color.ORANGE);
        saveButton.setForeground(Color.BLACK);
        saveButton.setFocusPainted(false);
        saveButton.setBounds(525, 500, 340, 50);
        panel.add(saveButton);
    }

    public static void main(String[] args) {
        CafeInfoFrame frame = new CafeInfoFrame();
        frame.setVisible(true);
    }
}
