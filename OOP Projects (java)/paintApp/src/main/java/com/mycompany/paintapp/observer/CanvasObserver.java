package com.mycompany.paintapp.observer;

import java.awt.Color;

public interface CanvasObserver {
    void onColorChange(Color newColor);
}