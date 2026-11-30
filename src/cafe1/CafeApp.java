package cafe1;

import java.nio.file.Paths;
import javax.swing.ImageIcon;

// 프로그램 시작점. 실행 파일(.jar)을 만들 때 이 클래스를 Main 으로 고른다
// 모든 화면이 같은 데이터를 쓰도록 저장소를 static 으로 하나씩만 둔다
public class CafeApp {
    public static UserRepository users = new ArrayUserRepository();
    public static CafeRepository cafes = new CafeRepository();
    private static boolean loaded = false;

    // [28] 시작할 때 한 번만 데이터를 불러온다
    public static void init() {
        if (!loaded) {
            cafes.loadData(users);
            loaded = true;
        }
    }

    // [29] 데이터 저장
    public static void save() {
        if (loaded) {
            cafes.saveData(users);
        }
    }

    // images 폴더의 그림을 불러온다 (수업 예제처럼 ImageIcon 사용)
    public static ImageIcon icon(String fileName) {
        return new ImageIcon(Paths.get("images", fileName).toString());
    }

    public static void main(String[] args) {
        init();
        new LoginFrame().setVisible(true);
    }
}
