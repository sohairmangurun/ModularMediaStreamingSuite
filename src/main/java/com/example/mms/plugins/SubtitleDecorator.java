package com.example.mms.plugins;

import com.example.mms.core.Media;

import com.example.mms.core.Renderer;

/**
 * Subtitle decorator that prints subtitle events during render.
 */
public class SubtitleDecorator extends RendererDecorator {

    public SubtitleDecorator(Renderer wrapped) {
        super(wrapped);
    }

    @Override
    public void render(Media media) {
        System.out.println("[SubtitleDecorator] Initializing subtitle track for " + media.getId());
        // Pre-processing
        wrapped.render(media);
        // Post-processing (simulated)
        System.out.println("[SubtitleDecorator] Displaying final subtitle credits for " + media.getId());
    }
}
