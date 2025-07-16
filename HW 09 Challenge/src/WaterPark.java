/**
 * HW-09 -- WaterPark
 * <p>
 * This program creates a WaterPark class
 *
 * @author Aneesh Krishna Parthasarathy, L04
 * @version October 22, 2024
 */
import java.util.ArrayList;

public class WaterPark implements Park {
    private double admissionCost;
    private boolean indoor;
    private double land;
    private boolean lazyRiver;
    private String name;
    private boolean outdoor;
    private ArrayList<Ride> rides;
    private boolean[] seasons;
    private boolean wavePool;

    public WaterPark(String name, double admissionCost, double land, ArrayList<Ride> rides, boolean indoor,
                     boolean outdoor, boolean lazyRiver, boolean wavePool, boolean[] seasons) {
        this.name = name;
        this.admissionCost = admissionCost;
        this.land = land;
        this.rides = rides;
        this.indoor = indoor;
        this.outdoor = outdoor;
        this.lazyRiver = lazyRiver;
        this.wavePool = wavePool;
        this.seasons = seasons;
    }

    public double getAdmissionCost() {
        return admissionCost;
    }

    public void setAdmissionCost(double admissionCost) {
        this.admissionCost = admissionCost;
    }

    public boolean isIndoor() {
        return indoor;
    }

    public double getLand() {
        return land;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isLazyRiver() {
        return lazyRiver;
    }

    public void setLazyRiver(boolean lazyRiver) {
        this.lazyRiver = lazyRiver;
    }

    public boolean isOutdoor() {
        return outdoor;
    }

    public boolean isWavePool() {
        return wavePool;
    }

    public void setWavePool(boolean wavePool) {
        this.wavePool = wavePool;
    }

    public void close() {
        this.name = "";
        this.admissionCost = 0;
        this.land = 0;
        this.rides = null;
        this.indoor = false;
        this.outdoor = false;
        this.lazyRiver = false;
        this.wavePool = false;
        this.seasons = null;
    }

    @Override
    public void addRide(Ride ride) throws WrongRideException {
        if (!(ride instanceof Waterslide)) {
            throw new WrongRideException("An waterpark can only have waterslide rides!");
        }
        rides.add(ride);
    }

    public void removeRide(Ride ride) {
        rides.remove(ride);
    }

    public ArrayList<Ride> getRides() {
        return rides;
    }

    public boolean[] getSeasons() {
        return seasons;
    }

    public void setSeasons(boolean[] seasons) {
        this.seasons = seasons;
    }

    public void modifyRide(Ride ride, String newName, String newColor, int newMinHeight, int newMaxRiders,
                           double newSplashDepth) {
        for (Ride r : rides) {
            Waterslide r0 = (Waterslide) r;
            Waterslide r1 = (Waterslide) ride;
            if (r0.equals(r1)) {
                r0.setName(newName);
                r0.setColor(newColor);
                r0.setMinHeight(newMinHeight);
                r0.setMaxRiders(newMaxRiders);
                r0.setSplashDepth(newSplashDepth);
            }
        }
    }

    @Override
    public void enlarge(double addedLand, double maxLand, boolean addedIndoor, boolean addedOutdoor)
            throws SpaceFullException {
        if (this.land + addedLand > maxLand) {
            throw new SpaceFullException("There is no more land to use for this park!");
        } else {
            this.land += addedLand;
        }
        if (addedOutdoor || !outdoor) {
            this.outdoor = true;
        }
        if (addedIndoor || !indoor) {
            this.indoor = true;
        }
    }
}