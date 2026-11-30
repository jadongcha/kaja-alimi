package cafe1;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class LoginFrame extends BaseFrame {

    JTextField idField;
    JPasswordField pwField;
    JButton ownerLoginButton;
    JButton userLoginButton;
    JLabel errorLabel;

    public LoginFrame() {
        setTitle("카자 알리미");
        setSize(420, 480);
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
        header.setBounds(0, 0, 420, 50);
        panel.add(header);

        // 이미지 1: 로고
        JLabel title = new JLabel("카자 알리미", CafeApp.icon("logo.png"), JLabel.LEFT);
        title.setIconTextGap(10);
        title.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
        title.setForeground(CafeColor.CREAM);
        title.setBounds(15, 3, 300, 44);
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
        box.setBounds(30, 80, 345, 330);
        panel.add(box);

        JLabel hello = new JLabel("어서 오세요");
        hello.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 22));
        hello.setForeground(CafeColor.TEXT);
        hello.setBounds(25, 20, 250, 30);
        box.add(hello);

        JLabel sub = new JLabel("가기 전에 빈자리와 대기시간을 확인하세요");
        sub.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        sub.setForeground(CafeColor.SUB_TEXT);
        sub.setBounds(25, 50, 300, 20);
        box.add(sub);

        JLabel idLabel = new JLabel("아이디");
        idLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        idLabel.setForeground(CafeColor.TEXT);
        idLabel.setBounds(25, 85, 100, 20);
        box.add(idLabel);

        idField = new JTextField("bake_owner");
        idField.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        idField.setBounds(25, 107, 295, 32);
        box.add(idField);

        JLabel pwLabel = new JLabel("비밀번호");
        pwLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        pwLabel.setForeground(CafeColor.TEXT);
        pwLabel.setBounds(25, 148, 100, 20);
        box.add(pwLabel);

        pwField = new JPasswordField("123456");
        pwField.setBounds(25, 170, 295, 32);
        box.add(pwField);

        ownerLoginButton = new JButton("가게 로그인");
        ownerLoginButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        ownerLoginButton.setBackground(CafeColor.DARK_BROWN);
        ownerLoginButton.setForeground(CafeColor.CREAM);
        ownerLoginButton.setFocusPainted(false);
        ownerLoginButton.setBounds(25, 220, 140, 40);
        box.add(ownerLoginButton);

        userLoginButton = new JButton("사용자 로그인");
        userLoginButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        userLoginButton.setBackground(CafeColor.LEAF);
        userLoginButton.setForeground(Color.WHITE);
        userLoginButton.setFocusPainted(false);
        userLoginButton.setBounds(180, 220, 140, 40);
        box.add(userLoginButton);

        errorLabel = new JLabel("");
        errorLabel.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        errorLabel.setForeground(CafeColor.ERROR);
        errorLabel.setBounds(25, 268, 295, 20);
        box.add(errorLabel);

        JLabel signUpText = new JLabel("계정이 없으신가요?");
        signUpText.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        signUpText.setForeground(CafeColor.SUB_TEXT);
        signUpText.setBounds(25, 295, 120, 20);
        box.add(signUpText);

        JLabel signUp = new JLabel("회원가입");
        signUp.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        signUp.setForeground(CafeColor.LEAF_DARK);
        signUp.setCursor(new Cursor(Cursor.HAND_CURSOR));
        signUp.setBounds(140, 295, 80, 20);
        box.add(signUp);

        // ===== 이벤트 =====
        ownerLoginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                storeLogin();
            }
        });
        userLoginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                userLogin();
            }
        });
        // 비밀번호 칸에서 Enter 를 누르면 사용자 로그인
        pwField.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                userLogin();
            }
        });
        signUp.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                new SignUpFrame().setVisible(true);
            }
        });
    }

    // [1] storeLogin - 가게 로그인 버튼
    void storeLogin() {
        login("OWNER");
    }

    // [2] userLogin - 사용자 로그인 버튼
    void userLogin() {
        login("CUSTOMER");
    }

    // 가게/사용자 로그인 공통 처리
    private void login(String type) {
        String id = idField.getText().trim();
        String pw = new String(pwField.getPassword());

        if (emptyUserInfo(id, pw)) {
            return;
        }
        try {
            User user = errorUserInfo(id, pw, type);
            SoundPlayer.play(SoundPlayer.DING);
            dispose();
            user.openMainScreen();
        } catch (LoginFailedException e) {
            SoundPlayer.play(SoundPlayer.ERROR);
            errorLabel.setText(e.getMessage());
        }
    }

    // [3] emptyUserInfo - 아이디나 비밀번호가 비어 있으면 입력하라는 메시지를 띄운다
    boolean emptyUserInfo(String id, String pw) {
        if (id.isEmpty() || pw.isEmpty()) {
            errorLabel.setText("아이디와 비밀번호를 모두 입력하세요");
            SoundPlayer.play(SoundPlayer.ERROR);
            return true;
        }
        return false;
    }

    // [4] errorUserInfo - 정보가 틀리거나 계정 종류가 다르면 LoginFailedException 을 던진다
    User errorUserInfo(String id, String pw, String type) throws LoginFailedException {
        User user = CafeApp.users.findById(id);
        if (user == null) {
            throw new LoginFailedException("없는 아이디입니다");
        }
        if (!user.getPassword().equals(pw)) {
            throw new LoginFailedException("비밀번호가 틀렸습니다");
        }
        if (!user.getType().equals(type)) {
            throw new LoginFailedException(user.getTypeName() + " 계정입니다. "
                    + user.getTypeName() + " 로그인 버튼을 눌러 주세요");
        }
        return user;
    }

    public static void main(String[] args) {
        CafeApp.init();
        LoginFrame frame = new LoginFrame();
        frame.setVisible(true);
    }
}
