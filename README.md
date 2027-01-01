<div align="center">

# CIT Resewn Fixes

A lightweight add-on for [CIT Resewn](https://modrinth.com/mod/cit-resewn), focused on improving the performance of custom item textures without replacing the original mod or requiring resource pack conversion.

***

### Optimizations

</div>

- Optimizes potion texture conditions by comparing potion identifiers directly instead of serializing their data components.
- Caches serialized item components during CIT condition matching to avoid repeatedly converting the same data to NBT.
- Skips unnecessary JSON parsing when matching ordinary strings, reducing exception overhead.
- Preserves compatibility with existing CIT resource packs.

All optimizations can be toggled in `config/citresewnfixes.properties`.

***

<div align="center">

### Benchmarks

#### Rendering Performance - Tested with CIT resource packs enabled

| Configuration | FPS (approx.) | Improvement |
|---|---:|---:|
| CIT Resewn | ~23 | Baseline |
| CIT Resewn + CIT Resewn Fixes | ~155 | **+574% (6.74×)** |
| Without CIT Resewn | ~157 | Reference |

CIT Resewn Fixes achieves approximately 98.7% of the FPS measured without CIT Resewn installed.

</div>

***

<div align="center">

### Installation

Requires [Fabric API](https://modrinth.com/mod/fabric-api) and [CIT Resewn](https://modrinth.com/mod/cit-resewn) on Minecraft 1.21.1. Client-side only.

***

### Credits

</div>

- [SHsuperCM](https://github.com/SHsuperCM/CITResewn) - Original CIT Resewn.
- [afoxxvi](https://github.com/afoxxvi/CITResewn) - [Component caching](https://github.com/afoxxvi/CITResewn/commit/31c50fadc353b2246a2d64c841b134b4e4e5d9af) and [JSON parsing optimization](https://github.com/afoxxvi/CITResewn/commit/c5a36fa18dfa2d989b2dd91983d25f0f962fad79).

CIT Resewn Fixes is an unofficial add-on and is not affiliated with the original CIT Resewn project.

***

[![Kinetic Hosting](https://raw.githubusercontent.com/Fyoncle/Elysium-Days/main/kinetic_banner.png)](https://billing.kinetichosting.com/aff.php?aff=1616)