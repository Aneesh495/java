/**
 * HW-09 -- Ride
 * <p>
 * This program creates a Ride class
 *
 * @author Aneesh Krishna Parthasarathy, L04
 * @version October 22, 2024
 */
public class Ride {
    private String color;
    private int maxRiders;
    private int minHeight;
    private String name;

    public Ride() {
        this.name = "";
        this.color = "";
        this.maxRiders = 0;
        this.minHeight = 0;
    }

    public Ride(String name, String color, int minHeight, int maxRiders) {
        this.name = name;
        this.color = color;
        this.minHeight = minHeight;
        this.maxRiders = maxRiders;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o instanceof Ride) {
            Ride otherRide = (Ride) o;
            return this.name.equals(otherRide.name) && this.color.equals(otherRide.color) &&
                    this.minHeight == otherRide.minHeight && this.maxRiders == otherRide.maxRiders;
        }
        return false;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getMaxRiders() {
        return maxRiders;
    }

    public void setMaxRiders(int maxRiders) {
        this.maxRiders = maxRiders;
    }

    public int getMinHeight() {
        return minHeight;
    }

    public void setMinHeight(int minHeight) {
        this.minHeight = minHeight;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String toString() {
        return "Name: " + name + "\nColor: " + color + "\nMinHeight: " + minHeight + " inches" +
                "\nMaxRiders: " + maxRiders;
    }
}