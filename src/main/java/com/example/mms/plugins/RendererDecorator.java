package com.example.mms.plugins;

import com.example.mms.core.Renderer;
import com.example.mms.core.Media;

/**
 * Base decorator for renderers.
 */
public abstract class RendererDecorator implements Renderer {
    protected final Renderer wrapped;

    protected RendererDecorator(Renderer wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public boolean supportsHardwareAcceleration() {
        return wrapped.supportsHardwareAcceleration();
    }

    @Override
    public abstract void render(Media media);
}
