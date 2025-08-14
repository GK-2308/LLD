# Decorator Pattern

## 📌 What is the Decorator Pattern?

The **Decorator Pattern** is a structural design pattern that allows behavior to be dynamically added to individual objects **without modifying their existing code** or affecting other objects of the same class.  
It works by wrapping the original object inside a "decorator" object that provides additional functionality before/after delegating calls to the wrapped object.

---

## 💡 Why Do We Need It?

1. **Extend functionality without modifying source code**
   - Perfect when you can’t (or shouldn’t) change the original class.
   - Avoids violating the **Open-Closed Principle** (OCP) — classes should be open for extension but closed for modification.

2. **Add features dynamically at runtime**
   - You can stack multiple decorators to combine behaviors flexibly.

3. **Avoid creating endless subclasses**
   - Instead of making `CoffeeWithMilk`, `CoffeeWithSugar`, `CoffeeWithMilkAndSugar`, etc.,  
     you can create `MilkDecorator` and `SugarDecorator` and apply them as needed.

---

## 🛠 Key Points

- **Type Safety:** Decorators usually implement the same interface (or inherit from the same abstract class) as the object they wrap.
- **Composition over Inheritance:** Instead of inheriting functionality, decorators *compose* it by holding a reference to the original object.
- **Flexible Layering:** Multiple decorators can be chained.

---

---

---

## ✅ Advantages

- **Flexibility in adding/removing behaviors at runtime** — You can wrap or unwrap decorators dynamically.
- **No subclass explosion** — Avoids creating dozens of subclasses for each possible feature combination.
- **Supports the Single Responsibility Principle** — Each decorator focuses on adding a single, specific behavior.
- **Reusability** — The same decorator can be used across multiple different components.
- **Composition over inheritance** — Promotes more maintainable and modular code.

---

## ⚠️ Limitations

- **Increased complexity** — Multiple decorators can make the call stack harder to trace.
- **Order sensitivity** — The order in which decorators are applied can affect the behavior.
- **Harder debugging** — Layers of wrapping can make it tricky to pinpoint where an issue occurs.
- **Overhead** — Wrapping many decorators around an object may cause slight performance overhead.

---

## 🎯 When to Use

- When you want to **add responsibilities to individual objects** dynamically and transparently.
- When extending behavior via **subclassing is impractical** due to class explosion.
- When you need to **follow the Open-Closed Principle** — extend functionality without modifying existing code.
- When you want **different combinations of features** without creating a separate class for each combination.
- When you need **optional features** that can be mixed and matched at runtime.

---




```javascript

// Component
class Coffee {
  getDescription() {
    return "Simple Coffee";
  }

  getCost() {
    return 5.0;
  }
}

// Decorator base
class CoffeeDecorator {
  constructor(coffee) {
    this.coffee = coffee;
  }

  getDescription() {
    return this.coffee.getDescription();
  }

  getCost() {
    return this.coffee.getCost();
  }
}

// MilkDecorator
class MilkDecorator extends CoffeeDecorator {
  getDescription() {
    return super.getDescription() + ", Milk";
  }

  getCost() {
    return super.getCost() + 1.5;
  }
}

// SugarDecorator
class SugarDecorator extends CoffeeDecorator {
  getDescription() {
    return super.getDescription() + ", Sugar";
  }

  getCost() {
    return super.getCost() + 0.5;
  }
}

// Usage
let coffee = new Coffee();
coffee = new MilkDecorator(coffee);
coffee = new SugarDecorator(coffee);

console.log(coffee.getDescription()); // Simple Coffee, Milk, Sugar
console.log(coffee.getCost());        // 7.0
