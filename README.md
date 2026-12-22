# NovaTAB

Minimalist TAB plugin and matching NOVA SMP resource pack for Paper 1.21.11 (Java 21).

## Build

GitHub Actions builds the plugin JAR and resource-pack ZIP and attaches both files to the GitHub Release when changes are pushed to `main`.

## Design

- Minimal NOVA SMP header and online footer
- Monochrome white and gray visual identity
- No violet accents
- No ranks, admin badges, or privileged player labels
- Optional custom font glyphs supplied by the resource pack

The vanilla client TAB layout has fixed rendering behavior; a server resource pack can supply fonts and glyphs, but cannot replace the entire TAB background or freely reposition player rows.
