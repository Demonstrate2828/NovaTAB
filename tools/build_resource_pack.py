from pathlib import Path
import json
import struct
import zlib
import zipfile

ROOT = Path("resource-pack")
FONT_DIR = ROOT / "assets/nova/font"
TEXTURE_DIR = ROOT / "assets/nova/textures/font"
FONT_DIR.mkdir(parents=True, exist_ok=True)
TEXTURE_DIR.mkdir(parents=True, exist_ok=True)

# Ten 8x8 bitmap glyphs: frame corners, rails, horizontal rules,
# a nearly invisible fixed-width spacer, and the red accent rule.
GLYPHS = [
    "\uE100", "\uE101", "\uE102", "\uE103", "\uE104",
    "\uE105", "\uE106", "\uE107", "\uE108", "\uE109",
]
WIDTH, HEIGHT = 8 * len(GLYPHS), 8
CREAM = (214, 190, 178, 230)
RED = (201, 75, 75, 235)
pixels = [[(0, 0, 0, 0) for _ in range(WIDTH)] for _ in range(HEIGHT)]

def put(cell, x, y, color):
    pixels[y][cell * 8 + x] = color

# Top-left and top-right corners.
for x in range(8):
    put(0, x, 0, CREAM)
    put(2, x, 0, RED)
for y in range(8):
    put(0, 0, y, CREAM)
    put(2, 7, y, RED)

# Horizontal top rule.
for x in range(8):
    put(1, x, 0, CREAM)

# Vertical side rails.
for y in range(8):
    put(3, 0, y, CREAM)
    put(4, 7, y, RED)

# Bottom corners and rule.
for x in range(8):
    put(5, x, 7, CREAM)
    put(7, x, 7, RED)
for y in range(8):
    put(5, 0, y, CREAM)
    put(7, 7, y, RED)
for x in range(8):
    put(6, x, 7, CREAM)

# Fixed 8px spacer. Alpha=1 preserves glyph advance while remaining invisible.
put(8, 7, 7, (255, 255, 255, 1))

# Red accent rule.
for x in range(8):
    put(9, x, 0, RED)

def png_chunk(kind, data):
    return (
        struct.pack(">I", len(data)) + kind + data
        + struct.pack(">I", zlib.crc32(kind + data) & 0xFFFFFFFF)
    )

raw = bytearray()
for row in pixels:
    raw.append(0)
    for pixel in row:
        raw.extend(pixel)

png = (
    bytes.fromhex("89504e470d0a1a0a")
    + png_chunk(b"IHDR", struct.pack(">2I5B", WIDTH, HEIGHT, 8, 6, 0, 0, 0))
    + png_chunk(b"IDAT", zlib.compress(bytes(raw), 9))
    + png_chunk(b"IEND", b"")
)
(TEXTURE_DIR / "nova_frame.png").write_bytes(png)

font = {
    "providers": [{
        "type": "bitmap",
        "file": "nova:font/nova_frame.png",
        "ascent": 7,
        "height": 8,
        "chars": ["".join(GLYPHS)],
    }]
}
(FONT_DIR / "default.json").write_text(
    json.dumps(font, ensure_ascii=False, indent=2) + "\n",
    encoding="utf-8",
)

(ROOT / "pack.mcmeta").write_text(
    json.dumps({
        "pack": {
            "pack_format": 75,
            "description": "NOVA SMP | Framed TAB UI"
        }
    }, ensure_ascii=False, indent=2) + "\n",
    encoding="utf-8",
)

out = Path("build/NOVA-ResourcePack-1.0.0.zip")
out.parent.mkdir(parents=True, exist_ok=True)
with zipfile.ZipFile(out, "w", zipfile.ZIP_DEFLATED) as archive:
    for path in ROOT.rglob("*"):
        if path.is_file():
            archive.write(path, path.relative_to(ROOT).as_posix())
print(f"Created {out}")
