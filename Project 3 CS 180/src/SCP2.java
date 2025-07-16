import java.util.ArrayList;
import java.util.List;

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

    public SCP(BadDataException exception) {
        String error = exception.getMessage();
        String[] change = error.split(",");
        String identifier = change[0];
        String number = identifier.replaceAll("[^0-9]", "");
        this.objectName = "Bad SCP Data";
        this.itemNumber = Integer.parseInt(number);
        this.contact = false;
        this.objectClass = null;
        this.researchers = null;
        this.clearanceLevel = 0;
    }

    public SCP(String inputData) throws BadDataException {
        String mistake = "";
        try {
            List<String> sections = new ArrayList<>();
            sections.add("SAFE");
            sections.add("EUCLID");
            sections.add("KETER");
            sections.add("THAUMIEL");
            sections.add("NEUTRALIZED");
            sections.add("DECOMMISSIONED");
            sections.add("APOLLYON");
            sections.add("ARCHONE");
            String[] inf = inputData.split(",");
            mistake = inf[0] + ": Bad SCP Data";
            int intItemNumber = Integer.parseInt(inf[0].substring(4));
            this.setItemNumber(intItemNumber);
            boolean allowed = false;
            for (String validC : sections) {
                if (inf[2].equals(validC)) {
                    allowed = true;
                    break;
                }
            }
            if (!allowed) {
                throw new BadDataException(mistake);
            }
            this.objectName = inf[1];
            this.objectClass = inf[2];
            this.clearanceLevel = Integer.parseInt(inf[3]);
            this.contact = Boolean.parseBoolean(inf[4]);
        } catch (Exception ex) {
            throw new BadDataException(mistake);
        }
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
    public int getClearanceLevel() {
        return clearanceLevel;
    }
    public void setContact(boolean contact) {
        this.contact = contact;
    }

    public Researcher[] getResearchers() {
        return this.researchers;
    }

    public void setResearchers(Researcher[] researchers) {
        this.researchers = researchers;
    }

    public void setClearanceLevel(int clearanceLevel) {
        this.clearanceLevel = clearanceLevel;
    }

    public boolean isContact() {
        return contact;
    }

    public String getObjectClass() {
        return objectClass;
    }

    public void setObjectClass(String objectClass) {
        this.objectClass = objectClass;
    }

    public String toString() {
        return "SCP-" + this.itemNumber + "," + this.objectName + "," + this.objectClass + "," + this.clearanceLevel
                + "," + this.contact;
    }

    public boolean equals(Object o) {
        if (!(o instanceof SCP)) {
            return false;
        }
        SCP compareSCP = (SCP) o;
        return this.itemNumber == compareSCP.getItemNumber() &&
                !this.objectName.equals("Bad SCP Data") &&
                !compareSCP.getObjectName().equals("Bad SCP Data");
    }

    public String toStringResearcher() {
        String desc = "SCP-" + this.itemNumber + "," + this.objectName + "," + this.objectClass + ","
                + this.clearanceLevel + "," + this.contact + ",";
        String info = "";
        if (researchers == null || researchers.length == 0) {
            return desc;
        }
        for (int i = 0; i < researchers.length; i++) {
            info += researchers[i];
            if (i != researchers.length - 1) {
                info += ",";
            }
        }
        return desc + info;
    }
}
