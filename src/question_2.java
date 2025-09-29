interface ICricket {
    String getBatsman();
    String getStadium();
    int getRunsScored();
}

// abstract class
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

// subclass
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




