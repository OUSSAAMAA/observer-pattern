package obs;

public class ObserverImpl2 implements Observer {
    @Override
    public void update(int newState) {
        System.out.println("ObserverImpl2 update new value: " + newState);
    }
}
