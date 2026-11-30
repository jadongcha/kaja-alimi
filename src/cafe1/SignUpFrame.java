package cafe1;

import java.awt.*;
import javax.swing.*;

// 로그인 화면의 "회원가입" -> 이 화면
// 아이디가 겹치지 않으면 새 계정 저장 (기획 5번)
public class SignUpFrame extends JFrame {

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

    public SignUpFrame() {
        setTitle("카자 알리미 - 회원가입");
        setSize(420, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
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

        JLabel title = new JLabel("회원가입");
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
        box.setBounds(30, 75, 345, 465);
        panel.add(box);

        // 계정 종류
        JLabel typeLabel = new JLabel("계정 종류");
        typeLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        typeLabel.setForeground(Color.BLACK);
        typeLabel.setBounds(25, 18, 100, 20);
        box.add(typeLabel);

        customerRadio = new JRadioButton("손님");
        customerRadio.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        customerRadio.setForeground(Color.BLACK);
        customerRadio.setBackground(Color.LIGHT_GRAY);
        customerRadio.setSelected(true);
        customerRadio.setBounds(22, 40, 80, 26);
        box.add(customerRadio);

        ownerRadio = new JRadioButton("가게(점주)");
        ownerRadio.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        ownerRadio.setForeground(Color.BLACK);
        ownerRadio.setBackground(Color.LIGHT_GRAY);
        ownerRadio.setBounds(110, 40, 120, 26);
        box.add(ownerRadio);

        ButtonGroup typeGroup = new ButtonGroup();
        typeGroup.add(customerRadio);
        typeGroup.add(ownerRadio);

        // 아이디 + 중복 확인
        JLabel idLabel = new JLabel("아이디");
        idLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        idLabel.setForeground(Color.BLACK);
        idLabel.setBounds(25, 78, 100, 20);
        box.add(idLabel);

        idField = new JTextField("bake_owner");
        idField.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        idField.setBounds(25, 100, 195, 32);
        box.add(idField);

        idCheckButton = new JButton("중복 확인");
        idCheckButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        idCheckButton.setBackground(Color.BLACK);
        idCheckButton.setForeground(Color.WHITE);
        idCheckButton.setFocusPainted(false);
        idCheckButton.setBounds(228, 100, 92, 32);
        box.add(idCheckButton);

        // 비밀번호
        JLabel pwLabel = new JLabel("비밀번호");
        pwLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        pwLabel.setForeground(Color.BLACK);
        pwLabel.setBounds(25, 142, 100, 20);
        box.add(pwLabel);

        pwField = new JPasswordField();
        pwField.setBounds(25, 164, 295, 32);
        box.add(pwField);

        JLabel pwCheckLabel = new JLabel("비밀번호 확인");
        pwCheckLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        pwCheckLabel.setForeground(Color.BLACK);
        pwCheckLabel.setBounds(25, 206, 150, 20);
        box.add(pwCheckLabel);

        pwCheckField = new JPasswordField();
        pwCheckField.setBounds(25, 228, 295, 32);
        box.add(pwCheckField);

        // 이름 (손님 화면 인사말 / 주문 이름에 사용)
        JLabel nameLabel = new JLabel("이름(닉네임)");
        nameLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        nameLabel.setForeground(Color.BLACK);
        nameLabel.setBounds(25, 270, 150, 20);
        box.add(nameLabel);

        nameField = new JTextField();
        nameField.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        nameField.setBounds(25, 292, 295, 32);
        box.add(nameField);

        // 오류 메시지 (아이디 중복, 비밀번호 불일치, 빈칸 등)
        errorLabel = new JLabel("이미 사용 중인 아이디입니다");
        errorLabel.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        errorLabel.setForeground(Color.RED);
        errorLabel.setBounds(25, 334, 295, 20);
        box.add(errorLabel);

        signUpButton = new JButton("가입하기");
        signUpButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        signUpButton.setBackground(Color.ORANGE);
        signUpButton.setForeground(Color.BLACK);
        signUpButton.setFocusPainted(false);
        signUpButton.setBounds(25, 370, 295, 40);
        box.add(signUpButton);

        cancelButton = new JButton("로그인 화면으로");
        cancelButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        cancelButton.setBackground(Color.WHITE);
        cancelButton.setForeground(Color.BLACK);
        cancelButton.setFocusPainted(false);
        cancelButton.setBounds(25, 418, 295, 32);
        box.add(cancelButton);
    }

    public static void main(String[] args) {
        SignUpFrame frame = new SignUpFrame();
        frame.setVisible(true);
    }
}
