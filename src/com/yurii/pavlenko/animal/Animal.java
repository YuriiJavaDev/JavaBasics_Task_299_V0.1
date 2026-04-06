package com.yurii.pavlenko.animal;

/**
 * The root class of the zoological hierarchy.
 */
public class Animal {
    public String animalName;

    /**
     * General eating behavior for any animal.
     */
    public void eat() {
        System.out.println(animalName + " eats.");
    }
}