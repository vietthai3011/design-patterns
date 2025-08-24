package store;

import pizza.Pizza;

public abstract class StorePizza {

    // orderPizza là 1 method trong abstract, nó không biết sẽ nhận được loại pizza
    // nào
    public Pizza orderPizza(String type) {
        Pizza pizza = createPizza(type);

        pizza.prepare();
        pizza.bake();
        pizza.cut();
        pizza.box();

        return pizza;
    }

    protected abstract Pizza createPizza(String type);

}