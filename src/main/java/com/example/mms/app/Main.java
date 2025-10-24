package com.example.mms.app;

import com.example.mms.core.PlaybackController;
import com.example.mms.core.MediaSource;
import com.example.mms.sources.LocalFileSource;
import com.example.mms.renderer.SoftwareRenderer;
import com.example.mms.renderer.HardwareRenderer;
import com.example.mms.plugins.SubtitleDecorator;
import com.example.mms.playlists.Playlist;

/**
 * Demo app to show structure. This simulates playback for a small playlist,
 * demonstrates runtime renderer switching and decorator usage.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("Modular Media Streaming Suite - Demo");

        MediaSource source = new LocalFileSource();

        // Start with software renderer
        PlaybackController controller = new PlaybackController(source, new SoftwareRenderer());

        // Create a playlist
        Playlist pl = new Playlist("DemoList");
        pl.add("intro");
        pl.add("song1");
        pl.add("clipA");

        // Play using software renderer
        for (String id : pl.getItems()) {
            controller.play(id);
            System.out.println();
        }

        System.out.println("-- Now switching to hardware renderer with subtitle decorator --");
        // Switch renderer at runtime and wrap with subtitle decorator
        controller.setRenderer(new SubtitleDecorator(new HardwareRenderer()));

        // Play again one item
        controller.play("song1");
        System.out.println("Demo complete.");
    }
}
