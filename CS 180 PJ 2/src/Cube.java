/**
 * Cube
 * Runs the classes and includes the main method
 * No changes made to this one
 *
 * @author Aneesh, L34
 *
 * @version date of completion
 *
 */
public class Cube {
    private Face[] mesh = new Face[6];

    public Cube(Face one, Face two, Face three, Face four, Face five, Face six) {
        Face[] tempMesh = {one, two, three, four, five, six};
        if (properCube(tempMesh)) {
            this.mesh = tempMesh;
        } else {
            for (int i = 0; i < this.mesh.length; i++) {
                this.mesh[i] = new Face();
            }
        }
    }

    public Cube() {
        for (int i = 0; i < mesh.length; i++) {
            mesh[i] = new Face();
        }
    }

    public Face[] getMesh() {
        return this.mesh;
    }

    public String toString() {
        if (isInvalidCube()) {
            return "|InvalidCube|";
        }
        String cubeDescription = "|C";
        for (Face face : mesh) {
            cubeDescription += face.toString();
        }
        cubeDescription += "|";
        return cubeDescription;
    }

    private boolean properCube(Face[] faces) {
        if (faces.length != 6) return false;
        int[][] sameVertices = new int[6][6];
        for (int i = 0; i < faces.length; i++) {
            for (int j = i + 1; j < faces.length; j++) {
                int sharedVertices = sharedVertices(faces[i], faces[j]);
                sameVertices[i][j] = sharedVertices;
                sameVertices[j][i] = sharedVertices;
            }
        }

        for (int i = 0; i < faces.length; i++) {
            int sharedEdges = 0;
            for (int count : sameVertices[i]) {
                if (count >= 3) sharedEdges++;
            }
            if (sharedEdges != 4) return false;
        }

        for (int i = 0; i < faces.length; i++) {
            for (int j = i + 1; j < faces.length; j++) {
                if (sameVertices[i][j] == 0) {
                    if (!oppositeNormal(faces[i].getSurfaceNormal(), faces[j].getSurfaceNormal())) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private boolean isInvalidCube() {
        for (Face face : mesh) {
            if (Math.abs(face.getSurfaceNormal().getI()) <= 0.0001 &&
                    Math.abs(face.getSurfaceNormal().getJ()) <= 0.0001 &&
                    Math.abs(face.getSurfaceNormal().getK()) <= 0.0001) {
                return true;
            }
        }
        return false;
    }

    private int sharedVertices(Face f1, Face f2) {
        int count = 0;
        Triangle[] mesh1 = f1.getMesh();
        Triangle[] mesh2 = f2.getMesh();

        for (Triangle t1 : mesh1) {
            for (Triangle t2 : mesh2) {
                if (t1.getVertexA().compareWith(t2.getVertexA()) ||
                        t1.getVertexA().compareWith(t2.getVertexB()) ||
                        t1.getVertexA().compareWith(t2.getVertexC())) count++;
                if (t1.getVertexB().compareWith(t2.getVertexA()) ||
                        t1.getVertexB().compareWith(t2.getVertexB()) ||
                        t1.getVertexB().compareWith(t2.getVertexC())) count++;
                if (t1.getVertexC().compareWith(t2.getVertexA()) ||
                        t1.getVertexC().compareWith(t2.getVertexB()) ||
                        t1.getVertexC().compareWith(t2.getVertexC())) count++;
            }
        }
        return count;
    }

    private boolean oppositeNormal(UnitVector norm1, UnitVector norm2) {
        return (Math.abs(norm1.getI() + norm2.getI()) <= 0.0001 &&
                Math.abs(norm1.getJ() + norm2.getJ()) <= 0.0001 &&
                Math.abs(norm1.getK() + norm2.getK()) <= 0.0001);
    }
}