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

    public Researcher(BadDataException e) {
        this.active = false;
        this.classification = '\0';
        this.clearance = 0;
        this.idNumber = 0;
        this.name = e.getMessage();
    }

    public Researcher(String data) throws BadDataException {
        try {
            String[] stuff = data.split(","); // Split data into parts
            if ((stuff[3].equals("E") && stuff[4].equals("true"))
                    || (stuff[3].length() != 1 || !stuff[3].equals(stuff[3].toUpperCase()))) {
                throw new BadDataException("Bad Researcher Data");
            }
            this.name = stuff[0];
            this.idNumber = Integer.parseInt(stuff[1]);
            this.clearance = Integer.parseInt(stuff[2]);
            this.classification = stuff[3].charAt(0);
            this.active = Boolean.parseBoolean(stuff[4]);
        } catch (Exception exception) {
            throw new BadDataException("Bad Researcher Data");
        }
    }

    public boolean isActive() {
        return this.active;
    }

    public void setActive(boolean isActive) {
        this.active = isActive;
    }
    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public char getClassification() {
        return this.classification;
    }

    public void setClassification(char classType) {
        this.classification = classType;
    }
    public int getClearance() {
        return this.clearance;
    }

    public int getIdNumber() {
        return this.idNumber;
    }

    public void setIdNumber(int id) {
        this.idNumber = id;
    }

    public void setClearance(int clearanceLevel) {
        this.clearance = clearanceLevel;
    }

    public boolean compatible(SCP scp) {
        if (this.clearance >= scp.getClearanceLevel()) {
            if (this.classification == 'E' || !this.active
                    || this.name.equals("Bad Researcher Data")
                    || scp.getObjectName().equals("Bad SCP Data")) {
                return false;
            }
            if (this.classification == 'A') {
                return !scp.isContact();
            }
            return !(this.classification == 'B' && scp.isContact() && !scp.getObjectClass().equals("SAFE"));
        } else {
            return false;
        }
    }
    public String toString() {
        return this.name + "," + this.idNumber + "," + this.clearance + "," + this.classification + "," + this.active;
    }
    public boolean equals(Object o) {
        if (!(o instanceof Researcher)) {
            return false;
        }
        Researcher not = (Researcher) o;
        if (not.getName().equals("Bad Researcher Data") || this.name.equals("Bad Researcher Data")) {
            return false;
        }
        return not.getName().equals(this.name) && not.getIdNumber() == this.idNumber
                && not.getClearance() == this.clearance;
    }

}
