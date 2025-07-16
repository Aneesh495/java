import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

/**
 * PJ 03 -- Foundation Database
 * <p>
 * This program creates a Foundation Database class
 *
 * @author Aneesh Krishna Parthasarathy, L04
 * @version October 25, 2024
 */
public class FoundationDatabase {
    private String databaseOutput;
    private Researcher[] researcher;
    private String researcherIn;
    private SCP[] scp;
    private String scpIn;

    public FoundationDatabase(String scpIn, String databaseOutput, String researcherIn) {
        this.scpIn = scpIn;
        this.databaseOutput = databaseOutput;
        this.researcherIn = researcherIn;
        this.researcher = null;
        this.scp = null;
    }

    public boolean addResearcher(int itemNumber, String data) {
        try {
            Researcher newR = new Researcher(data);
            boolean avail = false;
            for (Researcher r : researcher) {
                if (r.equals(newR)) {
                    newR = r;
                    avail = true;
                    break;
                }
            }

            if (!avail) {
                Researcher[] newResearchers = new Researcher[researcher.length + 1];
                System.arraycopy(researcher, 0, newResearchers, 0, researcher.length);
                newResearchers[researcher.length] = newR;
                researcher = newResearchers;
            }

            SCP tscp = null;
            for (SCP scpObj : scp) {
                if (scpObj.getItemNumber() == itemNumber) {
                    tscp = scpObj;
                    break;
                }
            }

            if (tscp == null || !newR.compatible(tscp)) {
                return false;
            }

            Researcher[] scpR = tscp.getResearchers();
            if (scpR != null) {
                for (Researcher r : scpR) {
                    if (r.equals(newR)) {
                        return false;
                    }
                }
            }

            if (scpR == null) {
                tscp.setResearchers(new Researcher[]{newR});
            } else {
                Researcher[] newScpResearchers = new Researcher[scpR.length + 1];
                System.arraycopy(scpR, 0, newScpResearchers, 0, scpR.length);
                newScpResearchers[scpR.length] = newR;
                tscp.setResearchers(newScpResearchers);
            }

            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean autoAssignResearcher() {
        try {
            for (SCP scpO : scp) {
                if ("Bad SCP Data".equals(scpO.getObjectName())) {
                    continue;
                }
                boolean is = false;
                for (Researcher researcherObject : researcher) {
                    if (researcherObject.compatible(scpO) && researcherObject.isActive()) {
                        Researcher[] assignedResearchers = scpO.getResearchers();
                        if (assignedResearchers == null) {
                            assignedResearchers = new Researcher[]{researcherObject};
                        } else {
                            Researcher[] newResearchers = new Researcher[assignedResearchers.length + 1];
                            System.arraycopy(assignedResearchers, 0, newResearchers, 0, assignedResearchers.length);
                            newResearchers[assignedResearchers.length] = researcherObject;
                            assignedResearchers = newResearchers;
                        }
                        scpO.setResearchers(assignedResearchers);
                        is = true;
                        break;
                    }
                }
                if (!is) return false;
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean modifyResearcher(String oldData, String newData) {
        try {
            Researcher oResearcher = new Researcher(oldData);
            Researcher nResearcher = new Researcher(newData);
            boolean contains = false;
            for (int i = 0; i < researcher.length; i++) {
                if (researcher[i].equals(oResearcher)) {
                    researcher[i] = nResearcher;
                    contains = true;
                    break;
                }
            }
            if (contains) {
                autoAssignResearcher();
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            return false;
        }
    }

    public boolean modifySCP(String oldData, String newData) {
        try {
            SCP oSCP = new SCP(oldData);
            SCP nSCP = new SCP(newData);
            boolean found = false;
            for (int i = 0; i < scp.length; i++) {
                if (scp[i].equals(oSCP)) {
                    scp[i] = nSCP;
                    found = true;
                    break;
                }
            }
            if (found) {
                autoAssignResearcher();
                return true;
            } else return false;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean outputDatabase() {
        try (PrintWriter wr = new PrintWriter(databaseOutput)) {
            for (SCP scpObject : scp) {
                String scpData = scpObject.toString();
                String r1Data;
                if (scpObject.getResearchers() != null && scpObject.getResearchers().length > 0) {
                    StringBuilder researchersBuilder = new StringBuilder();
                    for (Researcher res : scpObject.getResearchers()) {
                        researchersBuilder.append(res.toString()).append(",");
                    }
                    r1Data = researchersBuilder.substring(0, researchersBuilder.length() - 1);
                } else {
                    r1Data = "VACANT";
                }
                wr.println(scpData + "," + r1Data);
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean readResearcher() {
        ArrayList<Researcher> researcherList = new ArrayList<>();
        try (BufferedReader bfr = new BufferedReader(new FileReader(researcherIn))) {
            String code;
            while ((code = bfr.readLine()) != null) {
                try {
                    Researcher researcherObject = new Researcher(code);
                    researcherList.add(researcherObject);
                } catch (BadDataException e) {
                    return false;
                }
            }
            researcher = researcherList.toArray(new Researcher[0]);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    public boolean readSCP() {
        ArrayList<SCP> scpList = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(scpIn))) {
            String line;
            while ((line = reader.readLine()) != null) {
                try {
                    SCP scpObj = new SCP(line);
                    scpList.add(scpObj);
                } catch (BadDataException e) {
                    return false;
                }
            }
            scp = scpList.toArray(new SCP[0]);
            return true;
        } catch (IOException e) {
            return false;
        }
    }
}
