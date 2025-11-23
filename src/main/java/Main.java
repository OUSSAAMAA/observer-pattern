import obs.*;

public class Main {
    public static void main(String[] args) {
        Observer obs1 = new ObserverImpl1();
        Observer obs2 = new ObserverImpl2();
        Observer obs3 = new ObserverImpl3();

        ObservableImpl observable = new ObservableImpl();
        observable.subscribe(obs1);
        observable.subscribe(obs2);
        observable.subscribe(obs3);

        //Anonymous Observer
        observable.subscribe(newState -> System.out.println("this is an Anonymous Impl of Observer with custom login that can Be Embeded  state*2 =  "+newState*2));

        observable.unsubscribe(obs1);
        observable.setState(5);

    }
}
