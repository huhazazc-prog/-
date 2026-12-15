package zclient.module;

public enum Category {
    COMBAT("Combat"),
    VISUAL("Visual"),
    MISC("Misc");

    public final String label;

    Category(String label) {
        this.label = label;
    }
}
