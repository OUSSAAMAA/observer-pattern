package obs;

public class ObserverImpl1  implements Observer {
    @Override
    public void update(int newState) {
        System.out.println("ObserverImpl1 update new value: " + newState);
    }
}
