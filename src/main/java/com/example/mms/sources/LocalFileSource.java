package com.example.mms.sources;

import com.example.mms.core.Media;
import com.example.mms.core.MediaSource;

/**
 * Very small LocalFileSource that returns a stub Media.
 */
public class LocalFileSource implements MediaSource {

    @Override
    public Media open(String mediaId) {
        // In a real implementation we'd open files; here we return a simple Media stub
        return new Media() {
            @Override
            public String getId() {
                return mediaId;
            }

            @Override
            public String getUri() {
                return "file:///local/" + mediaId + ".mp4";
            }

            @Override
            public String toString() {
                return getUri();
            }
        };
    }
}
