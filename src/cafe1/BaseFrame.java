package cafe1;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JFrame;

// 모든 화면의 부모 클래스
//  - 창을 닫을 때 데이터를 파일에 저장한다 [29]
//  - 로그아웃, 새로고침처럼 여러 화면이 같이 쓰는 메소드를 둔다
public abstract class BaseFrame extends JFrame {

    public BaseFrame() {
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                CafeApp.save();
            }
        });
    }

    // [6] logout - 로그아웃하면 로그인 화면으로 돌아간다
    public void logout() {
        CafeApp.save();
        dispose();
        new LoginFrame().setVisible(true);
    }

    // [27] refreshScreen - 화면을 최신 데이터로 다시 그린다
    // 지금은 새로고침 버튼으로 부르고, 나중에 스레드에서 30초마다 부를 예정
    public void refreshScreen() {
    }
}
