package app;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

public class DataRepository {

    private final Map<Long, User> usersMap = new HashMap<>();
    private final AtomicLong counter = new AtomicLong(1);

    public void addUser(String name) {
        Long id = counter.getAndIncrement();
        User user = new User(id, name);
        usersMap.put(id, user);
    }

    //Метод getData має повертати список користувачів, а не мапу.
    public String getData() {
        if (usersMap.isEmpty()) {
            throw new IllegalStateException("No data!");
        }

        int count = 1;
        StringBuilder sb = new StringBuilder();
        for (User user : usersMap.values()) {
            sb.append(String.format("%d) %s (id: %d)%n", count++, user.getName(), user.getId()));
        }

        return "ALL NAMES:\n" + sb;
    }

    public User getUserById(Long id) {
        //Перенести перевірку на null з метода getUserByKey в метод репозиторія
        User user = usersMap.get(id);
        if (user == null) {
            throw new UserNotFoundException(String.format("User with id %d: Not found!", id));
        }
        return user;
    }
}