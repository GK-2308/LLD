package DecoratorPattern;

import DecoratorPattern.Decorator.ExtraCheeseTopping;
import DecoratorPattern.Decorator.MushroomTopping;

public class Main {
    public static void main(String[] args) {
        BasePizza farmhouse = new Farmhouse();
        System.out.println("Cost of Farmhouse pizza: " + farmhouse.cost());

        BasePizza margherita = new Margherita();
        System.out.println("Cost of Margherita pizza: " + margherita.cost());

        // You can add decorators here to enhance the pizzas
        // For example, adding cheese topping to Farmhouse pizza
        BasePizza farmhouseWithCheese = new ExtraCheeseTopping(farmhouse);
        System.out.println("Cost of Farmhouse pizza with cheese: " + farmhouseWithCheese.cost());
        BasePizza margheritaCheeseMushroom= new ExtraCheeseTopping(new MushroomTopping(margherita));
        System.out.println("Cost of Margherita pizza with extra cheese and mushroom topping: " + margheritaCheeseMushroom.cost());
    }
}
