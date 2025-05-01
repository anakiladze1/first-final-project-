package ge.tbcadacemy.data.Enums;

public enum NumberOfGuests {
    TWO_TO_FIVE("2-5 სტუმარი"),
    SIX_TO_TEN("6-10 სტუმარი"),
    ELEVEN_TO_FIFTEEN("11-15 სტუმარი"),
    SIXTEEN_TO_TWENTY("16-20 სტუმარი"),
    TWENTY_ONE_TO_THIRTY("21-30 სტუმარი"),
    THIRTY_ONE_TO_FORTY("31-40 სტუმარი"),
    FORTY_ONE_TO_FIFTY("41-50 სტუმარი"),
    FIFTY_ONE_TO_SIXTY("51-60 სტუმარი"),
    SIXTY_ONE_TO_HUNDRED("61-100 სტუმარი"),
    HUNDRED_ONE_TO_HUNDRED_FIFTY("101-150 სტუმარი");

    private final String label;

    NumberOfGuests(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

}
