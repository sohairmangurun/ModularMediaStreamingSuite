package com.example.mms.core;

import java.util.Objects;

/**
 * Simple playback controller that composes a MediaSource and a Renderer.
 */
public class PlaybackController {
    private final MediaSource source;
    private Renderer renderer;

    public PlaybackController(MediaSource source, Renderer renderer) {
        this.source = Objects.requireNonNull(source);
        this.renderer = Objects.requireNonNull(renderer);
    }

    public void setRenderer(Renderer renderer) {
        this.renderer = renderer;
    }

    public void play(String mediaId) {
        Media m = source.open(mediaId);
        if (m == null) {
            System.out.println("[PlaybackController] Media not found: " + mediaId);
            return;
        }
        System.out.println("[PlaybackController] Starting playback for: " + m.getUri());
        renderer.render(m);
    }
}
