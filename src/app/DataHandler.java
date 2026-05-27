package app;

public class DataHandler {

    private final DataRepository dataRepository;

    public DataHandler(DataRepository dataRepository) {
        this.dataRepository = dataRepository;
    }

    //В методі getAllUsers видалити атомік інтежер і використати або цикл for each, або блочну лямбду з counter в середині
    //Відповідь: якщо getData() повертає список користувачів, то не бачу сенсу робити зазначені зміни
    public String getAllUsers() {
        return dataRepository.getData();
    }

    //В хендлері переназвати метод getUserByKey на getUserById.
    public String getUserById(Long id) {
        User user = dataRepository.getUserById(id);
        return String.format("User with id %d: %s", id, user.getName());
    }
}