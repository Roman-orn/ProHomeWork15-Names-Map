package app;

public class Main {

    public void main(String[] args) {

        DataRepository dataRepository = new DataRepository();
        dataRepository.addUser(125L, "Tom");
        dataRepository.addUser(380L, "Jack");
        dataRepository.addUser(547L, "Lucy");

        DataHandler handler = new DataHandler(dataRepository);
        UIOperator operator = new UIOperator();

        try {
            operator.getOutput(handler.getAllUsers());
            operator.getOutput(handler.getUserByKey(125L));
        } catch (RuntimeException ex) {
            System.out.println(ex.getMessage());
        }

    }
}