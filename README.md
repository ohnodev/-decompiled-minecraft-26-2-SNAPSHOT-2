# Decompiled Minecraft Server 26.2-SNAPSHOT-2

Decompiled source snapshot of the Minecraft server `26.2-snapshot-2` jar, prepared for fast agent and mod-analysis workflows.

## What is in this repository

- `src/` - Decompiled Java source tree (`net.minecraft` and `com.mojang`)
- `docs/source-provenance.md` - Source jar provenance and reproducibility notes
- `docs/packet-notes.md` - Packet-focused mapping and `26.1 -> 26.2-snapshot-2` diff notes

## Source and version

- Source jar: `/root/minecraft-cabal/server/versions/26.2-snapshot-2/server-26.2-snapshot-2.jar`
- Decompiled source files: `4803` `.java` files
- Source checksum: `683351d987247ee93ad48d09d5113ab474a34a9f0e9d311cc327629b34bbc500`

## Compared to 26.1 (quick take)

- Packet class inventory in `net/minecraft/network/protocol/**` remains stable at top level:
  - `26.1`: `257`
  - `26.2-snapshot-2`: `257`
  - Added/removed top-level packet classes: `0/0`
  - Top-level packet class bytecode deltas: `0`
- High-impact gameplay/system changes still exist outside packet class inventory (physics, entity behavior, and registry data), so use this repository for behavior-level inspection, not only packet-name diffs.

## Packet quick start

Start here when validating packet-sensitive behavior:

- `src/net/minecraft/network/Connection.java`
- `src/net/minecraft/network/PacketDecoder.java`
- `src/net/minecraft/network/PacketEncoder.java`
- `src/net/minecraft/network/protocol/`
- `src/net/minecraft/server/network/`

Detailed packet notes and class-level counts are in `docs/packet-notes.md`.

## Notes

- This is a decompiled artifact, not an official Mojang source release.
- Some formatting and local variable naming may differ from original source.
- Keep this repo public/read-only for analysis; avoid shipping these sources in production mods.
