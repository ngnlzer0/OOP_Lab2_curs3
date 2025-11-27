package org.example.model;

public enum PlaneType {
    SUPPORT("літак підтримки"),
    ESCORT("супроводу"),
    FIGHTER("винищувач"),
    INTERCEPTOR("перехоплювач"),
    SCOUT("розвідник");

    private final String value;

    PlaneType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static PlaneType fromValue(String v) {
        for (PlaneType c : PlaneType.values()) {
            if (c.value.equalsIgnoreCase(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException("Unknown plane type: " + v);
    }
}