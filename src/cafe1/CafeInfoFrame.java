package cafe1;

import java.awt.*;
import java.awt.event.*;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import javax.swing.*;
import javax.swing.event.*;

// 가게 화면의 "카페 추가" / "매장 정보" -> 이 화면
// 점주가 매장 환경을 입력하면 카페 MBTI 유형이 자동으로 정해진다
//   소리(Q/E)   : 음악 크기 슬라이더
//   목적(W/R)   : 콘센트 자리 수, 와이파이, 넓은 테이블 / 소파·편한 의자
//   인원(S/G)   : 자리 배치도의 1인석·단체석 수로 자동 계산 (직접 입력 X)
//   분위기(M/P) : 감성 / 실속 선택
public class CafeInfoFrame extends BaseFrame {

    Owner owner;
    Cafe cafe;               // null 이면 새 카페 등록
    OwnerFrame ownerFrame;   // 저장 후 가게 화면을 다시 그리기 위해
    JLabel typeNick;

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

    public CafeInfoFrame(Owner owner, Cafe cafe, OwnerFrame ownerFrame) {
        this.owner = owner;
        this.cafe = cafe;
        this.ownerFrame = ownerFrame;

        setTitle(cafe == null ? "카자 알리미 - 카페 등록" : "카자 알리미 - 매장 정보");
        setSize(900, 620);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(CafeColor.BROWN);
        add(panel);

        JPanel header = new JPanel();
        header.setLayout(null);
        header.setBackground(CafeColor.DARK_BROWN);
        header.setBounds(0, 0, 900, 55);
        panel.add(header);

        JLabel title = new JLabel(cafe == null ? "새 카페 등록" : cafe.getName() + " · 매장 정보");
        title.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        title.setForeground(CafeColor.CREAM);
        title.setBounds(20, 12, 400, 30);
        header.add(title);

        JLabel line = new JLabel();
        line.setOpaque(true);
        line.setBackground(CafeColor.LEAF);
        line.setBounds(0, 55, 900, 4);
        panel.add(line);

        // ===== 왼쪽: 기본 정보 =====
        JLabel basicTitle = new JLabel("기본 정보");
        basicTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        basicTitle.setForeground(CafeColor.CREAM);
        basicTitle.setBounds(20, 70, 200, 25);
        panel.add(basicTitle);

        JPanel basicBox = new JPanel();
        basicBox.setLayout(null);
        basicBox.setBackground(CafeColor.LIGHT_WOOD);
        basicBox.setBorder(BorderFactory.createLineBorder(CafeColor.WOOD_LINE, 2));
        basicBox.setBounds(20, 98, 320, 330);
        panel.add(basicBox);

        JLabel nameLabel = new JLabel("카페 이름");
        nameLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        nameLabel.setForeground(CafeColor.TEXT);
        nameLabel.setBounds(20, 15, 200, 20);
        basicBox.add(nameLabel);

        nameField = new JTextField();
        nameField.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        nameField.setBounds(20, 37, 280, 32);
        basicBox.add(nameField);

        JLabel addressLabel = new JLabel("위치 (3단계 거리별 카페용)");
        addressLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        addressLabel.setForeground(CafeColor.TEXT);
        addressLabel.setBounds(20, 82, 280, 20);
        basicBox.add(addressLabel);

        addressField = new JTextField();
        addressField.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        addressField.setBounds(20, 104, 280, 32);
        basicBox.add(addressField);

        JLabel timeLabel = new JLabel("영업시간");
        timeLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        timeLabel.setForeground(CafeColor.TEXT);
        timeLabel.setBounds(20, 149, 200, 20);
        basicBox.add(timeLabel);

        openField = new JTextField("09:00");
        openField.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        openField.setHorizontalAlignment(JTextField.CENTER);
        openField.setBounds(20, 171, 120, 32);
        basicBox.add(openField);

        JLabel wave = new JLabel("~");
        wave.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        wave.setForeground(CafeColor.TEXT);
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
        timeHelp.setForeground(CafeColor.SUB_TEXT);
        timeHelp.setBounds(20, 207, 280, 18);
        basicBox.add(timeHelp);

        JLabel seatNote = new JLabel("<html>자리 배치와 메뉴는 저장한 뒤<br>가게 화면에서 편집할 수 있어요.</html>");
        seatNote.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        seatNote.setForeground(CafeColor.SUB_TEXT);
        seatNote.setBounds(20, 250, 280, 40);
        basicBox.add(seatNote);

        // ===== 왼쪽 아래: 자동으로 정해진 유형 =====
        JPanel typeBox = new JPanel();
        typeBox.setLayout(null);
        typeBox.setBackground(CafeColor.LEAF_LIGHT);
        typeBox.setBorder(BorderFactory.createLineBorder(CafeColor.LEAF, 2));
        typeBox.setBounds(20, 440, 320, 110);
        panel.add(typeBox);

        JLabel typeText = new JLabel("이 카페의 MBTI 유형 (자동)");
        typeText.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        typeText.setForeground(CafeColor.TEXT);
        typeText.setBounds(20, 12, 280, 20);
        typeBox.add(typeText);

        typeLabel = new JLabel("");
        typeLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 40));
        typeLabel.setForeground(CafeColor.LEAF_DARK);
        typeLabel.setBounds(20, 34, 200, 50);
        typeBox.add(typeLabel);

        typeNick = new JLabel("");
        typeNick.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        typeNick.setForeground(CafeColor.TEXT);
        typeNick.setBounds(20, 82, 280, 20);
        typeBox.add(typeNick);

        // ===== 오른쪽: 매장 환경 (카페 MBTI) =====
        JLabel envTitle = new JLabel("매장 환경 · 카페 MBTI 기준");
        envTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        envTitle.setForeground(CafeColor.CREAM);
        envTitle.setBounds(365, 70, 400, 25);
        panel.add(envTitle);

        JPanel envBox = new JPanel();
        envBox.setLayout(null);
        envBox.setBackground(CafeColor.LIGHT_WOOD);
        envBox.setBorder(BorderFactory.createLineBorder(CafeColor.WOOD_LINE, 2));
        envBox.setBounds(365, 98, 500, 390);
        panel.add(envBox);

        // 1. 소리 Q / E
        JLabel soundTitle = new JLabel("소리 · 매장 음악과 대화 소리는?");
        soundTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        soundTitle.setForeground(CafeColor.TEXT);
        soundTitle.setBounds(20, 14, 400, 20);
        envBox.add(soundTitle);

        JLabel quiet = new JLabel("조용함 Q");
        quiet.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        quiet.setForeground(CafeColor.SUB_TEXT);
        quiet.setBounds(20, 44, 70, 20);
        envBox.add(quiet);

        musicSlider = new JSlider(1, 5, 2);
        musicSlider.setMajorTickSpacing(1);
        musicSlider.setPaintTicks(true);
        musicSlider.setSnapToTicks(true);
        musicSlider.setBackground(CafeColor.LIGHT_WOOD);
        musicSlider.setBounds(90, 38, 300, 40);
        envBox.add(musicSlider);

        JLabel loud = new JLabel("E 활기참");
        loud.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        loud.setForeground(CafeColor.SUB_TEXT);
        loud.setBounds(400, 44, 80, 20);
        envBox.add(loud);

        // 2. 목적 W / R
        JLabel purposeTitle = new JLabel("목적 · 작업하기 좋은 환경인가요?");
        purposeTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        purposeTitle.setForeground(CafeColor.TEXT);
        purposeTitle.setBounds(20, 92, 400, 20);
        envBox.add(purposeTitle);

        JLabel outletLabel = new JLabel("콘센트 있는 자리 수");
        outletLabel.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        outletLabel.setForeground(CafeColor.TEXT);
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
            checks[i].setForeground(CafeColor.TEXT);
            checks[i].setBackground(CafeColor.LIGHT_WOOD);
            checks[i].setBounds(checkX[i], 156, (i == 2) ? 170 : 110, 26);
            envBox.add(checks[i]);
        }

        // 3. 인원 S / G (자동)
        JLabel groupTitle = new JLabel("인원 · 1인석과 단체석 비율 (배치도에서 자동)");
        groupTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        groupTitle.setForeground(CafeColor.TEXT);
        groupTitle.setBounds(20, 198, 450, 20);
        envBox.add(groupTitle);

        seatAutoLabel = new JLabel("");
        seatAutoLabel.setOpaque(true);
        seatAutoLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        seatAutoLabel.setBackground(CafeColor.PAPER);
        seatAutoLabel.setForeground(CafeColor.TEXT);
        seatAutoLabel.setBorder(BorderFactory.createLineBorder(CafeColor.WOOD_LINE, 1));
        seatAutoLabel.setHorizontalAlignment(JLabel.CENTER);
        seatAutoLabel.setBounds(20, 224, 460, 32);
        envBox.add(seatAutoLabel);

        // 4. 분위기 M / P
        JLabel moodTitle = new JLabel("분위기 · 어떤 카페에 가까운가요?");
        moodTitle.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        moodTitle.setForeground(CafeColor.TEXT);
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
            moods[i].setBorderPainted(true);
            moods[i].setForeground(CafeColor.TEXT);
            moods[i].setBounds(20 + i * 235, 300, 225, 60);
            moodGroup.add(moods[i]);
            envBox.add(moods[i]);
        }

        // ===== 아래 버튼 =====
        cancelButton = new JButton("취소");
        cancelButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        cancelButton.setBackground(CafeColor.LIGHT_WOOD);
        cancelButton.setForeground(CafeColor.TEXT);
        cancelButton.setFocusPainted(false);
        cancelButton.setBounds(365, 500, 150, 50);
        panel.add(cancelButton);

        saveButton = new JButton("저장");
        saveButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        saveButton.setBackground(CafeColor.LEAF);
        saveButton.setForeground(Color.WHITE);
        saveButton.setFocusPainted(false);
        saveButton.setBounds(525, 500, 340, 50);
        panel.add(saveButton);

        fillFields();
        addEvents();
        updateTypePreview();
    }

    // 수정이면 지금 카페 정보로 칸을 채운다 (새 카페면 기본값)
    private void fillFields() {
        if (cafe == null) {
            musicSlider.setValue(3);
            outletSpinner.setValue(0);
            wifiCheck.setSelected(true);
            wideTableCheck.setSelected(false);
            sofaCheck.setSelected(false);
            practicalRadio.setSelected(true);
            return;
        }
        nameField.setText(cafe.getName());
        addressField.setText(cafe.getAddress());
        openField.setText(cafe.getOpenTime());
        closeField.setText(cafe.getCloseTime());
        musicSlider.setValue(cafe.getMusicLevel());
        outletSpinner.setValue(cafe.getOutletCount());
        wifiCheck.setSelected(cafe.isWifi());
        wideTableCheck.setSelected(cafe.isWideTable());
        sofaCheck.setSelected(cafe.isSofa());
        if (cafe.isEmotional()) {
            moodRadio.setSelected(true);
        } else {
            practicalRadio.setSelected(true);
        }
    }

    private void addEvents() {
        // 값이 바뀔 때마다 카페 유형 미리보기를 다시 계산
        ChangeListener change = new ChangeListener() {
            public void stateChanged(ChangeEvent e) {
                updateTypePreview();
            }
        };
        musicSlider.addChangeListener(change);
        outletSpinner.addChangeListener(change);
        ItemListener item = new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
                updateTypePreview();
            }
        };
        wifiCheck.addItemListener(item);
        wideTableCheck.addItemListener(item);
        sofaCheck.addItemListener(item);
        moodRadio.addItemListener(item);
        practicalRadio.addItemListener(item);

        saveButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                saveCafe();
            }
        });
        cancelButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }

    // 입력한 환경을 카페에 옮겨 적는다
    private void copyFieldsTo(Cafe target) {
        target.setAddress(addressField.getText().trim());
        target.setOpenTime(openField.getText().trim());
        target.setCloseTime(closeField.getText().trim());
        target.setMusicLevel(musicSlider.getValue());
        target.setOutletCount((Integer) outletSpinner.getValue());
        target.setWifi(wifiCheck.isSelected());
        target.setWideTable(wideTableCheck.isSelected());
        target.setSofa(sofaCheck.isSelected());
        target.setEmotional(moodRadio.isSelected());
    }

    // 지금 입력한 값으로 카페 MBTI 유형을 미리 계산해서 보여준다
    void updateTypePreview() {
        Cafe preview = new Cafe("미리보기", owner.getId());
        copyFieldsTo(preview);
        if (cafe != null) {
            preview.getSeats().addAll(cafe.getSeats());
        }
        String type = preview.getTypeText();
        typeLabel.setText(type);
        typeNick.setText(CafeType.getNickname(type) + "에게 맞는 카페");

        // [35] calculateSeatScore - 배치도의 1인석과 단체석 수로 혼자/함께 자동 결정
        int[] count = preview.calculateSeatScore();
        String who = type.charAt(2) == 'S' ? "혼자(S)" : "함께(G)";
        if (count[0] + count[1] == 0) {
            seatAutoLabel.setText("아직 자리가 없어요 · 저장 후 배치도에서 자리를 추가하세요");
        } else {
            seatAutoLabel.setText("1인석 " + count[0] + " · 단체석 " + count[1] + "  →  " + who);
        }

        // 고른 분위기 버튼 강조
        JRadioButton[] moods = {moodRadio, practicalRadio};
        for (JRadioButton r : moods) {
            if (r.isSelected()) {
                r.setBackground(CafeColor.LEAF_LIGHT);
                r.setBorder(BorderFactory.createLineBorder(CafeColor.LEAF, 2));
            } else {
                r.setBackground(CafeColor.PAPER);
                r.setBorder(BorderFactory.createLineBorder(CafeColor.WOOD_LINE, 2));
            }
        }
    }

    // 저장 버튼: 새 카페면 [8] addCafeList, 수정이면 이름·환경을 바꾼다
    void saveCafe() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            showError("카페 이름을 입력하세요.");
            return;
        }
        if (name.contains("|")) {
            showError("카페 이름에 | 는 쓸 수 없어요.");
            return;
        }
        try {
            LocalTime open = LocalTime.parse(openField.getText().trim());
            LocalTime close = LocalTime.parse(closeField.getText().trim());
            if (!open.isBefore(close)) {
                showError("문 닫는 시간이 여는 시간보다 늦어야 해요.");
                return;
            }
        } catch (DateTimeParseException e) {
            showError("영업시간은 09:00 처럼 시:분(HH:mm)으로 입력하세요.");
            return;
        }

        Cafe target;
        if (cafe == null) {
            target = new Cafe(name, owner.getId());
            if (!CafeApp.cafes.addCafeList(target)) {
                showError("같은 이름의 카페가 이미 있어요.");
                return;
            }
        } else {
            target = cafe;
            if (!CafeApp.cafes.renameCafe(target, name)) {
                showError("같은 이름의 카페가 이미 있어요.");
                return;
            }
        }
        copyFieldsTo(target);
        CafeApp.save();
        SoundPlayer.play(SoundPlayer.DING);
        if (ownerFrame != null) {
            ownerFrame.loadOwnerCafes(target);
        }
        dispose();
    }

    private void showError(String message) {
        SoundPlayer.play(SoundPlayer.ERROR);
        JOptionPane.showMessageDialog(this, message, "매장 정보", JOptionPane.WARNING_MESSAGE);
    }

    public static void main(String[] args) {
        CafeApp.init();
        Owner owner = (Owner) CafeApp.users.findById("bake_owner");
        CafeInfoFrame frame = new CafeInfoFrame(owner, CafeApp.cafes.loadCafeList(owner.getId()).get(0), null);
        frame.setVisible(true);
    }
}
