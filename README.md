# Observer Pattern (Java)

This project demonstrates a clear and simple implementation of the **Observer Design Pattern** in Java.

The Observer pattern establishes a **one-to-many relationship** between objects:
when the state of one object (the *Observable*) changes, all dependent objects (*Observers*) are automatically notified.

---

## 🧩 Why Use the Observer Pattern?

The Observer pattern is used when:
- You need to **react to changes** happening in another object.
- You want to **avoid tight coupling** (Observable does not need to know the observers’ concrete classes).
- You expect the number of observers to **change dynamically** at runtime.
- You want to implement **event-driven architecture**.

---

## 🌍 Real-World Examples

The pattern appears everywhere in software:

- **GUI frameworks**  
  Buttons notify listeners when clicked.

- **Real-time systems**  
  Weather stations notify display units when temperature changes.

- **Messaging & notification systems**  
  Subscribers get notified when a new message or event occurs.

- **Stock market apps**  
  When stock prices update, all screens and charts update automatically.

- **File watchers**  
  Tools react when a file changes (compilers, build tools, IDEs).

---

## 🎯 What This Implementation Shows

- Creating an `Observable` that manages:
  - `subscribe(observer)`
  - `unsubscribe(observer)`
  - `notifyObservers()`
- Multiple concrete observers reacting to the same event.
- Support for **anonymous observers using lambda expressions**, making it flexible and dynamic.
- Runtime subscription/unsubscription.
