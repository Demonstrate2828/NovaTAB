# NovaTAB

NOVA SMP TAB plugin and matching resource pack for Paper 1.21.11 (Java 21).

## Build

GitHub Actions builds the plugin JAR and resource-pack ZIP and attaches both files to the GitHub Release when changes are pushed to `main`.

## Design

- Framed TAB treatment built from custom bitmap font glyphs in the matching resource pack
- Cream frame with restrained dusty-red corner and rule accents
- Centered `NOVA SMP` title with the NOVA cream-to-red gradient
- Cream player names with matching left/right frame rails
- No ranks, admin badges, counters, or extra promotional text

## Install

Install the plugin JAR on the Paper server and distribute the matching resource pack ZIP to players. The custom frame glyphs require the resource pack to be enabled.

## Vanilla TAB limitations

The vanilla client still controls the TAB background, placement, and player-row layout. This design creates a framed visual treatment using header/footer text and custom font glyphs; it does not replace the client's native background or provide arbitrary window resizing.
