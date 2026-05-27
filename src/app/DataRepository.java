package app;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class DataRepository {

    private final Map<Long, User> usersMap = new ConcurrentHashMap<>();
    private final AtomicLong counter = new AtomicLong(1);

    public void addUser(String name) {
        Long id = counter.getAndIncrement();
        User user = new User(id, name);
        usersMap.put(id, user);
    }

    public List<User> getData() {
        List<User> users = new ArrayList<>();
        users.addAll(usersMap.values());
        return users;
    }

    public User getUserById(Long id) {
        User user = usersMap.get(id);
        if (user == null) {
            throw new UserNotFoundException(String.format("User with id %d: Not found!", id));
        }
        return user;
    }
}