package lv.venta.model;

public enum CalendarDayType {
    FREE ("Brīvdiena"),
    WORKING("Darba diena");

    private final String dayType;

    public String getDayType() {
        return dayType;
    }

    CalendarDayType(String dayType) {
        this.dayType = dayType;
    }
}

