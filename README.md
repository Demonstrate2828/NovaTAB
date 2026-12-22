# NovaTAB

Minimalist TAB plugin and matching NOVA SMP resource pack for Paper 1.21.11 (Java 21).

## Build

GitHub Actions builds the plugin JAR and resource-pack ZIP and attaches both files to a GitHub Release when a `v*` tag is pushed.

## Design

- Minimal NOVA SMP header and online footer
- No ranks, admin badges, or privileged player labels
- Matching dark/white/violet visual identity
- Optional custom font glyphs supplied by the resource pack

The vanilla client TAB layout has fixed rendering behavior; a server resource pack can supply fonts and glyphs, but cannot replace the entire TAB background or freely reposition player rows.
