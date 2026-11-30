package cafe1;

import java.util.Vector;

// 계정 저장소. 지금은 배열(Vector) 버전, 나중에 SQLite 버전으로 갈아끼운다
public interface UserRepository {
    User findById(String id);
    void save(User user);
    Vector<User> findAll();
}
