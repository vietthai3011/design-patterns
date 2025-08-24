package Strategy;
public class Main {

    public static void main(String[] args) {
        Vehicle mer = new Mer();

        mer.performSound();

        Vehicle bmw = new Mer();
        bmw.performSound();

        bmw.setSound(new Small());

        bmw.performSound();
    }
}