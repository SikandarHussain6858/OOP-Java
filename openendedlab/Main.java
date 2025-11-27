package openendedlab;


import java.time.LocalDate;

public class Main {
        public static void main(String[] args) {
        // Create Recipes
        recipe recipe1 = new recipe("Chocolate Cake", "Flour, sugar, cocoa, eggs, butter");
        recipe recipe2 = new recipe("Pasta Alfredo", "Pasta, cream, garlic, cheese");
        recipe recipe3 = new recipe("Chicken Biryani", "Rice, chicken, spices, yogurt");
        recipe recipe4 = new recipe("Fruit Salad", "Banana, apple, orange, grapes");

        // Create Senior Chef
        seniorchef seniorChef1 = new seniorchef("SC101","Abdullah", 10);
        seniorChef1.addRecipe(recipe1);
        seniorChef1.addRecipe(recipe2);

        // Create another Senior Chef
        seniorchef seniorChef2 = new seniorchef("SC102","Ahmed", 15);
        seniorChef2.addRecipe(recipe3);

        // Create Junior Chef assigned to a Senior Chef
        juniorchef juniorChef1 = new juniorchef("JC201","Hassan",seniorChef1);
        juniorChef1.addRecipe(recipe4);
        // Rate Chefs
        seniorChef1.addRating(3);
        seniorChef2.addRating(4);

        // Rate Recipes
        recipe1.addRating(4.5);
        recipe2.addRating(4.2);
        recipe3.addRating(4.9);
        recipe4.addRating(3.8);
        
        // Create Contest
        cookingcontest contest = new cookingcontest(LocalDate.of(2025, 5, 10), 5000.0);
        contest.addChef(seniorChef1);
        contest.addChef(seniorChef2);
        contest.addChef(juniorChef1);

        // Print All Ratings
        contest.printRatings();
    }
}
