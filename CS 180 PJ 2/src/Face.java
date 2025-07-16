/**
 * Represents a Face consisting of 2 Triangles
 * <p>Purdue University -- CS18000 -- 2024</p>
 *
 * @author Aneeshkrishna Parthasarathy
 * @version 2024-10-09
 */
public class Face {
    private Triangle[] mesh;
    private UnitVector surfaceNormal;

    public Face(Triangle one, Triangle two) {
        int sharedVertices = 0;
        if (one.getVertexA().compareWith(two.getVertexA()) || one.getVertexA().compareWith(two.getVertexB()) ||
                one.getVertexA().compareWith(two.getVertexC())) {
            sharedVertices++;
        }
        if (one.getVertexB().compareWith(two.getVertexA()) || one.getVertexB().compareWith(two.getVertexB()) ||
                one.getVertexB().compareWith(two.getVertexC())) {
            sharedVertices++;
        }
        if (one.getVertexC().compareWith(two.getVertexC()) || one.getVertexC().compareWith(two.getVertexB()) ||
                one.getVertexC().compareWith(two.getVertexC())) {
            sharedVertices++;
        }
        boolean normalEquals = one.getSurfaceNormal().compareWith(two.getSurfaceNormal());
        this.mesh = new Triangle[2];
        if (sharedVertices >= 2 && normalEquals) {
            this.mesh[0] = one;
            this.mesh[1] = two;
            this.surfaceNormal = one.getSurfaceNormal();
        } else {
            this.mesh[0] = new Triangle();
            this.mesh[1] = new Triangle();
            this.surfaceNormal = new UnitVector(0.000, 0.000, 0.000);
        }
    }

    public Face() {
        this.mesh = new Triangle[2];
        this.mesh[0] = new Triangle();
        this.mesh[1] = new Triangle();
        this.surfaceNormal = new UnitVector(0.000, 0.000, 0.000);
    }

    public Triangle[] getMesh() {
        return this.mesh;
    }

    public UnitVector getSurfaceNormal() {
        return this.surfaceNormal;
    }

    public boolean compareWith(Face face) {
        UnitVector faceNormal = face.getSurfaceNormal();
        boolean equalNormals = (Math.abs(this.surfaceNormal.getI() - faceNormal.getI()) <= 0.0001 &&
                Math.abs(this.surfaceNormal.getJ() - faceNormal.getJ()) <= 0.0001 &&
                Math.abs(this.surfaceNormal.getK() - faceNormal.getK()) <= 0.0001);

        if (!equalNormals) {
            return false;
        }
        Triangle[] otherMesh = face.getMesh();
        boolean firstTriangle = this.mesh[0].compareWith(otherMesh[0]);
        boolean secondTriangle = this.mesh[1].compareWith(otherMesh[1]);
        return firstTriangle && secondTriangle;
    }

    public String toString() {
        if (invalidFace()) {
            return "{InvalidFace}";
        } else {
            return String.format("{F[A(x%.3f, y%.3f, z%.3f); B(x%.3f, y%.3f, z%.3f); C(x%.3f, y%.3f, z%.3f)] "
                            + "[A(x%.3f, y%.3f, z%.3f); B(x%.3f, y%.3f, z%.3f); C(x%.3f, y%.3f, z%.3f)]"
                            + "N<%.3fi, %.3fj, %.3fk>}",
                    mesh[0].getVertexA().getX(), mesh[0].getVertexA().getY(), mesh[0].getVertexA().getZ(),
                    mesh[0].getVertexB().getX(), mesh[0].getVertexB().getY(), mesh[0].getVertexB().getZ(),
                    mesh[0].getVertexC().getX(), mesh[0].getVertexC().getY(), mesh[0].getVertexC().getZ(),
                    mesh[1].getVertexA().getX(), mesh[1].getVertexA().getY(), mesh[1].getVertexA().getZ(),
                    mesh[1].getVertexB().getX(), mesh[1].getVertexB().getY(), mesh[1].getVertexB().getZ(),
                    mesh[1].getVertexC().getX(), mesh[1].getVertexC().getY(), mesh[1].getVertexC().getZ(),
                    surfaceNormal.getI(), surfaceNormal.getJ(), surfaceNormal.getK());
        }
    }

    private boolean invalidFace() {
        return Math.abs(this.surfaceNormal.getI()) <= 0.0001 &&
                Math.abs(this.surfaceNormal.getJ()) <= 0.0001 &&
                Math.abs(this.surfaceNormal.getK()) <= 0.0001;
    }
}