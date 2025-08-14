# Strategy Pattern

## 📌 Overview
The **Strategy Pattern** is a **behavioral design pattern** that allows you to define a family of algorithms, put each of them in a separate class, and make them interchangeable at runtime.

Instead of hardcoding a specific behavior into a class, the Strategy Pattern lets you **inject** the behavior you want, making the code more flexible and reusable.

---

## 🎯 Why We Need It
1. **Separate behavior from context**  
   - Keep the code that uses a behavior separate from the code that implements it.

2. **Easily switch algorithms at runtime**  
   - Choose different strategies without modifying the client code.

3. **Avoid large `if-else` or `switch` statements**  
   - Replace conditional logic with polymorphism.

4. **Follow the Open/Closed Principle**  
   - Add new algorithms without changing existing classes.

---

## 🛠 Structure
The Strategy Pattern typically has:
- **Context**: The class that uses a strategy object.
- **Strategy (interface/abstract class)**: Common interface for all algorithms.
- **Concrete Strategies**: Different implementations of the algorithm.

---

## 💡 Example (JavaScript)

```javascript
// Strategy interface
class PaymentStrategy {
  pay(amount) {
    throw new Error("Method not implemented");
  }
}

// Concrete Strategies
class CreditCardPayment extends PaymentStrategy {
  pay(amount) {
    console.log(`Paid $${amount} using Credit Card`);
  }
}

class PayPalPayment extends PaymentStrategy {
  pay(amount) {
    console.log(`Paid $${amount} using PayPal`);
  }
}

class CryptoPayment extends PaymentStrategy {
  pay(amount) {
    console.log(`Paid $${amount} using Cryptocurrency`);
  }
}

// Context
class ShoppingCart {
  constructor(paymentStrategy) {
    this.paymentStrategy = paymentStrategy;
  }

  setPaymentStrategy(paymentStrategy) {
    this.paymentStrategy = paymentStrategy;
  }

  checkout(amount) {
    this.paymentStrategy.pay(amount);
  }
}

// Usage
const cart = new ShoppingCart(new CreditCardPayment());
cart.checkout(100); // Paid $100 using Credit Card

cart.setPaymentStrategy(new PayPalPayment());
cart.checkout(200); // Paid $200 using PayPal

cart.setPaymentStrategy(new CryptoPayment());
cart.checkout(300); // Paid $300 using Cryptocurrency
