package DecoratorPattern.Decorator;

import DecoratorPattern.BasePizza;

public class ExtraCheeseTopping extends ToppingDecorator {
    BasePizza basePizza;
    public ExtraCheeseTopping(BasePizza basePizza){
        this.basePizza = basePizza;
    }
    @Override
    public int cost() {
        return basePizza.cost() + 50; // Adding cost of extra cheese topping
    }
}
