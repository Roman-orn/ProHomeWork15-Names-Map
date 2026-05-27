package app;

import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class DataHandler {

    private final DataRepository dataRepository;

    public DataHandler(DataRepository dataRepository) {
        this.dataRepository = dataRepository;
    }

    public String getAllUsers() {
        Map<Long, User> usersMap = dataRepository.getData();
        if (usersMap == null || usersMap.isEmpty()) {
            throw new IllegalStateException("No data!");
        }

        StringBuilder sb = new StringBuilder();
        AtomicInteger count = new AtomicInteger(1);
        usersMap.forEach((key, user) ->
                sb.append(String.format("%d) %s (id: %d)%n",
                        count.getAndIncrement(), user.getName(), user.getId())));

        return "ALL NAMES:\n" + sb;
    }

    public String getUserByKey(Long id) {
        User user = dataRepository.getUserById(id);
        if (user == null) {
            throw new UserNotFoundException(String.format("User with id %d: Not found!", id));
        }

        return String.format("User with id %d: %s", id, user.getName());
    }
}