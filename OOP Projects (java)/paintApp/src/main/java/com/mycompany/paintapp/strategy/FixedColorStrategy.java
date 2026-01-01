package com.mycompany.paintapp.strategy;

import java.awt.Color;

public class FixedColorStrategy implements ColorStrategy {
    private final Color color;

    public FixedColorStrategy(Color color) {
        this.color = color;
    }

    @Override
    public Color getColor() {
        return color;
    }
}