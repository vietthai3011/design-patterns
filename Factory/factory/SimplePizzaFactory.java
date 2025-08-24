package factory;

import pizza.NYStyleCheesePizza;
import pizza.NYStylePepperoniPizza;
import pizza.NYStyleClamPizza;
import pizza.Pizza;

public class SimplePizzaFactory {

    public Pizza createPizza(String type) {
        Pizza pizza = null;

        switch (type) {
            case "cheese":
                pizza = new NYStyleCheesePizza();
                break;

            case "greek":
                pizza = new NYStylePepperoniPizza();

            case "pepperoni":
                pizza = new NYStyleClamPizza();

            default:
                pizza = new NYStyleCheesePizza();
                break;
        }
        return pizza;
    }
}
