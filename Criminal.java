public class Criminal {
    private int serial;
    private String name;
    private String crime;
    private String punishment;
    private String location;

    public Criminal(int serial, String name, String crime, String punishment, String location) {
        this.serial = serial;
        this.name = name;
        this.crime = crime;
        this.punishment = punishment;
        this.location = location;
    }

    public int getSerial() {
        return serial;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCrime() {
        return crime;
    }

    public void setCrime(String crime) {
        this.crime = crime;
    }

    public String getPunishment() {
        return punishment;
    }

    public void setPunishment(String punishment) {
        this.punishment = punishment;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}