/**
 * HW-09 -- Rollercoaster
 * <p>
 * This program creates a Rollercoaster class
 *
 * @author Aneesh Krishna Parthasarathy, L04
 * @version October 22, 2024
 */
public class Rollercoaster extends Ride {
    private boolean simulated;

    public Rollercoaster(String name, String color, int minHeight, int maxRiders, boolean simulated) {
        setName(name);
        setColor(color);
        setMinHeight(minHeight);
        setMaxRiders(maxRiders);
        this.simulated = simulated;
    }

    public boolean isSimulated() {
        return simulated;
    }

    public void setSimulated(boolean simulated) {
        this.simulated = simulated;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o instanceof Rollercoaster) {
            Rollercoaster otherCoaster = (Rollercoaster) o;
            if (this.getName().equals(otherCoaster.getName()) && this.getColor().equals(otherCoaster.getColor())
                    && this.getMinHeight() == otherCoaster.getMinHeight() &&
                    this.getMaxRiders() == otherCoaster.getMaxRiders() &&
                    this.isSimulated() == otherCoaster.isSimulated()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return "Name: " + getName() + "\nColor: " + getColor() + "\nMinHeight: " + getMinHeight() + " inches" +
                "\nMaxRiders: " + getMaxRiders() + "\nSimulated: " + simulated;
    }
}