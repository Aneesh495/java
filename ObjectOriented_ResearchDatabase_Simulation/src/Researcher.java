/**
 * PJ 03 -- Researcher
 * <p>
 * This program creates a Researcher Class
 *
 * @author Aneesh Krishna Parthasarathy, L04
 * @version October 25, 2024
 */
public class Researcher {
    private boolean active;
    private char classification;
    private int clearance;
    private int idNumber;
    private String name;
    private boolean valid = false;

    public Researcher(String data) throws BadDataException {
        int indexOfComma;
        try {
            indexOfComma = data.indexOf(",");
            if (indexOfComma == -1) throw new BadDataException("Bad Researcher Data");
            name = data.substring(0, indexOfComma);
            data = data.substring(indexOfComma + 1);

            indexOfComma = data.indexOf(",");
            if (indexOfComma == -1) throw new BadDataException("Bad Researcher Data");
            idNumber = Integer.parseInt(data.substring(0, indexOfComma));
            data = data.substring(indexOfComma + 1);

            indexOfComma = data.indexOf(",");
            if (indexOfComma == -1) throw new BadDataException("Bad Researcher Data");
            clearance = Integer.parseInt(data.substring(0, indexOfComma));
            data = data.substring(indexOfComma + 1);

            indexOfComma = data.indexOf(",");
            if (indexOfComma == -1) throw new BadDataException("Bad Researcher Data");
            classification = data.charAt(0);
            if (classification < 'A' || classification > 'Z') {
                throw new BadDataException("Bad Researcher Data");
            }
            data = data.substring(indexOfComma + 1);
            active = Boolean.parseBoolean(data);
            if (classification == 'E' && active == true) {
                throw new BadDataException("Bad Researcher Data");
            }
            valid = true;
        } catch (NumberFormatException | IndexOutOfBoundsException e) {
            throw new BadDataException("Bad Researcher Data");
        }
    }

    public Researcher(BadDataException e) {
        this.name = String.valueOf(e);
        this.active = false;
        this.clearance = 0;
        this.idNumber = 0;
        this.classification = '\0';
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getIdNumber() {
        return idNumber;
    }

    public void setIdNumber(int idNumber) {
        this.idNumber = idNumber;
    }

    public int getClearance() {
        return clearance;
    }

    public void setClearance(int clearance) {
        this.clearance = clearance;
    }

    public char getClassification() {
        return classification;
    }

    public void setClassification(char classification) {
        this.classification = classification;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean compatible(SCP scp) {
        if (this.name.equals("Bad Researcher Data") || scp.getObjectName().equals("Bad SCP Data")) {
            return false;
        }
        if (this.getClassification() == 'E' || !this.isActive()) {
            return false;
        }
        if (this.getClassification() == 'A') {
            return scp.isContact() == false;
        }
        if (this.getClassification() == 'B' && !scp.isContact()) {
            return false;
        }
        if (this.getClearance() < scp.getClearanceLevel()) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return name + "," + idNumber + "," + clearance + "," + classification + "," + active;
    }

    public boolean equals(Researcher o) {
        if (this.getName().equals("Bad Researcher Data") || o.getName().equals("Bad Researcher Data")) {
            return false;
        }
        return this.getName().equals(o.getName())  && this.getIdNumber() == o.getIdNumber() &&
                this.getClearance() == o.getClearance();
    }
}
