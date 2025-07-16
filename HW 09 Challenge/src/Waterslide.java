/**
 * HW-09 -- Waterslide
 * <p>
 * This program creates an AmusementPark class
 *
 * @author Aneesh Krishna Parthasarathy, L04
 * @version October 22, 2024
 */
public class Waterslide extends Ride {
    private double splashDepth;

    public Waterslide(String name, String color, int minHeight, int maxRiders, double splashDepth) {
        setName(name);
        setColor(color);
        setMinHeight(minHeight);
        setMaxRiders(maxRiders);
        this.splashDepth = splashDepth;
    }

    public double getSplashDepth() {
        return splashDepth;
    }

    public void setSplashDepth(double splashDepth) {
        this.splashDepth = splashDepth;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o instanceof Ride) {
            Waterslide otherSlide = (Waterslide) o;
            if (this.getName().equals(otherSlide.getName()) && this.getColor().equals(otherSlide.getColor())
                    && this.getMinHeight() == otherSlide.getMinHeight() &&
                    this.getMaxRiders() == otherSlide.getMaxRiders() &&
                    this.getSplashDepth() == otherSlide.getSplashDepth()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return "Name: " + getName() + "\nColor: " + getColor() + "\nMinHeight: " + getMinHeight() + " inches" +
                "\nMaxRiders: " + getMaxRiders() + "\nSplashDepth: " + splashDepth + " feet";
    }
}