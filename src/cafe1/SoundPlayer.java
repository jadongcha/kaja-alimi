package cafe1;

import java.io.File;
import java.nio.file.Paths;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineListener;

// 효과음 재생 (수업 예제 AudioEx, LineEventEx 방식)
//   DING  : 로그인 성공, 저장, 제조 완료
//   ERROR : 로그인 실패, 자리 겹침, 사용 중인 자리
//   CLICK : 자리 상태 전환, 질문 넘기기
public class SoundPlayer {
    public static final String DING = "ding.wav";
    public static final String ERROR = "error.wav";
    public static final String CLICK = "click.wav";

    public static void play(String fileName) {
        try {
            File audioFile = Paths.get("sounds", fileName).toFile();
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
            final Clip clip = AudioSystem.getClip();
            // 재생이 끝나면(STOP) 클립을 닫아서 자원을 돌려준다
            clip.addLineListener(new LineListener() {
                public void update(LineEvent e) {
                    if (e.getType() == LineEvent.Type.STOP) {
                        clip.close();
                    }
                }
            });
            clip.open(audioStream);
            clip.start();
        } catch (Exception e) {
            // 소리 파일이 없거나 스피커가 없어도 프로그램은 멈추지 않게 한다
            System.out.println("효과음 재생 실패: " + fileName);
        }
    }
}
