package cafe1;

import java.awt.*;
import javax.swing.*;
public class LoginFrame extends JFrame {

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

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.DARK_GRAY);
        add(panel);

        JPanel header = new JPanel();
        header.setLayout(null);
        header.setBackground(Color.BLACK);
        header.setBounds(0, 0, 420, 50);
        panel.add(header);

        JLabel title = new JLabel("카자 알리미");
        title.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
        title.setForeground(Color.WHITE);
        title.setBounds(20, 10, 300, 30);
        header.add(title);

        JLabel line = new JLabel();
        line.setOpaque(true);
        line.setBackground(Color.ORANGE);
        line.setBounds(0, 50, 420, 4);
        panel.add(line);

        JPanel box = new JPanel();
        box.setLayout(null);
        box.setBackground(Color.LIGHT_GRAY);
        box.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
        box.setBounds(30, 80, 345, 330);
        panel.add(box);

        JLabel hello = new JLabel("어서 오세요");
        hello.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 22));
        hello.setForeground(Color.BLACK);
        hello.setBounds(25, 20, 250, 30);
        box.add(hello);

        JLabel sub = new JLabel("가기 전에 빈자리와 대기시간을 확인하세요");
        sub.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        sub.setForeground(Color.DARK_GRAY);
        sub.setBounds(25, 50, 300, 20);
        box.add(sub);

        JLabel idLabel = new JLabel("아이디");
        idLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        idLabel.setForeground(Color.BLACK);
        idLabel.setBounds(25, 85, 100, 20);
        box.add(idLabel);

        idField = new JTextField("bake_owner");
        idField.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        idField.setBounds(25, 107, 295, 32);
        box.add(idField);

        JLabel pwLabel = new JLabel("비밀번호");
        pwLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        pwLabel.setForeground(Color.BLACK);
        pwLabel.setBounds(25, 148, 100, 20);
        box.add(pwLabel);

        pwField = new JPasswordField("123456");
        pwField.setBounds(25, 170, 295, 32);
        box.add(pwField);

        ownerLoginButton = new JButton("가게 로그인");
        ownerLoginButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        ownerLoginButton.setBackground(Color.BLACK);
        ownerLoginButton.setForeground(Color.WHITE);
        ownerLoginButton.setFocusPainted(false);
        ownerLoginButton.setBounds(25, 220, 140, 40);
        box.add(ownerLoginButton);

        userLoginButton = new JButton("사용자 로그인");
        userLoginButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        userLoginButton.setBackground(Color.ORANGE);
        userLoginButton.setForeground(Color.BLACK);
        userLoginButton.setFocusPainted(false);
        userLoginButton.setBounds(180, 220, 140, 40);
        box.add(userLoginButton);

        errorLabel = new JLabel("아이디 또는 비밀번호가 틀렸습니다");
        errorLabel.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        errorLabel.setForeground(Color.RED);
        errorLabel.setBounds(25, 268, 295, 20);
        box.add(errorLabel);

        JLabel signUpText = new JLabel("계정이 없으신가요?");
        signUpText.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        signUpText.setForeground(Color.DARK_GRAY);
        signUpText.setBounds(25, 295, 120, 20);
        box.add(signUpText);

        JLabel signUp = new JLabel("회원가입");
        signUp.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        signUp.setForeground(Color.ORANGE);
        signUp.setBounds(140, 295, 80, 20);
        box.add(signUp);
    }

    public static void main(String[] args) {
        LoginFrame frame = new LoginFrame();
        frame.setVisible(true);
    }
}
