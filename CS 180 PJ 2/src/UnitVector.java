/**
 * Represents a Unit Vector.
 * <p>Purdue University -- CS18000 -- 2024</p>
 *
 * @author Aneeshkrishna Parthasarathy
 * @version 2024-10-09
 */
public class UnitVector {

    private double i;
    private double j;
    private double k;

    // Constructor with components
    public UnitVector(double i, double j, double k) {
        this.i = i;
        this.j = j;
        this.k = k;
        normalize();
    }

    // Constructor with points
    public UnitVector(Point start, Point end) {
        this.i = end.getX() - start.getX();
        this.j = end.getY() - start.getY();
        this.k = end.getZ() - start.getZ();
        normalize();
    }

    // Default constructor
    public UnitVector() {
        this.i = 0.000;
        this.j = 0.000;
        this.k = 0.000;
    }

    // Normalize the vector to unit length
    private void normalize() {
        double magnitude = Math.sqrt(i * i + j * j + k * k);
        if (magnitude == 0) {
            this.i = 0.000;
            this.j = 0.000;
            this.k = 0.000;
        } else if (Math.abs(magnitude - 1.000) > 0.0001) {  // Precision check
            this.i /= magnitude;
            this.j /= magnitude;
            this.k /= magnitude;
        }
    }

    public double getI() {
        return this.i;
    }

    public double getJ() {
        return this.j;
    }

    public double getK() {
        return this.k;
    }

    public boolean compareWith(UnitVector vector) {
        return Math.abs(this.i - vector.getI()) < 0.0001 &&
                Math.abs(this.j - vector.getJ()) < 0.0001 &&
                Math.abs(this.k - vector.getK()) < 0.0001;
    }

    public UnitVector crossProduct(UnitVector b) {
        double crossI = this.j * b.k - this.k * b.j;  // Renamed from 'i'
        double crossJ = this.k * b.i - this.i * b.k;  // Renamed from 'j'
        double crossK = this.i * b.j - this.j * b.i;  // Renamed from 'k'
        UnitVector result = new UnitVector(crossI, crossJ, crossK);
        return result;
    }

    // Updated toString method
    public String toString() {
        if (Math.abs(i) < 0.0001 && Math.abs(j) < 0.0001 && Math.abs(k) < 0.0001) {
            return "<InvalidUnitVector>";
        }
        // Formatting and rounding to 3 decimal places
        return String.format("<%.3fi, %.3fj, %.3fk>",
                Math.round(i * 1000.0) / 1000.0,
                Math.round(j * 1000.0) / 1000.0,
                Math.round(k * 1000.0) / 1000.0);
    }
}