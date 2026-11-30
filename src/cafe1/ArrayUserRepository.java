package cafe1;

import java.util.Vector;

// 계정을 Vector 에 담아 두는 저장소
public class ArrayUserRepository implements UserRepository {
    private Vector<User> users = new Vector<User>();

    // 아이디로 찾기. 없으면 null
    public User findById(String id) {
        for (User user : users) {
            if (user.getId().equals(id)) return user;
        }
        return null;
    }

    // 같은 아이디가 있으면 바꾸고, 없으면 새로 추가
    public void save(User user) {
        User old = findById(user.getId());
        if (old != null) {
            users.remove(old);
        }
        users.add(user);
    }

    public Vector<User> findAll() {
        return users;
    }
}
