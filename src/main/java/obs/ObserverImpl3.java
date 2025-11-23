package obs;

public class ObserverImpl3 implements Observer {
    @Override
    public void update(int newState) {
        System.out.println("ObserverImpl3 update new value: " + newState);
    }
}
