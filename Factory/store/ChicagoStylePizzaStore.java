package store;

import pizza.ChicagoStyleCheesePizza;
import pizza.ChicagoStyleClamPizza;
import pizza.ChicagoStylePepperoniPizza;
import pizza.ChicagoStyleVeggiePizza;
import pizza.Pizza;

public class ChicagoStylePizzaStore extends StorePizza {

    @Override
    protected Pizza createPizza(String type) {
        Pizza pizza;

        switch (type) {
            case "cheese":
                pizza = new ChicagoStyleCheesePizza();
                break;

            case "pepperoni":
                pizza = new ChicagoStylePepperoniPizza();
                break;

            case "clam":
                pizza = new ChicagoStyleClamPizza();
                break;

            case "veggie":
                pizza = new ChicagoStyleVeggiePizza();
                break;

            default:
                pizza = new ChicagoStyleCheesePizza();
                break;
        }

        return pizza;
    }

}
