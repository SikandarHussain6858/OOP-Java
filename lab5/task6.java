package lab5;
class Fan{
    public static final int SLOW = 1;
    public static final int MEDIUM = 2;
    public static final int FAST = 3;

    private int speed;
    private boolean on;
    private double radius;
    private String color;

    public Fan() {
        this.speed = SLOW;
        this.on = false;
        this.radius = 5;
        this.color = "blue";
    }

    public int getSpeed() {
        return speed;
    }

    public boolean isOn() {
        return on;
    }

    public double getRadius() {
        return radius;
    }

    public String getColor() {
        return color;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void setOn(boolean on) {
        this.on = on;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public void setColor(String color) {
        this.color = color;
    }


    @Override
    public String toString() {
        if (on) {
            return "Fan is ON - Speed: " + speed + ", Color: " + color + ", Radius: " + radius;
        } else {
            return "Fan is OFF - Color: " + color + ", Radius: " + radius;
        }
    }
}
public class task6 {
    public static void main(String[] args) {
        Fan fan1 = new Fan();
        System.out.println(fan1.toString()); 

    
        fan1.setSpeed(Fan.FAST);
        fan1.setOn(true);
        fan1.setRadius(7);
        fan1.setColor("red");

        System.out.println(fan1.toString());
    }
}
