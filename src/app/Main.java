package app;

public class Main {

    public void main(String[] args) {

        DataRepository dataRepository = new DataRepository();
        dataRepository.addUser("Tom");
        dataRepository.addUser("Jack");
        dataRepository.addUser("Lucy");

        DataHandler handler = new DataHandler(dataRepository);
        UIOperator operator = new UIOperator();

        try {
            operator.getOutput(handler.getAllUsers());
            operator.getOutput(handler.getUserById(2L));
        } catch (RuntimeException ex) {
            System.out.println(ex.getMessage());
        }

    }
}