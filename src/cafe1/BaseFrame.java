package cafe1;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

// 모든 화면의 부모 클래스
//  - 창을 닫을 때 데이터를 파일에 저장한다 [29]
//  - 로그아웃, 새로고침처럼 여러 화면이 같이 쓰는 메소드를 둔다
public abstract class BaseFrame extends JFrame {

    private Thread refreshThread;

    public BaseFrame() {
        addWindowListener(new WindowAdapter() {
            public void windowOpened(WindowEvent e) {
                if (BaseFrame.this instanceof CustomerFrame
                        || BaseFrame.this instanceof CafeListFrame) {
                    startRefreshThread();
                }
            }

            public void windowClosing(WindowEvent e) {
                stopRefreshThread();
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

    private void startRefreshThread() {
        if (refreshThread != null) return;
        refreshThread = new Thread(() -> {
            Thread worker = Thread.currentThread();
            try {
                while (!worker.isInterrupted()) {
                    Thread.sleep(30000);
                    SwingUtilities.invokeAndWait(() -> {
                        if (refreshThread == worker && !worker.isInterrupted() && isShowing()) {
                            refreshScreen();
                        }
                    });
                }
            } catch (InterruptedException e) {
                worker.interrupt();
            } catch (java.lang.reflect.InvocationTargetException e) {
                e.getCause().printStackTrace();
            }
        }, "CafeRefreshThread");
        refreshThread.setDaemon(true);
        refreshThread.start();
    }

    private void stopRefreshThread() {
        if (refreshThread != null) {
            refreshThread.interrupt();
            refreshThread = null;
        }
    }

    @Override
    public void dispose() {
        stopRefreshThread();
        super.dispose();
    }

    // [27] refreshScreen - 화면을 최신 데이터로 다시 그린다
    // 손님 화면과 카페 목록에서 스레드로 30초마다 호출한다
    public void refreshScreen() {
    }

    // 수동 갱신 후 기존 대기를 취소하고 30초부터 다시 시작한다.
    protected void restartRefreshThread() {
        stopRefreshThread();
        startRefreshThread();
    }
}
