package openendedlab;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
public class cookingcontest {
    private LocalDate contestDate;
    private double prize;
    private List<chef> chefs = new ArrayList<>();
    private List<recipe> allRecipes = new ArrayList<>();

    public cookingcontest(LocalDate date, double prize) {
        this.contestDate = date;
        this.prize = prize;
    }
    public LocalDate getContestDate() {return contestDate;}
    public double getPrize() {return prize;}
    public void addChef(chef chef) {
        chefs.add(chef);
        allRecipes.addAll(chef.recipes);
    }

    public void printRatings() {
        System.out.println("Chef Ratings:");
        for (chef chef : chefs) {
            System.out.println("Chef ID: " + chef.id  +"|Name : "+chef.name+"  | Rating: " + chef.getaverageRating());
        }

        System.out.println("\nRecipe Ratings:");
        for (recipe recipe : allRecipes) {
            System.out.println("Recipe Name: " + recipe.getname()  + " | Rating: " + recipe.getaverageRating());

        }
    }
}
