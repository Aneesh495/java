import java.util.Scanner;

public class InvestorRecommender {

    public static final String WELCOME_MESSAGE = "Welcome to the Investor Recommender!";
    public static final String INITIAL_STOCK = "Are you interested in investing in a stock?";
    public static final String TECH = "Do you prefer tech companies?";
    public static final String ESTABLISHED = "Are you looking for established companies?";
    public static final String AUTOMOBILES = "Do you like automobiles?";
    public static final String SERVICES = "Do you like services companies?";
    public static final String HEALTHCARE = "Do you prefer healthcare companies?";
    public static final String PHARMACEUTICALS = "Are you interested in pharmaceuticals?";
    public static final String ENERGY = "Are you interested in energy stocks?";
    public static final String FINANCIAL = "ARE you interested in financial stocks?";
    public static final String CONSUMER_GOODS = "Are you interested in consumer good stocks?";
    public static final String RENEWABLE_ENERGY = "Do you prefer renewable energy companies?";
    public static final String GOODBYE_MESSAGE = "Thank you for using" +
            " the Investor Recommender!";
    public static final String STOCK_ONE = "Buy Apple (AAPL)";
    public static final String STOCK_TWO = "Buy Tesla (TSLA)";
    public static final String STOCK_THREE = "Buy Ecolab (ECL)";
    public static final String STOCK_FOUR = "Buy Elastic NV (ESTC)";
    public static final String STOCK_FIVE = "Buy Pfizer (PFE)";
    public static final String STOCK_SIX = "Buy UnitedHealth Group (UNH)";
    public static final String STOCK_SEVEN = "Buy JP Morgan Chase (JPM)";
    public static final String STOCK_EIGHT = "Buy Nestle (NSRGY)";
    public static final String STOCK_NINE = "Buy NextEra Energy (NEE)";
    public static final String STOCK_TEN = "Buy Exxon Mobil (XOM)";

    // ------------------------- DO NOT MODIFY ABOVE -------------------------

    // IMPLEMENT YOUR SOLUTION HERE
    public static void main(String args[]) {
        System.out.println(WELCOME_MESSAGE);
        System.out.println(INITIAL_STOCK);
        Scanner scanner = new Scanner(System.in);
        String response = "";
        response = scanner.nextLine();
        if (response.equalsIgnoreCase("no")) {

        } else {

            System.out.println(TECH);
            response = scanner.nextLine();
            if (response.equalsIgnoreCase("yes")) {
                System.out.println(ESTABLISHED);
                response = scanner.nextLine();
                if (response.equalsIgnoreCase("yes")) {
                    System.out.println(STOCK_ONE);
                } else {
                    System.out.println(AUTOMOBILES);
                    response = scanner.nextLine();
                    if (response.equalsIgnoreCase("yes")) {
                        System.out.println(STOCK_TWO);
                    } else {
                        System.out.println(SERVICES);
                        response = scanner.nextLine();
                        if (response.equalsIgnoreCase("yes")) {
                            System.out.println(STOCK_THREE);
                        } else {
                            System.out.println(STOCK_FOUR);
                        }
                    }
                }
            } else {
                System.out.println(HEALTHCARE);
                response = scanner.nextLine();
                if (response.equalsIgnoreCase("yes")) {
                    System.out.println(PHARMACEUTICALS);
                    response = scanner.nextLine();
                    if (response.equalsIgnoreCase("yes")) {
                        System.out.println(STOCK_FIVE);
                    } else {
                        System.out.println(STOCK_SIX);
                    }
                } else {
                    System.out.println(ENERGY);
                    response = scanner.nextLine();
                    if (response.equalsIgnoreCase("yes")) {
                        System.out.println(RENEWABLE_ENERGY);
                        response = scanner.nextLine();
                        if (response.equalsIgnoreCase("yes")) {
                            System.out.println(STOCK_NINE);
                        } else {
                            System.out.println(STOCK_TEN);
                        }
                    } else {
                        System.out.println(FINANCIAL);
                        response = scanner.nextLine();
                        if (response.equalsIgnoreCase("yes")) {
                            System.out.println(STOCK_SEVEN);
                        } else {
                            System.out.println(CONSUMER_GOODS);
                            response = scanner.nextLine();
                            if (response.equalsIgnoreCase("yes")) {
                                System.out.println(STOCK_EIGHT);
                            } else {
                            }
                        }
                    }
                }
            }
        }
        System.out.println(GOODBYE_MESSAGE);
    }
}