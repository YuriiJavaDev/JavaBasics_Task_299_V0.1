### You are creating an interactive zoological encyclopedia that must detail different animal species, their common traits, and unique characteristics. You will be tasked with constructing a complex class hierarchy.

#### - Start with the Animal base class. Each animal has a String animalName and a void eat() method that outputs "<animal name> eats."
#### - Next, create a Mammal class that inherits from Animal. Add a unique void feedMilk() method to it that outputs "<animal name> feeds its young with milk," emphasizing the mammalian characteristic.
#### - Now create a Cat class that inherits from Mammal. Cats have their own eating habits, so override the eat() method to output "<animal name> eats fish." Additionally, add a new unique void purr() method to the Cat class that prints "<animal name> is purring."
#### - In your main method, create a Cat object. Name it "Murka" by assigning this value to the animalName field. Then demonstrate all of its abilities and features by calling the eat(), feedMilk(), and purr() methods. Your encyclopedia should detail:

```
Murka eats fish.
Murka feeds her babies with milk.
Murka purrs.
```

```java
public class Solution {
    public static void main(String[] args) {
        // Create a cat and name it
        Cat cat = new Cat();
        cat.animalName = "Murka";

        // Demonstrate all capabilities: overridden eat, unique feedMilk, and purr
        cat.eat();
        cat.feedMilk();
        cat.purr();
    }
}
```
