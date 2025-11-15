package Enumerations;

public enum DaysOfWeek {
    MONDAY("Mon") ,
    TUESDAY("Tue"),
    WEDNESDAY("Wed"),
    THURSDAY("Thu"),
    FRIDAY("Fri"),
    SATURDAY("Sat"),
    SUNDAY("Sun");
    private final String shortName;
    DaysOfWeek(String shortName){
        this.shortName = shortName;
    }

    public String getShortName(){
        return shortName;
    }
}
