package cafe1;

import java.awt.Color;

// 앱 전체에서 쓰는 색깔 모음 (나무 카페 느낌의 갈색 · 크림 · 초록)
// 자바 기본 Color 에는 BROWN 같은 색이 없어서, 여기서 한 번만 만들어 두고
// 다른 화면에서는 CafeColor.BROWN 처럼 이름으로만 가져다 쓴다.
// 색을 바꾸고 싶으면 이 파일만 고치면 모든 화면이 같이 바뀐다.
public class CafeColor {

    // 배경 · 나무색
    public static final Color BROWN = new Color(139, 94, 60);        // 전체 배경
    public static final Color DARK_BROWN = new Color(90, 56, 32);    // 제목줄, 진한 버튼
    public static final Color LIGHT_WOOD = new Color(241, 226, 198); // 안쪽 박스
    public static final Color WOOD_LINE = new Color(201, 169, 126);  // 박스 테두리
    public static final Color BAR_BACK = new Color(226, 203, 164);   // 막대 바탕, 대기 상태
    public static final Color CREAM = new Color(251, 243, 226);      // 진한 배경 위 글씨
    public static final Color PAPER = new Color(255, 251, 242);      // 카드, 보기 버튼 바탕

    // 자리
    public static final Color USED_SEAT = new Color(160, 112, 63);   // 사용 중인 자리

    // 초록 (빈자리, 확인 버튼)
    public static final Color LEAF = new Color(110, 154, 62);
    public static final Color LEAF_DARK = new Color(78, 116, 41);
    public static final Color LEAF_LIGHT = new Color(220, 232, 194);

    // 글씨
    public static final Color TEXT = new Color(59, 36, 20);          // 기본 글씨
    public static final Color SUB_TEXT = new Color(138, 106, 77);    // 설명 글씨
    public static final Color ERROR = new Color(178, 58, 42);        // 오류 메시지
}
