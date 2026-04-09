# Packet Notes for 26.2-SNAPSHOT-2

This file is a quick reference for packet-focused analysis in this decompiled tree.

## Packet class layout (26.2-snapshot-2)

Packet classes are primarily under:

- `src/net/minecraft/network/protocol/common`
- `src/net/minecraft/network/protocol/configuration`
- `src/net/minecraft/network/protocol/cookie`
- `src/net/minecraft/network/protocol/game`
- `src/net/minecraft/network/protocol/handshake`
- `src/net/minecraft/network/protocol/login`
- `src/net/minecraft/network/protocol/ping`
- `src/net/minecraft/network/protocol/status`
- `src/net/minecraft/network/protocol/` (root-level packet abstractions)

Packet class count by state (`*Packet.java` naming):

- `common`: 19
- `configuration`: 7
- `cookie`: 2
- `game`: 182
- `handshake`: 1
- `login`: 9
- `ping`: 2
- `status`: 2
- `root`: 3
- total: 227

## 26.1 -> 26.2-snapshot-2 packet diff

Compared jar class entries in `net/minecraft/network/protocol/**` where class name includes `Packet` (top-level classes only):

- Packet classes in `26.1`: 257
- Packet classes in `26.2-snapshot-2`: 257
- Added packet classes: 0
- Removed packet classes: 0
- Bytecode-changed packet classes (top-level): 0

Implication: there are no top-level packet class additions/removals or direct packet-class bytecode deltas between these two jars.

## Where behavior changes can still hide

Even when packet classes are stable, protocol behavior can shift via support code:

- `src/net/minecraft/network/FriendlyByteBuf.java`
- `src/net/minecraft/network/Connection.java`
- `src/net/minecraft/network/protocol/ProtocolInfo.java`
- `src/net/minecraft/network/codec/`
- `src/net/minecraft/server/network/`

For agent checks, compare these areas first when packet handling appears different but packet class names are unchanged.
