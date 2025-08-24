public class ChocolateBoiler {
    private boolean boiler;
    private boolean empty;

    private volatile static ChocolateBoiler chocolateBoiler;

    private ChocolateBoiler() {
        boiler = false;
        empty = false;
    }

    public static ChocolateBoiler getInstance() {
        if (chocolateBoiler == null)
            synchronized (Singleton.class) {
                if (chocolateBoiler == null)
                    chocolateBoiler = new ChocolateBoiler();
            }

        return chocolateBoiler;
    }

    public void fill() {
        if (isEmpty()) {
            boiler = false;
            empty = true;
            // fill the boiler with milk/chocolate mixture
        }
    }

    public void drain() {
        if (!isEmpty() && isBoiler()) {
            // drain the boiler with milk and chocolate
            empty = true;
        }
    }

    public void boil() {
        if (!isEmpty() && !isBoiler()) {
            boiler = true;
            // bring the the content to a boil
        }
    }

    public boolean isBoiler() {
        return boiler;
    }

    public void setBoiler(boolean boiler) {
        this.boiler = boiler;
    }

    public boolean isEmpty() {
        return empty;
    }

    public void setEmpty(boolean empty) {
        this.empty = empty;
    }
}
