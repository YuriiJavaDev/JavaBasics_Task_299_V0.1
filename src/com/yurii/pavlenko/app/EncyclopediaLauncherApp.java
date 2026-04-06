package com.yurii.pavlenko.app;

import com.yurii.pavlenko.animal.mammal.cat.Cat;

/**
 * Entry point for demonstrating the complex animal hierarchy.
 */
public class EncyclopediaLauncherApp {

    public static void main(String[] args) {
        // Instantiate the specialized Cat object
        Cat cat = new Cat();
        cat.animalName = "Murka";

        // Demonstrate the full range of inherited and overridden behaviors
        cat.eat();      // Overridden in Cat
        cat.feedMilk(); // Inherited from Mammal
        cat.purr();     // Specific to Cat
    }
}