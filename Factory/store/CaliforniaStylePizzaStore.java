package store;

import pizza.CaliforniaStyleCheesePizza;
import pizza.CaliforniaStyleClamPizza;
import pizza.CaliforniaStylePepperoniPizza;
import pizza.CaliforniaStyleVeggiePizza;
import pizza.Pizza;

public class CaliforniaStylePizzaStore extends StorePizza {

    @Override
    protected Pizza createPizza(String type) {
        Pizza pizza;

        switch (type) {
            case "cheese":
                pizza = new CaliforniaStyleCheesePizza();
                break;

            case "pepperoni":
                pizza = new CaliforniaStylePepperoniPizza();
                break;

            case "clam":
                pizza = new CaliforniaStyleClamPizza();
                break;

            case "veggie":
                pizza = new CaliforniaStyleVeggiePizza();
                break;

            default:
                pizza = new CaliforniaStyleCheesePizza();
                break;
        }

        return pizza;
    }

}
