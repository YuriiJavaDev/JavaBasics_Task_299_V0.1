# Zoological Encyclopedia: Complex Hierarchies (JavaBasics_Task_299_V0.1)

## 📖 Description
In biological and technical modeling, objects often belong to nested categories. This project demonstrates a **Three-Tier Inheritance Hierarchy**: `Animal` (Base) → `Mammal` (Intermediate) → `Cat` (Leaf). Each level adds or refines logic. The `Mammal` class introduces traits common to all mammals, while the `Cat` class provides specialized implementations (overriding `eat()`) and unique behaviors (`purr()`). This demonstrates how Java handles a chain of responsibility and state across multiple generations of classes.

## 📋 Requirements Compliance
- **Multilevel State Management**: Inherited the `animalName` field from the root to the leaf.
- **Intermediate Specialization**: Added `feedMilk()` in the `Mammal` class, making it available to all future mammal subclasses.
- **Method Overriding**: Redefined `eat()` in `Cat` to reflect specific dietary habits.
- **Terminal Specialization**: Added `purr()`, a method unique only to the `Cat` class.
- **Professional Structure**: Organized into `animal`, `mammal`, `cat`, and `app` packages for maximum modularity.

## 🚀 Architectural Stack
- Java 8+ (Inheritance, Method Overriding, Encapsulation, Packages)

## 🏗️ Implementation Details
- **Animal**: The root superclass providing identity and general eating behavior.
- **Mammal**: Adds the specific characteristic of nursing young.
- **Cat**: The final specialized class with custom eating and unique purring logic.
- **EncyclopediaLauncherApp**: The bootstrap class for demonstrating the object's full range of actions.

## 📋 Expected result
```text
Murka eats fish.
Murka feeds her babies with milk.
Murka purrs.
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_299/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── app/
    │                 │   └── EncyclopediaLauncherApp.java
    │                 └── animal/
    │                     ├── Animal.java
    │                     └── mammal/
    │                         ├── Mammal.java
    │                         └── cat/
    │                             └── Cat.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.animal.mammal.cat.Cat;

public class EncyclopediaLauncherApp {

    public static void main(String[] args) {

        Cat cat = new Cat();
        cat.animalName = "Murka";

        cat.eat();      // Overridden in Cat
        cat.feedMilk(); // Inherited from Mammal
        cat.purr();     // Specific to Cat
    }
}
```
```java
package com.yurii.pavlenko.animal;

public class Animal {
    public String animalName;

    public void eat() {
        System.out.println(animalName + " eats.");
    }
}
```
```java
package com.yurii.pavlenko.animal.mammal;

import com.yurii.pavlenko.animal.Animal;

public class Mammal extends Animal {

    public void feedMilk() {
        System.out.println(animalName + " feeds her babies with milk.");
    }
}
```
```java
package com.yurii.pavlenko.animal.mammal.cat;

import com.yurii.pavlenko.animal.mammal.Mammal;

public class Cat extends Mammal {

    @Override
    public void eat() {
        System.out.println(animalName + " eats fish.");
    }

    public void purr() {
        System.out.println(animalName + " purrs.");
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
