package com.example.mms.core;

/**
 * Renderer interface - render a Media object (simulated)
 */
public interface Renderer {
    void render(Media media);
    boolean supportsHardwareAcceleration();
}
