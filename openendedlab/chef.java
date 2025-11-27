package openendedlab;
import java.util.ArrayList;
import java.util.List;
abstract class chef implements ratable {
    protected String id;
    protected String name;
    protected List<recipe> recipes = new ArrayList<>();
    protected double totalRating;
    protected int ratingCount;
    chef( String id, String name) {
        this.id = id;
        this.name = name;
    }
    public abstract void addRecipe(recipe recipe);
    public void addRating(int rating) {
        totalRating += rating;
        ratingCount++;
    }
    public double getaverageRating() {
        if (ratingCount == 0) {
            return 0;
        }
        return totalRating / ratingCount;
    }
    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;
        if (!(obj instanceof chef)) return false;
        chef other = (chef) obj;
        return this.id.equalsIgnoreCase(other.id);
    }
    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
class seniorchef extends chef {
    private int experience;
    public seniorchef(String id,String name, int experience) {
        super(id,name);
        this.experience = experience;
    }
    public int getExperience() {
        return experience;
    }
    public void setExperience(int experience) {
        this.experience = experience;
    }
    @Override
    public void addRecipe(recipe recipe) {
        if (recipes.size() < 3) {
            recipes.add(recipe);
        } else {
            throw new IllegalArgumentException("Senior chefs can only submit up to 3 recipes.");
        }
    }
}
class juniorchef extends chef {
    private seniorchef supervisor;

    public seniorchef getSupervisor() {
        return supervisor;
    }

    public void setSupervisor(seniorchef supervisor) {
        this.supervisor = supervisor;
    }
    public juniorchef(String id ,String name, seniorchef supervisor) {
        super(id,name); 
        this.supervisor = supervisor;
    }
    @Override
    public void addRecipe(recipe recipe) {
        if (recipes.isEmpty()) {
            recipes.add(recipe);
        } else {
            throw new IllegalArgumentException("Junior chefs can only 1 recipe.");
        }
    }
}