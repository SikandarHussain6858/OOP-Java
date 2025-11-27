package openendedlab;
// creating class recipe which implements ratable
public class recipe implements ratable {
    private String name;
    private String description;
    private int ratingCount;
    private double totalRating;

    public recipe(String name, String description) {
        this.name = name;
        this.description = description;
    }
    public String getname() {return name;}
    public String getDescription() {return description;}
    public void addRating(double rating) {
        totalRating += rating;
        ratingCount++;
    }
    public double getaverageRating() {
        if (ratingCount == 0) {return 0.0;}
        return totalRating / ratingCount;}
    // Override equals and hashCode methods
    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;
        if (!(obj instanceof recipe)) return false;
        recipe other = (recipe) obj;
        return this.name.equalsIgnoreCase(other.name);
    }
    @Override
    public int hashCode() {return name.hashCode();}
    @Override
    public void addRating(int rating) {
        throw new UnsupportedOperationException("Unimplemented method 'addRating'");
    }
}