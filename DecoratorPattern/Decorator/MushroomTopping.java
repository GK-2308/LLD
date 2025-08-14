package DecoratorPattern.Decorator;

import DecoratorPattern.BasePizza;

public class MushroomTopping extends ToppingDecorator{
    BasePizza basePizza;
    public MushroomTopping(BasePizza basePizza){
        this.basePizza = basePizza;                         
    }
    @Override
    public int cost() {
        return basePizza.cost() + 20; // Adding cost of mushroom topping
    }
}