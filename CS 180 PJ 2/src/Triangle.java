/**
 * Represents a Triangle with 3 points.
 * <p>Purdue University -- CS18000 -- 2024</p>
 *
 * @author Aneeshkrishna Parthasarathy
 * @version 2024-10-09
 */
public class Triangle {
    private final UnitVector surfaceNormal;
    private Point vertexA;
    private Point vertexB;
    private Point vertexC;

    public Triangle(Point vertexA, Point vertexB, Point vertexC) {
        this.vertexA = vertexA;
        this.vertexB = vertexB;
        this.vertexC = vertexC;
        UnitVector ab = new UnitVector(vertexA, vertexB);
        UnitVector ac = new UnitVector(vertexA, vertexC);
        this.surfaceNormal = ab.crossProduct(ac);
    }

    public Triangle() {
        this.vertexA = new Point(0.000, 0.000, 0.000);
        this.vertexB = new Point(0.000, 0.000, 0.000);
        this.vertexC = new Point(0.000, 0.000, 0.000);
        this.surfaceNormal = new UnitVector(0.000, 0.000, 0.000);
    }

    public Point getVertexA() {
        return this.vertexA;
    }

    public Point getVertexB() {
        return this.vertexB;
    }

    public Point getVertexC() {
        return this.vertexC;
    }

    public UnitVector getSurfaceNormal() {
        return this.surfaceNormal;
    }

    public Point[] getVertices() {
        return new Point[]{this.vertexA, this.vertexB, this.vertexC};
    }

    public boolean compareWith(Triangle triangle) {
        return this.vertexA.compareWith(triangle.vertexA) &&
                this.vertexB.compareWith(triangle.vertexB) &&
                this.vertexC.compareWith(triangle.vertexC) &&
                this.surfaceNormal.compareWith(triangle.surfaceNormal);
    }

    public String toString() {
        if ((vertexA.compareWith(vertexB)) || (vertexA.compareWith(vertexC)) || (vertexB.compareWith(vertexC))) {
            return "[Invalid Triangle]";
        }
        if (surfaceNormal.toString().equals("<InvalidUnitVector>")) {
            return "[Invalid Triangle]";
        } else {
            return String.format("[A%s; B%s; C%s; N%s]",
                    vertexA.toString(),
                    vertexB.toString(),
                    vertexC.toString(),
                    surfaceNormal);
        }
    }
}