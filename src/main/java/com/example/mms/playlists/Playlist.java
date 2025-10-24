package com.example.mms.playlists;

import com.example.mms.core.Media;
import java.util.ArrayList;
import java.util.List;

/**
 * Simple composite-like playlist: holds media IDs (strings) for demo.
 */
public class Playlist {
    private final String name;
    private final List<String> items = new ArrayList<>();

    public Playlist(String name) { this.name = name; }

    public void add(String mediaId) { items.add(mediaId); }

    public List<String> getItems() { return items; }

    public String getName() { return name; }
}
