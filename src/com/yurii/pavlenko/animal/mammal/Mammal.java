package com.yurii.pavlenko.animal.mammal;

import com.yurii.pavlenko.animal.Animal;

/**
 * Intermediate class representing mammals with nursing capabilities.
 */
public class Mammal extends Animal {

    /**
     * Characteristic behavior of all mammals.
     */
    public void feedMilk() {
        System.out.println(animalName + " feeds her babies with milk.");
    }
}