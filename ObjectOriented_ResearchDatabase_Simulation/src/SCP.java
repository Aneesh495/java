/**
 * PJ 03 -- SCP
 * <p>
 * This program creates a SCP Class
 *
 * @author Aneesh Krishna Parthasarathy, L04
 * @version October 25, 2024
 */
public class SCP {
    private int clearanceLevel;
    private boolean contact;
    private int itemNumber;
    private String objectClass;
    private String objectName;
    private Researcher[] researchers;

    public SCP(String data) throws BadDataException {
        String[] parts = data.split(",");
        this.itemNumber = Integer.parseInt(parts[0].substring(parts[0].length()-3));
        this.objectName = parts[1];
        this.clearanceLevel = Integer.parseInt(parts[3]);
        this.contact = Boolean.parseBoolean(parts[4]);
        if (!(objectClass.equals("SAFE") || objectClass.equals("EUCLID") || objectClass.equals("KETER") ||
                objectClass.equals("THAUMIEL") || objectClass.equals("NEUTRALIZED") ||
                objectClass.equals("DECOMMISSIONED") || objectClass.equals("APOLLYON") ||
                objectClass.equals("ARCHON"))) {
            String toThrow = String.format("SCP-%d: Bad SCP Data", this.itemNumber);
            throw new BadDataException(toThrow);
        }
    }

    public SCP(BadDataException e) {
        this.objectName = "Bad SCP Data";
        String message = e.getMessage();
        String numberPart = message.substring(4, message.indexOf(":"));
        this.itemNumber = Integer.parseInt(numberPart);
        this.clearanceLevel = 0;
        this.objectClass = null;
        this.contact = false;
        this.researchers = null;
    }

    public Researcher[] getResearchers() {
        return researchers;
    }

    public void setResearchers(Researcher[] researchers) {
        this.researchers = researchers;
    }

    public int getItemNumber() {
        return itemNumber;
    }

    public void setItemNumber(int itemNumber) {
        this.itemNumber = itemNumber;
    }

    public String getObjectName() {
        return objectName;
    }

    public void setObjectName(String objectName) {
        this.objectName = objectName;
    }

    public String getObjectClass() {
        return objectClass;
    }

    public void setObjectClass(String objectClass) {
        this.objectClass = objectClass;
    }

    public int getClearanceLevel() {
        return clearanceLevel;
    }

    public void setClearanceLevel(int clearanceLevel) {
        this.clearanceLevel = clearanceLevel;
    }

    public boolean isContact() {
        return contact;
    }

    public void setContact(boolean contact) {
        this.contact = contact;
    }

    public boolean equals(SCP o) {
        if (this.getObjectName().equals("Bad SCP Data") || o.getObjectName().equals("Bad SCP Data")) {
            return false;
        }
        return this.getItemNumber() == o.getItemNumber();
    }

    @Override
    public String toString() {
        return "\"SCP-\"" + this.itemNumber + "," + this.objectName + "," + this.objectClass + "," + this.clearanceLevel
                + "," + this.contact;
    }
}
