package store;

import pizza.*;

public class NYStylePizzaStore extends StorePizza {
    @Override
    public Pizza createPizza(String type) {
        Pizza pizza;

        switch (type) {
            case "cheese":
                pizza = new NYStyleCheesePizza();
                break;

            case "pepperoni":
                pizza = new NYStylePepperoniPizza();
                break;

            case "clam":
                pizza = new NYStyleClamPizza();
                break;

            case "veggie":
                pizza = new NYStyleVeggiePizza();
                break;

            default:
                pizza = new NYStyleCheesePizza();
                break;
        }

        return pizza;
    }

}
