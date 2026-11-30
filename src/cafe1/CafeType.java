package cafe1;

// 카페 MBTI 유형 (네 기준의 점수를 담는 클래스)
// 카페와 손님이 각각 하나씩 가진다
//   기준 0 소리   : Q 조용함 / E 활기참
//   기준 1 목적   : W 작업형 / R 휴식형
//   기준 2 인원   : S 혼자   / G 함께
//   기준 3 분위기 : P 실속   / M 감성
public class CafeType {
    public static final char[] LEFT = {'Q', 'W', 'S', 'P'};
    public static final char[] RIGHT = {'E', 'R', 'G', 'M'};
    public static final String[] LEFT_NAME = {"조용함", "작업형", "혼자", "실속"};
    public static final String[] RIGHT_NAME = {"활기참", "휴식형", "함께", "감성"};
    public static final String[] AXIS_NAME = {"소리", "목적", "인원", "분위기"};

    private int[] leftScore = new int[4];
    private int[] rightScore = new int[4];

    // [31] addScore - 답을 고르면 해당 기준의 점수를 더한다
    // letter 가 왼쪽 글자(Q,W,S,P)면 왼쪽 점수, 오른쪽 글자면 오른쪽 점수에 더한다
    public void addScore(int axis, char letter, int point) {
        if (letter == LEFT[axis]) {
            leftScore[axis] += point;
        } else {
            rightScore[axis] += point;
        }
    }

    // [32] decideUserType - 점수로 네 글자 유형(예: QWSP)을 정한다
    public String decideUserType() {
        String type = "";
        for (int i = 0; i < 4; i++) {
            if (leftScore[i] >= rightScore[i]) {
                type += LEFT[i];
            } else {
                type += RIGHT[i];
            }
        }
        return type;
    }

    // 왼쪽 글자 쪽으로 얼마나 기울었는지 (0 ~ 100) - 결과 화면 막대에 사용
    public int getLeftPercent(int axis) {
        int total = leftScore[axis] + rightScore[axis];
        if (total == 0) return 50;
        return leftScore[axis] * 100 / total;
    }

    // 파일 저장용: "3,1/0,4/2,2/1,3"
    public String toSaveText() {
        String text = "";
        for (int i = 0; i < 4; i++) {
            if (i > 0) text += "/";
            text += leftScore[i] + "," + rightScore[i];
        }
        return text;
    }

    public static CafeType fromSaveText(String text) {
        CafeType type = new CafeType();
        String[] parts = text.split("/");
        for (int i = 0; i < 4 && i < parts.length; i++) {
            String[] nums = parts[i].split(",");
            type.leftScore[i] = Integer.parseInt(nums[0]);
            type.rightScore[i] = Integer.parseInt(nums[1]);
        }
        return type;
    }

    // 두 유형에서 같은 자리의 글자가 몇 개 같은지 (0 ~ 4)
    public static int countMatch(String a, String b) {
        int count = 0;
        for (int i = 0; i < 4; i++) {
            if (a.charAt(i) == b.charAt(i)) count++;
        }
        return count;
    }

    // 유형별 별명
    public static String getNickname(String type) {
        String sound = type.charAt(0) == 'Q' ? "조용한" : "활기찬";
        String who;
        if (type.charAt(1) == 'W') {
            who = type.charAt(2) == 'S' ? "카공러" : "팀플러";
        } else {
            who = type.charAt(2) == 'S' ? "힐링러" : "수다러";
        }
        String mood = type.charAt(3) == 'M' ? "감성 " : "실속 ";
        return sound + " " + mood + who;
    }

    // 유형 설명 (결과 화면 아래 문장)
    public static String getDescription(String type) {
        String a = type.charAt(0) == 'Q' ? "조용하고" : "활기차고";
        String b = type.charAt(1) == 'W' ? "콘센트·넓은 테이블이 있는" : "편한 소파가 있는";
        String c = type.charAt(2) == 'S' ? "1인석 위주의" : "단체석이 넉넉한";
        String d = type.charAt(3) == 'M' ? "감성" : "실속";
        return a + " " + b + "<br>" + c + " " + d + "형 카페가 잘 맞아요.";
    }
}
