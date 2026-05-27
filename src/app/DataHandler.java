package app;

import java.util.List;

public class DataHandler {

    private final DataRepository dataRepository;

    public DataHandler(DataRepository dataRepository) {
        this.dataRepository = dataRepository;
    }

    public String getAllUsers() {
        List<User> users = dataRepository.getData();
        if (users.isEmpty()) {
            throw new IllegalStateException("No data!");
        }

        int count = 1;
        StringBuilder sb = new StringBuilder();
        for (User user : users) {
            sb.append(String.format("%d) %s (id: %d)%n", count++, user.getName(), user.getId()));
        }

        return "ALL NAMES:\n" + sb;
    }

    public String getUserById(Long id) {
        User user = dataRepository.getUserById(id);
        return String.format("User with id %d: %s", id, user.getName());
    }
}