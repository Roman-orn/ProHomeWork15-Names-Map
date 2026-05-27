package app;

import java.util.HashMap;
import java.util.Map;

public class DataRepository {

    private final Map<Long, User> usersMap = new HashMap<>();

    public void addUser(Long id, String name) {
        User user = new User(id, name);
        usersMap.put(id, user);
    }

    public Map<Long, User> getData() {
        return usersMap;
    }

    public User getUserById(Long id) {
        return usersMap.get(id);
    }
}