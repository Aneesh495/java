/**
 * Represents a Point consisting of 3 vectors.
 * <p>Purdue University -- CS18000 -- 2024</p>
 *
 * @author Aneeshkrishna Parthasarathy
 * @version 2024-10-09
 */
public class Point {
    private double x;
    private double y;
    private double z;

    public Point(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public Point() {
        this.x = 0.0;
        this.y = 0.0;
        this.z = 0.0;
    }

    public double getX() {
        return this.x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return this.y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getZ() {
        return this.z;
    }

    public void setZ(double z) {
        this.z = z;
    }

    public boolean compareWith(Point point) {
        return ((this.x == point.x) && (this.y == point.y) && (this.z == point.z));
    }

    public String toString() {
        double a = Math.round(x * 1000.0) / 1000.0;
        double b = Math.round(y * 1000.0) / 1000.0;
        double c = Math.round(z * 1000.0) / 1000.0;
        return String.format("(x%.3f, y%.3f, z%.3f)", a, b, c);
    }
}