import java.util.ArrayList;
/**
 * HW-09 -- Park
 * <p>
 * This program creates a Park interface
 *
 * @author Aneesh Krishna Parthasarathy, L04
 * @version October 22, 2024
 **/
public interface Park {
    public void addRide(Ride ride) throws WrongRideException;

    public void close();

    public void enlarge(double addedLand, double maxLand, boolean addedIndoor, boolean addedOutdoor)
            throws SpaceFullException;

    public double getAdmissionCost();

    public void setAdmissionCost(double admissionCost);

    public double getLand();

    public String getName();

    public void setName(String name);

    public ArrayList<Ride> getRides();

    public boolean[] getSeasons();

    public void setSeasons(boolean[] seasons);

    public boolean isIndoor();

    public boolean isOutdoor();

    public void removeRide(Ride ride);
}