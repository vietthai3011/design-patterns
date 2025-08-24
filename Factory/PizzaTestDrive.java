import store.ChicagoStylePizzaStore;
import store.NYStylePizzaStore;
import store.StorePizza;

public class PizzaTestDrive {
    public static void main(String[] args) {
        StorePizza nyPizza = new NYStylePizzaStore();
        StorePizza chicagoStore = new ChicagoStylePizzaStore();

        nyPizza.orderPizza("123");
        chicagoStore.orderPizza("Cheese");
    }
}
