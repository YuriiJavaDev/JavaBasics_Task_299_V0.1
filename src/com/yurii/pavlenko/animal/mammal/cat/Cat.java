package com.yurii.pavlenko.animal.mammal.cat;

import com.yurii.pavlenko.animal.mammal.Mammal;

/**
 * Specialized class representing a cat with unique behaviors.
 */
public class Cat extends Mammal {

    /**
     * Overrides the general eating behavior with a cat-specific diet.
     */
    @Override
    public void eat() {
        System.out.println(animalName + " eats fish.");
    }

    /**
     * Unique behavior specific only to cats.
     */
    public void purr() {
        System.out.println(animalName + " purrs.");
    }
}