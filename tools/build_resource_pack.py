from pathlib import Path
import struct, zlib, zipfile

root = Path("resource-pack")
texture = root / "assets/nova/textures/font/nova_mark.png"
texture.parent.mkdir(parents=True, exist_ok=True)

# Small transparent neutral-gray diamond glyph, generated without external dependencies.
w = h = 8
pixels = []
for y in range(h):
    row = bytearray([0])
    for x in range(w):
        inside = abs(x - 3.5) + abs(y - 3.5) <= 3.5
        row.extend((160, 160, 160, 255) if inside else (0, 0, 0, 0))
    pixels.append(bytes(row))
def chunk(kind, data):
    return struct.pack(">I", len(data)) + kind + data + struct.pack(">I", zlib.crc32(kind + data) & 0xffffffff)
png = bytes.fromhex("89504e470d0a1a0a") + chunk(b"IHDR", struct.pack(">2I5B", w, h, 8, 6, 0, 0, 0)) + chunk(b"IDAT", zlib.compress(b"".join(pixels))) + chunk(b"IEND", b"")
texture.write_bytes(png)

out = Path("build/NOVA-ResourcePack-1.0.0.zip")
out.parent.mkdir(parents=True, exist_ok=True)
with zipfile.ZipFile(out, "w", zipfile.ZIP_DEFLATED) as archive:
    for path in root.rglob("*"):
        if path.is_file():
            archive.write(path, path.relative_to(root).as_posix())
print(f"Created {out}")
