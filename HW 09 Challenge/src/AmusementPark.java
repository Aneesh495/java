import java.util.ArrayList;
/**
 * HW-09 -- AmusementPark
 * <p>
 * This program creates an AmusementPark class
 *
 * @author Aneesh Krishna Parthasarathy, L04
 * @version October 22, 2024
 **/
public class AmusementPark implements Park {
    private double admissionCost;
    private boolean arcade;
    private boolean bowling;
    private boolean indoor;
    private double land;
    private String name;
    private boolean outdoor;
    private ArrayList<Ride> rides;
    private boolean[] seasons;

    public AmusementPark(String name, double admissionCost, double land, ArrayList<Ride> rides, boolean indoor,
                         boolean outdoor, boolean arcade, boolean bowling, boolean[] seasons) {
        this.name = name;
        this.admissionCost = admissionCost;
        this.land = land;
        this.rides = rides;
        this.indoor = indoor;
        this.outdoor = outdoor;
        this.arcade = arcade;
        this.bowling = bowling;
        this.seasons = seasons;
    }

    @Override
    public void addRide(Ride ride) throws WrongRideException {
        if (!(ride instanceof Rollercoaster)) {
            throw new WrongRideException("An amusement park can only have rollercoaster rides!");
        }
        rides.add(ride);
    }

    @Override
    public void close() {
        this.name = "";
        this.admissionCost = 0;
        this.land = 0;
        this.rides = null;
        this.seasons = null;
        this.indoor = false;
        this.outdoor = false;
        this.arcade = false;
        this.bowling = false;
    }

    @Override
    public void enlarge(double addedLand, double maxLand, boolean addedIndoor, boolean addedOutdoor)
            throws SpaceFullException {
        if (this.land + addedLand > maxLand) {
            throw new SpaceFullException("There is no more land to use for this park!");
        } else {
            this.land += addedLand;
        }
        if (addedOutdoor || outdoor) {
            this.outdoor = true;
        }
        if (addedIndoor || indoor) {
            this.indoor = true;
        }
    }

    @Override
    public double getAdmissionCost() {
        return admissionCost;
    }

    public void setAdmissionCost(double admissionCost) {
        this.admissionCost = admissionCost;
    }

    @Override
    public double getLand() {
        return land;
    }

    @Override
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public ArrayList<Ride> getRides() {
        return rides;
    }

    @Override
    public boolean[] getSeasons() {
        return seasons;
    }

    public void setSeasons(boolean[] seasons) {
        this.seasons = seasons;
    }

    public boolean isArcade() {
        return arcade;
    }

    public void setArcade(boolean arcade) {
        this.arcade = arcade;
    }

    public boolean isBowling() {
        return bowling;
    }

    public void setBowling(boolean bowling) {
        this.bowling = bowling;
    }

    public boolean isIndoor() {
        return this.indoor;
    }

    public boolean isOutdoor() {
        return outdoor;
    }

    public void modifyRide(Ride ride, String newName, String newColor, int newMinHeight, int newMaxRiders,
                           boolean newSimulated) {
        for (Ride r : rides) {
            Rollercoaster r0 = (Rollercoaster) r;
            Rollercoaster r1 = (Rollercoaster) ride;
            if (r0.equals(r1)) {
                r0.setName(newName);
                r0.setColor(newColor);
                r0.setMinHeight(newMinHeight);
                r0.setMaxRiders(newMaxRiders);
                r0.setSimulated(newSimulated);
            }
        }
    }

    public void removeRide(Ride ride) {
        rides.remove(ride);
    }
}
