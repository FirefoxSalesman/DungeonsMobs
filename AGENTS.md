# DungeonsMobs — agent notes

Minecraft **1.20.1 Forge** port of mobs from *Minecraft Dungeons*.
Mod id `dungeonsmobs`, package `net.firefoxsalesman.dungeonsmobs`, version `2.3.0`
(`gradle.properties`). Java 17 toolchain, Gradle 8.8 + ForgeGradle 6.

> **Jujutsu (jj) repo, colocated with git.** Start a new change (`jj new`) before
> working and describe it afterwards (`jj describe -m "..."`). The working copy is
> jj-managed, so `git status` / branch state can be misleading; prefer `jj`.

## Environment

Dependencies come from the Nix flake, not the host:

- `.envrc` is `use flake` — run `direnv allow` once, or enter `nix develop`.
- `flake.nix` pins `javaVersion = 21` and provides Gradle, Maven, JDK 21,
  `jetbrains.idea-community-bin`, and a Lombok `-javaagent` exported through
  `JAVA_TOOL_OPTIONS`.
- The Gradle build uses a **Java 17 toolchain**, so it runs on the flake's JDK 21
  - We do this because Gradle runClient will fail if it uses a jdk from the nix store.
  but compiles for 17.
- "Picked up JAVA_TOOL_OPTIONS" lines in build output are expected.
- The Gradle daemon is disabled (`org.gradle.daemon=false`, `-Xmx3G`); pass
  `--no-daemon`.

## Commands

```sh
./gradlew --no-daemon compileJava   # fast verification — use this after changes
./gradlew --no-daemon build         # full jar (jar is finalizedBy reobfJar)
./gradlew --no-daemon runClient     # dev client (working dir: run/)
./gradlew --no-daemon runServer     # dev server (--nogui)
./gradlew --no-daemon runData       # datagen → src/generated/resources
```

There is **no test suite and no CI**. `compileJava` is the primary check.
`README.txt` is the stock Forge MDK readme and `changelog.txt` is Forge's own
changelog — neither documents this mod.

## Layout

```
src/main/java/net/firefoxsalesman/dungeonsmobs/
  DungeonsMobs.java        @Mod entry point; MOD_ID, LOGGER, PROXY, REGISTRAR
  MobEvents.java           gameplay event handlers
  ModSoundEvents.java      sound registration
  mod/                     ModItems, ModBlocks, ModBlockEntities, ModEffects,
                           ModMobEnchants, ModStructureModifiers
  entity/                  entities grouped by theme (undead, illagers, ...),
                           ModEntities, shared bases/interfaces
  client/                  models, renderers, particles, animations, ClientEvents
  capabilities/            Forge capabilities (Convertible, MobProps)
  config/                  Fragmentum-backed config (DungeonsMobsConfig)
  worldgen/                attributes, spawn placements, raids, structure modifiers
  mobenchants/             EnchantWithMob mob-enchant effects + event wiring
  goals/                   custom AI goals
  mixin/                   mixins and accessors
  interfaces/, utils/, tags/, tasks/
src/main/resources/
  assets/dungeonsmobs/     models, geo (GeckoLib), animations, textures, lang,
                           particles, sounds, blockstates
  data/                    loot tables, tags, gearconfig, ancient/elite_mob,
                           structures, worldgen
  META-INF/mods.toml       expanded from gradle.properties by processResources
  mixins.dungeonsmobs.json
src/generated/resources/   datagen output, added as a resource srcDir (untracked)
deps/                      flatDir for local jars
versions/                  Stonecutter build artifacts (generated; not source)
run/, build/, bin/         generated / IDE output (gitignored)
todo.org                   porting backlog (ancients, illusioner, mixins, ...)
```

## Fragmentum migration (in progress)

The mod is being ported from plain Forge registration to **Fragmentum Layer**
(`dev.obscuria.fragmentum`). This is partly done.

- Central registrar: `DungeonsMobs.REGISTRAR =
  FragmentumRegistry.INSTANCE.registrar(MOD_ID)`.
- Registration shape:
  `REGISTRAR.register(Registries.X, GeneralHelper.modLoc(name), () -> instance)`.
  The supplier is a Kotlin `Function0`, not a Java `Supplier`.
- Registration returns `Deferred<T>`: read with `.get()`, `.as()` (holder-like
  view for entity types/particles), or `.holder()`.
- Registrations live in **static initializers** (`ModItems`, `ModBlocks`,
  `ModEntities`, `ModSoundEvents`, ...). The `init()` methods are empty — they
  exist only to force class loading. Keep calling them from the `DungeonsMobs`
  constructor in the existing order.
- Client renderers use `FragmentumClientRegistry.INSTANCE.registrar(MOD_ID)` and
  `registrar.registerEntityRenderer(...)` in `ClientEvents.init()`.
- Config uses Fragmentum `ConfigBuilder` / `Configurable` (`DungeonsMobsConfig`).

Still on plain Forge (intentional or not yet migrated):

- `ModEntities.ENTITY_TYPES` is an unused `DeferredRegister` leftover.
- `ModStructureModifiers` uses a Forge `DeferredRegister` (custom codec
  serializers).
- `ModMobEnchants` uses a Forge `DeferredRegister` because it registers into
  EnchantWithMob's registry (`enchantwithmob:mob_enchant`).
- Many event-driven registrations remain Forge (`@Mod.EventBusSubscriber`,
  `EntityAttributeCreationEvent`, `SpawnPlacements`, `Raid.RaiderType`, ...).

**Critical:** `build.gradle` must keep
`implementation 'org.jetbrains.kotlin:kotlin-stdlib:1.9.23'`. Fragmentum is a
Kotlin library and its Java API exposes `kotlin.jvm.functions.Function0` /
`kotlin.Lazy`. Without it, compilation fails with "class file for
kotlin.jvm.functions.Function0 not found" and "Function0 is not a functional
interface", which cascades into every registry-call error.

## Stonecutter / multi-version (planned)

The goal is multi-version support via **Stonecutter**. The current tree is still
a single-version ForgeGradle build for 1.20.1 / Forge 47.3.0:

- `settings.gradle.kts` is minimal (pluginManagement + foojay); it does **not**
  include `build-logic` or the Stonecutter plugin yet.
- There is no committed `stonecutter.gradle.kts` / `stonecutter.properties.toml`.
- Leftovers from an earlier attempt: `.idea/runConfigurations/Stonecutter_switchTo1.20.1-forge.xml`
  and `versions/1.20.1-forge/build/**` (generated artifacts only).
- Canonical reference setups live in the sibling repos:
  `~/dissect/Fragmentum` and `~/projects/DungeonsLibs`.

Until the build is migrated, keep changes compatible with 1.20.1 Forge. Once
Stonecutter is in place, use its comment directives for version-specific code
instead of duplicating files.

## Adding content

Most content is registered by adding a `public static final Deferred<...>` field;
the static initializer registers it automatically.

- **Item**: add to `mod/ModItems` (or `registerArtifact` / armor helpers); add
  model, texture, and `lang/en_us.json` entries.
- **Block**: add to `mod/ModBlocks` (and `ModBlockEntities` if it has a BE);
  add blockstate/model/texture/loot table.
- **Entity**: add to `entity/ModEntities`. `registerEntity(...)` also creates a
  spawn egg and adds it to the creative tab; `registerEntityWithoutEgg(...)` does
  not. Then also update:
  - `worldgen/EntityTypeAttributes` — attributes (`EntityAttributeCreationEvent`);
  - `worldgen/EntitySpawnPlacement` — natural spawn rules;
  - `worldgen/RaidEntries` / `worldgen/BiomeSpecificRaider` — if it is a raider;
  - `client/ClientEvents.init()` — entity renderer;
  - `assets/dungeonsmobs/lang/en_us.json` — name/spawn-egg strings.
  Missing attributes cause a crash when the entity spawns.
- **Sound**: add to `ModSoundEvents` and `assets/dungeonsmobs/sounds.json`.
- **Particle**: add to `client/particle/ModParticleTypes`, register a provider in
  `ClientEvents.onParticleFactory`, and add a particle definition/texture.
- **Mob enchant**: add to `mobenchants/` and register in `mod/ModMobEnchants`;
  wire effects in `mobenchants/MobEnchantEvents`.

## Rendering & animation

- Renderers live in `client/renderer/**` and are registered manually in
  `ClientEvents.init()`.
- Two model styles coexist: GeckoLib (`software.bernie.geckolib` `GeoModel`,
  `.geo.json` files under `assets/dungeonsmobs/geo`) and vanilla
  `HierarchicalModel` via DungeonsLibs' `ConvenientModel`.
- Keyframed mobs implement `KeyframeEntity` (DungeonsLibs) and build
  `Map<String, AnimationState>` with `genStates("idle", ...)`; `AnimationTimer`
  drives action points. Animation definitions live in `client/animation/`.
- `ClientEvents` also handles particle providers and custom item model events.

## Mixins

- MixinGradle is configured in `build.gradle`: config `mixins.dungeonsmobs.json`,
  refmap `mixins.dungeonsmobs.refmap.json`.
- New mixins must be added to the `mixins` or `client` array in
  `src/main/resources/mixins.dungeonsmobs.json` and live in
  `net.firefoxsalesman.dungeonsmobs.mixin`.
- MixinExtras 0.3.5 is available and jarJar'd; use it for `@WrapOperation`,
  `@ModifyExpressionValue`, etc.
- Warnings about unmapped target methods under parchment mappings are normal and
  are not build failures.

## Dependencies & versions

All versions are in `gradle.properties` (there is no `libs.versions.toml`):
Minecraft 1.20.1, Forge 47.3.0, parchment `2023.06.26-1.20.1`, GeckoLib 4.7,
Curios 5.10.0+1.20.1, MixinExtras 0.3.5.

`build.gradle` pulls DungeonsLibs and Fragmentum from CurseForge maven
(`curse.maven:...`), not from `deps/`. `deps/dungeonslibs-1.4.2-all.jar` exists
for local testing via the `flatDir` repository but is not currently used by the
build. `mods.toml` declares Fragmentum ≥ 5.4.0, DungeonsLibs ≥ 1.4.1, Curios,
GeckoLib, and optional integrations (EnchantWithMob, Goety, structure mods).

## Gotchas

- Use **tabs** in Java, matching the surrounding code.
- Do not call `.get()` on a `Deferred` during static initialization before
  Fragmentum has registered it; defer to events/setup.
- Registering a new class does nothing until its static initializer runs — touch
  a field or call its `init()` from `DungeonsMobs`.
- `processResources` expands `${...}` placeholders in `mods.toml` and
  `pack.mcmeta`; keep properties in `gradle.properties` in sync.
- `.agent-shell/transcripts/` contains prior agent sessions; useful context, but
  not authoritative — verify against the code.
- Sibling repos are the best reference for Fragmentum/Stonecutter conventions:
  `~/projects/DungeonsLibs` (library mod, same layout, has its own `AGENTS.md`)
  and `~/dissect/Fragmentum` (the framework itself).
