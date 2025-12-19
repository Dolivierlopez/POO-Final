package com.animeorganizer.model;

public enum Estado {
    POR_VER("Por Ver"),
    VIENDO("Viendo"),
    FINALIZADO("Finalizado"),
    ABANDONADO("Abandonado");

    private final String displayName;

    Estado(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
