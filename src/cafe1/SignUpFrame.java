package cafe1;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

// 로그인 화면의 "회원가입" -> 이 화면
// 아이디가 겹치지 않으면 새 계정 저장 (기획 5번)
public class SignUpFrame extends BaseFrame {

    JRadioButton customerRadio;
    JRadioButton ownerRadio;
    JTextField idField;
    JButton idCheckButton;
    JPasswordField pwField;
    JPasswordField pwCheckField;
    JTextField nameField;
    JLabel errorLabel;
    JButton signUpButton;
    JButton cancelButton;
    String checkedId = null;   // 중복 확인을 통과한 아이디

    public SignUpFrame() {
        setTitle("카자 알리미 - 회원가입");
        setSize(420, 600);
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
        header.setBounds(0, 0, 420, 50);
        panel.add(header);

        JLabel title = new JLabel("회원가입");
        title.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
        title.setForeground(CafeColor.CREAM);
        title.setBounds(20, 10, 300, 30);
        header.add(title);

        JLabel line = new JLabel();
        line.setOpaque(true);
        line.setBackground(CafeColor.LEAF);
        line.setBounds(0, 50, 420, 4);
        panel.add(line);

        JPanel box = new JPanel();
        box.setLayout(null);
        box.setBackground(CafeColor.LIGHT_WOOD);
        box.setBorder(BorderFactory.createLineBorder(CafeColor.WOOD_LINE, 2));
        box.setBounds(30, 75, 345, 465);
        panel.add(box);

        // 계정 종류
        JLabel typeLabel = new JLabel("계정 종류");
        typeLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        typeLabel.setForeground(CafeColor.LEAF_DARK);
        typeLabel.setBounds(25, 18, 100, 20);
        box.add(typeLabel);

        customerRadio = new JRadioButton("손님");
        customerRadio.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        customerRadio.setForeground(CafeColor.TEXT);
        customerRadio.setBackground(CafeColor.LIGHT_WOOD);
        customerRadio.setSelected(true);
        customerRadio.setBounds(22, 40, 80, 26);
        box.add(customerRadio);

        ownerRadio = new JRadioButton("가게(점주)");
        ownerRadio.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        ownerRadio.setForeground(CafeColor.TEXT);
        ownerRadio.setBackground(CafeColor.LIGHT_WOOD);
        ownerRadio.setBounds(110, 40, 120, 26);
        box.add(ownerRadio);

        ButtonGroup typeGroup = new ButtonGroup();
        typeGroup.add(customerRadio);
        typeGroup.add(ownerRadio);

        // 아이디 + 중복 확인
        JLabel idLabel = new JLabel("아이디");
        idLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        idLabel.setForeground(CafeColor.TEXT);
        idLabel.setBounds(25, 78, 100, 20);
        box.add(idLabel);

        idField = new JTextField();
        idField.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        idField.setBounds(25, 100, 195, 32);
        box.add(idField);

        idCheckButton = new JButton("중복 확인");
        idCheckButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        idCheckButton.setBackground(CafeColor.DARK_BROWN);
        idCheckButton.setForeground(CafeColor.CREAM);
        idCheckButton.setFocusPainted(false);
        idCheckButton.setBounds(228, 100, 92, 32);
        box.add(idCheckButton);

        // 비밀번호
        JLabel pwLabel = new JLabel("비밀번호");
        pwLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        pwLabel.setForeground(CafeColor.TEXT);
        pwLabel.setBounds(25, 142, 100, 20);
        box.add(pwLabel);

        pwField = new JPasswordField();
        pwField.setBounds(25, 164, 295, 32);
        box.add(pwField);

        JLabel pwCheckLabel = new JLabel("비밀번호 확인");
        pwCheckLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        pwCheckLabel.setForeground(CafeColor.TEXT);
        pwCheckLabel.setBounds(25, 206, 150, 20);
        box.add(pwCheckLabel);

        pwCheckField = new JPasswordField();
        pwCheckField.setBounds(25, 228, 295, 32);
        box.add(pwCheckField);

        // 이름 (손님 화면 인사말 / 주문 이름에 사용)
        JLabel nameLabel = new JLabel("이름(닉네임)");
        nameLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        nameLabel.setForeground(CafeColor.TEXT);
        nameLabel.setBounds(25, 270, 150, 20);
        box.add(nameLabel);

        nameField = new JTextField();
        nameField.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        nameField.setBounds(25, 292, 295, 32);
        box.add(nameField);

        // 오류 메시지 (아이디 중복, 비밀번호 불일치, 빈칸 등)
        errorLabel = new JLabel("");
        errorLabel.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        errorLabel.setForeground(CafeColor.ERROR);
        errorLabel.setBounds(25, 334, 295, 20);
        box.add(errorLabel);

        signUpButton = new JButton("가입하기");
        signUpButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        signUpButton.setBackground(CafeColor.LEAF);
        signUpButton.setForeground(Color.WHITE);
        signUpButton.setFocusPainted(false);
        signUpButton.setBounds(25, 370, 295, 40);
        box.add(signUpButton);

        cancelButton = new JButton("로그인 화면으로");
        cancelButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        cancelButton.setBackground(CafeColor.PAPER);
        cancelButton.setForeground(CafeColor.TEXT);
        cancelButton.setFocusPainted(false);
        cancelButton.setBounds(25, 418, 295, 32);
        box.add(cancelButton);

        // ===== 이벤트 =====
        idCheckButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                checkId();
            }
        });
        signUpButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onlyUserSignup();
            }
        });
        cancelButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }

    // 중복 확인 버튼
    void checkId() {
        String id = idField.getText().trim();
        if (id.isEmpty()) {
            showError("아이디를 입력하세요");
            return;
        }
        if (!isValidText(id)) {
            showError("아이디에 공백이나 | 는 쓸 수 없습니다");
            return;
        }
        if (CafeApp.users.findById(id) != null) {
            showError("이미 사용 중인 아이디입니다");
            checkedId = null;
        } else {
            errorLabel.setForeground(CafeColor.LEAF_DARK);
            errorLabel.setText("사용할 수 있는 아이디입니다");
            checkedId = id;
        }
    }

    // [5] onlyUserSignup - 아이디가 중복되지 않으면 새 계정을 저장한다
    void onlyUserSignup() {
        String id = idField.getText().trim();
        String pw = new String(pwField.getPassword());
        String pwCheck = new String(pwCheckField.getPassword());
        String name = nameField.getText().trim();

        if (id.isEmpty() || pw.isEmpty()) {
            showError("아이디와 비밀번호를 입력하세요");
            return;
        }
        if (!isValidText(id) || pw.contains("|") || name.contains("|")) {
            showError("공백이나 | 는 쓸 수 없습니다");
            return;
        }
        if (CafeApp.users.findById(id) != null) {
            showError("이미 사용 중인 아이디입니다");
            return;
        }
        if (!id.equals(checkedId)) {
            showError("아이디 중복 확인을 눌러 주세요");
            return;
        }
        if (pw.length() < 4) {
            showError("비밀번호는 4자리 이상이어야 합니다");
            return;
        }
        if (!pw.equals(pwCheck)) {
            showError("비밀번호 확인이 일치하지 않습니다");
            return;
        }
        if (name.isEmpty()) {
            name = id;
        }

        User user;
        if (ownerRadio.isSelected()) {
            user = new Owner(id, pw, name);
        } else {
            user = new Customer(id, pw, name);
        }
        CafeApp.users.save(user);
        CafeApp.save();
        SoundPlayer.play(SoundPlayer.DING);
        JOptionPane.showMessageDialog(this, name + " 님, 가입되었습니다.\n로그인 화면에서 "
                + user.getTypeName() + " 로그인을 눌러 주세요.", "회원가입 완료", JOptionPane.INFORMATION_MESSAGE);
        dispose();
    }

    private boolean isValidText(String text) {
        return !text.contains(" ") && !text.contains("|");
    }

    private void showError(String message) {
        errorLabel.setForeground(CafeColor.ERROR);
        errorLabel.setText(message);
        SoundPlayer.play(SoundPlayer.ERROR);
    }

    public static void main(String[] args) {
        CafeApp.init();
        SignUpFrame frame = new SignUpFrame();
        frame.setVisible(true);
    }
}
