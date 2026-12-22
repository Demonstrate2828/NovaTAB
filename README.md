# NovaTAB

NOVA SMP TAB plugin and matching resource pack for Paper 1.21.11 (Java 21).

## Build

GitHub Actions builds the plugin JAR and resource-pack ZIP and attaches both files to the GitHub Release when changes are pushed to `main`.

## Design

- Wider multiline NOVA SMP header and footer to give the vanilla TAB panel more visual breathing room
- Cream-to-red gradient: `#F2E4D5`, `#E7B5A7`, `#D97770`, `#C94B4B`, `#8F252B`
- Clear online counter and gradient player names
- No ranks, admin badges, or privileged player labels
- Matching resource pack for supported custom font glyphs

## Vanilla TAB limitations

The vanilla client controls the TAB background, placement, and player-row layout. A server plugin can style header, footer, and player names, and a resource pack can provide fonts and glyphs, but it cannot freely resize or reposition the complete TAB window. The longer header/footer lines are used to make the panel wider without pretending the client layout is fully customizable.
