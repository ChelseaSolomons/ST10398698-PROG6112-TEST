// Interface
interface ICricket {
    String getBatsman();
    String getStadium();
    int getRunsScored();
}

// Abstract class
abstract class Cricket implements ICricket {
    protected String batsman;
    protected String stadium;
    protected int runsScored;

    public Cricket(String batsman, String stadium, int runsScored) {
        this.batsman = batsman;
        this.stadium = stadium;
        this.runsScored = runsScored;
    }

    public String getBatsman() { return batsman; }
    public String getStadium() { return stadium; }
    public int getRunsScored() { return runsScored; }

    public abstract void printReport();
}

// Subclass
class CricketRunsScored extends Cricket {
    public CricketRunsScored(String batsman, String stadium, int runsScored) {
        super(batsman, stadium, runsScored);
    }

    @Override
    public void printReport() {
        System.out.println("\nBATSMAN RUNS SCORED REPORT");
        System.out.println("*************************");
        System.out.println("CRICKET PLAYER: " + batsman);
        System.out.println("STADIUM: " + stadium);
        System.out.println("TOTAL RUNS SCORED: " + runsScored);
    }
}

// Application class
import java.util.Scanner;

public class RunApplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the cricketer name: ");
        String batsman = sc.nextLine();

        System.out.print("Enter the stadium: ");
        String stadium = sc.nextLine();

        System.out.print("Enter the total runs scored by " + batsman + " at " + stadium + ": ");
        int runs = sc.nextInt();

        CricketRunsScored report = new CricketRunsScored(batsman, stadium, runs);
        report.printReport();
    }
}

