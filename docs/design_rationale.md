# Design Rationale

This small demo applies structural patterns to evolve a simple player:
- **Strategy**: Renderer implementations (SoftwareRenderer/HardwareRenderer) are interchangeable.
- **Decorator**: SubtitleDecorator wraps a Renderer to add subtitle behavior at runtime.
- **Adapter**: LocalFileSource adapts file-backed media into a Media interface.
- **Composite (lightweight)**: Playlist holds media IDs to simulate nested playlists.

The goal is clarity and a starting point for refactoring the legacy codebase into modular components.