# Source Provenance

This repository was generated from local server jars using CFR decompilation.

## Inputs

- `26.2-snapshot-2` jar path: `/root/minecraft-cabal/server/versions/26.2-snapshot-2/server-26.2-snapshot-2.jar`
- `26.2-snapshot-2` jar sha256: `683351d987247ee93ad48d09d5113ab474a34a9f0e9d311cc327629b34bbc500`
- `26.1` jar path (comparison baseline): `/root/minecraft-cabal/server/versions/26.1/server-26.1.jar`
- `26.1` jar sha256: `a7fed6f7d88379349e35ae0c6e9881d4484605132f6f620376a3868eea6cce52`

## Decompiler

- Tool: CFR `0.152`
- Java runtime: OpenJDK `21`
- Decompile strategy: full-jar pass into `src/`

## Reproduction outline

1. Ensure the source jar exists at the path above.
2. Run:
   - `java -jar /root/decompiled-minecraft/cfr.jar /root/minecraft-cabal/server/versions/26.2-snapshot-2/server-26.2-snapshot-2.jar --outputdir /root/decompiled-minecraft-26-2-SNAPSHOT-2/src`
3. Validate output tree under `src/net/minecraft` and `src/com/mojang`.

The resulting tree is suitable for static analysis and packet behavior inspection.
