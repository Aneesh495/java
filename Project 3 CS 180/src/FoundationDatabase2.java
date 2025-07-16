import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.File;
import java.io.BufferedReader;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.*;
import java.io.FileReader;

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

    public FoundationDatabase(String scpIn, String researcherIn, String databaseOutput) {
        this.scpIn = scpIn;
        this.researcherIn = researcherIn;
        this.databaseOutput = databaseOutput;
        this.scp = null;
        this.researcher = null;
    }

    public boolean outputDatabase() {
        try {
            FileWriter fw = new FileWriter(new File(databaseOutput));
            BufferedWriter bw = new BufferedWriter(fw);
            for (SCP scpThings : scp) {
                if (scpThings.getResearchers() == null) {
                    bw.write(scpThings.toString() + ",VACANT");
                } else {
                    bw.write(scpThings.toStringResearcher());
                }
                bw.newLine();
            }
            bw.close();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    public boolean addResearcher(int itemNumber, String data) {
        try {
            Researcher newR = new Researcher(data);
            List<Researcher> rList = new ArrayList<>(Arrays.asList(this.researcher));
            boolean original = true;
            for (Researcher existingResearcher : rList) {
                if (existingResearcher.getName().equals("Bad Researcher Data")) {
                    continue;
                }
                if (existingResearcher.equals(newR)) {
                    original = false;
                }
            }
            if (original) {
                rList.add(newR);
                this.researcher = rList.toArray(new Researcher[0]);
            } else {
                return false;
            }
            SCP match = null;
            for (SCP scpItem : scp) {
                if (scpItem.getItemNumber() == itemNumber) {
                    match = scpItem;
                    break;
                }
            }
            if (match == null) {
                return false;
            }
            if (newR.compatible(match)) {
                List<Researcher> updatedResearchers = new ArrayList<>(Arrays.asList(match.getResearchers()));
                updatedResearchers.add(newR);
                match.setResearchers(updatedResearchers.toArray(new Researcher[0]));
                return true;
            } else {
                return false;
            }
        } catch (BadDataException e) {
            return false;
        }
    }
    public boolean modifySCP(String oldData, String newData) {
        try {
            SCP newScpData = new SCP(newData);
            SCP alreadyScpData = new SCP(oldData);
            for (int i = 0; i < scp.length; i++) {
                if (scp[i].equals(alreadyScpData)) {
                    scp[i] = newScpData;
                    this.autoAssignResearcher();
                    return true;
                }
            }
            return false;
        } catch (BadDataException e) {
            return false;
        }
    }
    public boolean modifyResearcher(String oldData, String newData) {
        try {
            Researcher newrData = new Researcher(newData);
            Researcher existingData = new Researcher(oldData);
            for (int i = 0; i < researcher.length; i++) {
                if (researcher[i].equals(existingData)) {
                    researcher[i] = newrData;
                    this.autoAssignResearcher();
                    return true;
                }
            }
            return false;
        } catch (BadDataException e) {
            return false;
        }
    }

    public boolean readResearcher() {
        try {
            BufferedReader read = new BufferedReader(new FileReader(new File(researcherIn)));
            List<Researcher> infoContent = new ArrayList<>();
            String sentence;
            while ((sentence = read.readLine()) != null) {
                try {
                    infoContent.add(new Researcher(sentence));
                } catch (BadDataException e) {
                    infoContent.add(new Researcher(e));
                }
            }
            researcher = infoContent.toArray(new Researcher[0]);
            read.close();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    public boolean autoAssignResearcher() {
        try {
            List<Researcher> resList = new ArrayList<>(Arrays.asList(this.researcher));
            Set<Researcher> assign = new HashSet<>();
            for (SCP scpEntity : this.scp) {
                if (scpEntity.getObjectClass() == null) continue;
                for (Researcher potentialResearcher : resList) {
                    if (!assign.contains(potentialResearcher)
                            && potentialResearcher.compatible(scpEntity)
                            && scpEntity.getClearanceLevel() == potentialResearcher.getClearance()) {
                        scpEntity.setResearchers(new Researcher[]{potentialResearcher});
                        assign.add(potentialResearcher);
                        break;
                    }
                }
                if (scpEntity.getResearchers() == null) {
                    for (Researcher backupResearcher : resList) {
                        if (!assign.contains(backupResearcher) && backupResearcher.compatible(scpEntity)) {
                            scpEntity.setResearchers(new Researcher[]{backupResearcher});
                            assign.add(backupResearcher);
                            break;
                        }
                    }
                }
            }
            for (SCP checkScp : this.scp) {
                if (checkScp.getObjectClass() != null && checkScp.getResearchers() == null) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }


    public boolean readSCP() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(new File(scpIn)));
            List<SCP> scpInfo = new ArrayList<>();
            String oneLine;
            while ((oneLine = br.readLine()) != null) {
                try {
                    scpInfo.add(new SCP(oneLine));
                } catch (BadDataException e) {
                    scpInfo.add(new SCP(e));
                }
            }
            scp = scpInfo.toArray(new SCP[0]);
            br.close();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}