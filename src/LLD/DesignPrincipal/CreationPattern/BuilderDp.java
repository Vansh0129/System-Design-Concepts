package LLD.DesignPrincipal.CreationPattern;

import java.util.*;
//--    Problem !

//public class BuilderDp {
//    public static void main(String[] args) {
//        // Constructing the object with only required details
//        BurgerMeal burgerMeal = new BurgerMeal("wheat", "veg", null, null, false);
//        //drawback is we need to pass the  null and false if not need like we need the default config .
////        --Constructor telescoping:  like haveing multi-parameter multiple constructor and used call as they want
////        //Constructor telescoping-can cause extra code + if i need cheese i need to go throught un-needy constructor field
//    }
//}
//
//// Represents a customizable Burger Meal
//class BurgerMeal {
//    // Mandatory components
//    private String bun;
//    private String patty;
//
//    // Optional components
//    private String sides;
//    private List<String> toppings;
//    private boolean cheese;
//
//    // Constructor trying to handle all combinations
//    public BurgerMeal(String bun, String patty, String sides, List<String> toppings, boolean cheese) {
//        this.bun = bun;
//        this.patty = patty;
//        this.sides = sides;
//        this.toppings = toppings;
//        this.cheese = cheese;
//    }
//}


//---  Solution:-Builder pattern:   -----------------
import java.util.*;

// Represents a customizable Burger Meal
class BurgerMeal {
    // Required components
    private final String bunType;
    private final String patty;

    // Optional components
    private final boolean hasCheese;
    private final List<String> toppings;
    private final String side;
    private final String drink;

    // Private constructor to force use of Builder
    private BurgerMeal(BurgerBuilder builder) {
        this.bunType = builder.bunType;
        this.patty = builder.patty;
        this.hasCheese = builder.hasCheese;
        this.toppings = builder.toppings;
        this.side = builder.side;
        this.drink = builder.drink;
    }

    // Static nested Builder class
    public static class BurgerBuilder {
        // Required
        private final String bunType;
        private final String patty;

        // Optional
        private boolean hasCheese;
        private List<String> toppings;
        private String side;
        private String drink;

        // Builder constructor with required fields
        public BurgerBuilder(String bunType, String patty) {
            this.bunType = bunType;
            this.patty = patty;
        }

        // Method to set cheese
        public BurgerBuilder withCheese(boolean hasCheese) {
            this.hasCheese = hasCheese;
            return this;
        }

        // Method to set toppings
        public BurgerBuilder withToppings(List<String> toppings) {
            this.toppings = toppings;
            return this;
        }

        // Method to set side
        public BurgerBuilder withSide(String side) {
            this.side = side;
            return this;
        }

        // Method to set drink
        public BurgerBuilder withDrink(String drink) {
            this.drink = drink;
            return this;
        }

        // Final build method
        public BurgerMeal build() {
            return new BurgerMeal(this);
        }
    }
}

public class BuilderDp {
    public static void main(String[] args) {
        // Creating burger with only required fields
        BurgerMeal plainBurger = new BurgerMeal.BurgerBuilder("wheat", "veg")
                .build();

        // Burger with cheese only
        BurgerMeal burgerWithCheese = new BurgerMeal.BurgerBuilder("wheat", "veg")
                .withCheese(true)
                .build();

        // Fully loaded burger
        List<String> toppings = Arrays.asList("lettuce", "onion", "jalapeno");
        BurgerMeal loadedBurger = new BurgerMeal.BurgerBuilder("multigrain", "chicken")
                .withCheese(true)
                .withToppings(toppings)
                .withSide("fries")
                .withDrink("coke")
                .build();
    }
}

