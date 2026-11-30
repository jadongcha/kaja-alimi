package cafe1;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Vector;

// 카페 목록 저장소 + 파일 저장/불러오기
// 카페별 구분은 Map<String, Cafe> (키 = 카페 이름)
public class CafeRepository {
    // 윈도우/리눅스 모두 되도록 Paths.get 으로 경로를 만든다
    private static final File DATA_DIR = Paths.get("data").toFile();
    private static final File USER_FILE = Paths.get("data", "users.txt").toFile();
    private static final File CAFE_FILE = Paths.get("data", "cafes.txt").toFile();

    private Map<String, Cafe> cafes = new LinkedHashMap<String, Cafe>();

    // [7] loadCafeList - 등록된 카페 목록을 불러온다
    public Vector<Cafe> loadCafeList() {
        return new Vector<Cafe>(cafes.values());
    }

    // 점주 한 명의 카페만
    public Vector<Cafe> loadCafeList(String ownerId) {
        Vector<Cafe> list = new Vector<Cafe>();
        for (Cafe cafe : cafes.values()) {
            if (cafe.getOwnerId().equals(ownerId)) list.add(cafe);
        }
        return list;
    }

    public Cafe findCafe(String name) {
        return cafes.get(name);
    }

    // [8] addCafeList - 신규 카페를 목록에 저장 (이름이 겹치면 false)
    public boolean addCafeList(Cafe cafe) {
        if (cafes.containsKey(cafe.getName())) {
            return false;
        }
        cafes.put(cafe.getName(), cafe);
        return true;
    }

    // 카페 이름을 바꿨을 때 Map 의 키도 바꿔 준다 (이름이 겹치면 false)
    public boolean renameCafe(Cafe cafe, String newName) {
        if (cafe.getName().equals(newName)) return true;
        if (cafes.containsKey(newName)) return false;
        cafes.remove(cafe.getName());
        cafe.setName(newName);
        cafes.put(newName, cafe);
        return true;
    }

    // [9] deleteCafeList - 카페를 목록에서 삭제
    public void deleteCafeList(String name) {
        cafes.remove(name);
    }

    // ===================== 파일 처리 =====================

    // [28] loadData - 시작할 때 저장된 데이터를 불러온다. 파일이 없으면 예시 데이터를 만든다
    public void loadData(UserRepository users) {
        if (!USER_FILE.exists() || !CAFE_FILE.exists()) {
            makeSampleData(users);
            saveData(users);
            return;
        }
        try {
            loadUsers(users);
            loadCafes();
        } catch (IOException e) {
            System.out.println("데이터를 불러오지 못했습니다: " + e.getMessage());
        }
    }

    private void loadUsers(UserRepository users) throws IOException {
        BufferedReader in = new BufferedReader(new FileReader(USER_FILE, StandardCharsets.UTF_8));
        String line;
        while ((line = in.readLine()) != null) {
            String[] p = line.split("\\|", -1);
            if (p.length < 4) continue;
            if (p[0].equals("OWNER")) {
                users.save(new Owner(p[1], p[2], p[3]));
            } else {
                Customer c = new Customer(p[1], p[2], p[3]);
                if (p.length >= 6 && !p[4].isEmpty()) {
                    try {
                        c.setMyType(CafeType.fromSaveText(p[4]), p[5]);
                    } catch (NumberFormatException e) {
                        // 검사 결과가 깨져 있으면 검사 전으로 둔다
                    }
                }
                users.save(c);
            }
        }
        in.close();
    }

    private void loadCafes() throws IOException {
        BufferedReader in = new BufferedReader(new FileReader(CAFE_FILE, StandardCharsets.UTF_8));
        String line;
        Cafe cafe = null;
        while ((line = in.readLine()) != null) {
            String[] p = line.split("\\|", -1);
            try {
                if (p[0].equals("CAFE")) {
                    cafe = new Cafe(p[1], p[2]);
                    cafe.setAddress(p[3]);
                    cafe.setOpenTime(p[4]);
                    cafe.setCloseTime(p[5]);
                    cafe.setMusicLevel(Integer.parseInt(p[6]));
                    cafe.setOutletCount(Integer.parseInt(p[7]));
                    cafe.setWifi(Boolean.parseBoolean(p[8]));
                    cafe.setWideTable(Boolean.parseBoolean(p[9]));
                    cafe.setSofa(Boolean.parseBoolean(p[10]));
                    cafe.setEmotional(Boolean.parseBoolean(p[11]));
                    cafe.setNextOrderNo(Integer.parseInt(p[12]));
                    cafes.put(cafe.getName(), cafe);
                } else if (p[0].equals("SEAT") && cafe != null) {
                    int x = Integer.parseInt(p[3]);
                    int y = Integer.parseInt(p[4]);
                    Seat seat;
                    if (p[1].equals("SINGLE")) seat = new SingleSeat(x, y);
                    else if (p[1].equals("SOFA")) seat = new SofaSeat(x, y);
                    else seat = new TableSeat(x, y, Integer.parseInt(p[2]));
                    seat.setSize(Integer.parseInt(p[5]), Integer.parseInt(p[6]));
                    seat.setOccupied(Boolean.parseBoolean(p[7]));
                    cafe.getSeats().add(seat);
                } else if (p[0].equals("MENU") && cafe != null) {
                    cafe.getMenus().add(new MenuItem(p[1], Integer.parseInt(p[2]), Integer.parseInt(p[3])));
                } else if (p[0].equals("ORDER") && cafe != null) {
                    Order order = new Order(p[1], p[2], LocalDateTime.parse(p[3]));
                    order.setStatus(p[4]);
                    for (String itemText : p[5].split(",")) {
                        String[] m = itemText.split(":");
                        if (m.length < 3) continue;
                        order.addItem(new MenuItem(m[0], Integer.parseInt(m[1]), Integer.parseInt(m[2])));
                    }
                    cafe.getOrders().add(order);
                }
            } catch (RuntimeException e) {
                // 한 줄이 깨져 있어도 나머지는 불러온다
                System.out.println("잘못된 데이터 줄을 건너뜀: " + line);
            }
        }
        in.close();
    }

    // [29] saveData - 데이터를 파일에 저장한다
    public void saveData(UserRepository users) {
        try {
            if (!DATA_DIR.exists()) {
                DATA_DIR.mkdirs();
            }
            PrintWriter out = new PrintWriter(new FileWriter(USER_FILE, StandardCharsets.UTF_8));
            for (User u : users.findAll()) {
                String typeText = "";
                String date = "";
                if (u instanceof Customer && ((Customer) u).getMyType() != null) {
                    typeText = ((Customer) u).getMyType().toSaveText();
                    date = ((Customer) u).getTestDate();
                }
                out.println(join(u.getType(), u.getId(), u.getPassword(), u.getName(), typeText, date));
            }
            out.close();

            out = new PrintWriter(new FileWriter(CAFE_FILE, StandardCharsets.UTF_8));
            for (Cafe c : cafes.values()) {
                out.println(join("CAFE", c.getName(), c.getOwnerId(), c.getAddress(), c.getOpenTime(),
                        c.getCloseTime(), "" + c.getMusicLevel(), "" + c.getOutletCount(), "" + c.isWifi(),
                        "" + c.isWideTable(), "" + c.isSofa(), "" + c.isEmotional(), "" + c.getNextOrderNo()));
                for (Seat s : c.getSeats()) {
                    out.println(join("SEAT", s.getKind(), "" + s.getCapacity(), "" + s.getX(), "" + s.getY(),
                            "" + s.getW(), "" + s.getH(), "" + s.isOccupied()));
                }
                for (MenuItem m : c.getMenus()) {
                    out.println(join("MENU", m.getName(), "" + m.getPrice(), "" + m.getPrepMinutes()));
                }
                for (Order o : c.getOrders()) {
                    String items = "";
                    for (MenuItem m : o.getItems()) {
                        if (!items.isEmpty()) items += ",";
                        items += m.getName().replace(":", " ").replace(",", " ") + ":" + m.getPrice() + ":"
                                + m.getPrepMinutes();
                    }
                    out.println(join("ORDER", o.getOrderNo(), o.getCustomer(), o.getOrderTime().toString(),
                            o.getStatus(), items));
                }
            }
            out.close();
        } catch (IOException e) {
            System.out.println("데이터를 저장하지 못했습니다: " + e.getMessage());
        }
    }

    // 값들을 | 로 이어 붙인다. 값 안의 | 는 / 로 바꿔서 줄이 깨지지 않게 한다
    private String join(String... values) {
        String line = "";
        for (int i = 0; i < values.length; i++) {
            if (i > 0) line += "|";
            line += values[i] == null ? "" : values[i].replace("|", "/").replace("\n", " ");
        }
        return line;
    }

    // ===================== 처음 실행할 때 쓰는 예시 데이터 =====================
    private void makeSampleData(UserRepository users) {
        users.save(new Owner("bake_owner", "123456", "더베이크 사장님"));
        users.save(new Owner("book_owner", "123456", "쉼표 사장님"));
        users.save(new Customer("minseo", "1234", "minseo"));

        // 더베이크: 조용 + 콘센트 많음 + 1인석 위주 + 실속 -> QWSP
        Cafe bake = new Cafe("더베이크", "bake_owner");
        bake.setAddress("학교 정문 앞");
        bake.setMusicLevel(2);
        bake.setOutletCount(6);
        bake.setWifi(true);
        bake.setWideTable(true);
        for (int i = 0; i < 4; i++) {
            bake.getSeats().add(new SingleSeat(30 + i * 95, 40));
        }
        bake.getSeats().add(new SingleSeat(30, 130));
        bake.getSeats().add(new SingleSeat(30, 220));
        bake.getSeats().add(new SingleSeat(30, 310));
        bake.getSeats().add(new TableSeat(150, 140, 4));
        bake.getSeats().add(new TableSeat(150, 270, 2));
        bake.getSeats().add(new SofaSeat(440, 40));
        bake.getSeats().get(0).setOccupied(true);
        bake.getSeats().get(2).setOccupied(true);
        bake.getSeats().get(4).setOccupied(true);
        bake.getSeats().get(7).setOccupied(true);
        addMenus(bake, new String[] {"아메리카노", "카페라떼", "바닐라라떼", "레몬에이드", "소금빵"},
                new int[] {4500, 5000, 5500, 5800, 3800}, new int[] {2, 3, 3, 4, 1});
        addOrder(bake, "손님1", new int[] {0, 0});
        addOrder(bake, "손님2", new int[] {1, 4});
        addOrder(bake, "손님3", new int[] {3});
        cafes.put(bake.getName(), bake);

        // 북카페 쉼표: 조용 + 콘센트 + 1인석 + 감성 -> QWSM
        Cafe book = new Cafe("북카페 쉼표", "book_owner");
        book.setAddress("도서관 옆 골목");
        book.setMusicLevel(1);
        book.setOutletCount(4);
        book.setWifi(true);
        book.setWideTable(true);
        book.setEmotional(true);
        for (int i = 0; i < 5; i++) {
            book.getSeats().add(new SingleSeat(30 + i * 95, 40));
        }
        book.getSeats().add(new TableSeat(30, 150, 4));
        book.getSeats().add(new TableSeat(230, 150, 2));
        book.getSeats().get(1).setOccupied(true);
        book.getSeats().get(5).setOccupied(true);
        addMenus(book, new String[] {"핸드드립", "밀크티", "허브티", "치즈케이크"},
                new int[] {5500, 5000, 4500, 6000}, new int[] {4, 3, 2, 1});
        addOrder(book, "손님4", new int[] {0});
        cafes.put(book.getName(), book);

        // 모퉁이 로스터리: 시끄러움 + 소파 + 단체석 + 감성 -> ERGM
        Cafe corner = new Cafe("모퉁이 로스터리", "book_owner");
        corner.setAddress("역 2번 출구");
        corner.setMusicLevel(5);
        corner.setSofa(true);
        corner.setEmotional(true);
        corner.getSeats().add(new TableSeat(30, 40, 4));
        corner.getSeats().add(new TableSeat(230, 40, 4));
        corner.getSeats().add(new TableSeat(30, 170, 4));
        corner.getSeats().add(new SofaSeat(440, 40));
        corner.getSeats().add(new SingleSeat(230, 190));
        for (Seat s : corner.getSeats()) {
            s.setOccupied(true);
        }
        addMenus(corner, new String[] {"아인슈페너", "플랫화이트", "크로플"},
                new int[] {6000, 5500, 6500}, new int[] {4, 3, 5});
        addOrder(corner, "손님5", new int[] {0, 1});
        addOrder(corner, "손님6", new int[] {2, 2});
        cafes.put(corner.getName(), corner);
    }

    private void addMenus(Cafe cafe, String[] names, int[] prices, int[] times) {
        for (int i = 0; i < names.length; i++) {
            cafe.getMenus().add(new MenuItem(names[i], prices[i], times[i]));
        }
    }

    private void addOrder(Cafe cafe, String customer, int[] menuIndex) {
        Vector<MenuItem> items = new Vector<MenuItem>();
        for (int index : menuIndex) {
            items.add(cafe.getMenus().get(index));
        }
        cafe.addOrder(customer, items);
    }
}
