# CrateReloaded

[![Build Status](https://github.com/mrfdev/Crates26/actions/workflows/ci.yml/badge.svg)](https://github.com/mrfdev/Crates26/actions/workflows/ci.yml)
[![License: GPL v3](https://img.shields.io/badge/License-GPLv3-blue.svg)](https://www.gnu.org/licenses/gpl-3.0)
[![Version](https://img.shields.io/badge/version-2.3.18--alpha.1-orange.svg)](https://github.com/mrfdev/Crates26/releases)
[![Discord](https://img.shields.io/discord/YOUR_DISCORD_ID?label=Discord&logo=discord)](https://discord.gg/0srgnnU1nbB8wMML)
[![Paper](https://img.shields.io/badge/Paper-26.4%20alpha-orange.svg)](https://papermc.io/downloads/paper)

Crates26 maintains CrateReloaded for Paper, with configurable crates, animated openings, rewards, and a claim system.

---

## 📚 Documentation

- **[Wiki](https://github.com/Hazebyte/CrateReloaded/wiki)** - Comprehensive guides and tutorials
- **[API Documentation](https://github.com/Hazebyte/CrateReloadedAPI)** - For plugin developers
- **[Configuration Guide](https://github.com/Hazebyte/CrateReloaded/wiki/Configuration)** - All config options explained
- **[Examples](./examples/)** - Example crate configurations

---

## 🛠️ Development

### Prerequisites

CrateReloaded 2.3.18-alpha.1 provides early support for Paper 26.4 alpha build 53.
Use the prerelease on a test copy of your server when evaluating an upgrade.
Install Oracle JDK 25 for compilation and Oracle JDK 27 for tests. The Gradle
build emits Java 25 bytecode and targets Paper API `26.4.build.53-alpha`,
matching server build `26.4-53`.

```bash
java -version  # Paper requires Java 25 or newer
```

### Building from Source

1. **Clone the repository:**
   ```bash
   git clone https://github.com/mrfdev/Crates26.git
   cd Crates26
   ```

2. **Build the plugin with Gradle:**
   ```bash
   ./scripts/gradle-oracle.sh clean pluginJar verifyRelease -PincludeLocalPluginJars=false
   ```

3. **Find the built JAR:**
   - Gradle: `bukkit/build/libs/CrateReloaded-2.3.18-alpha.1.jar`

The build uses public API artifacts for Paper, PlaceholderAPI, Vault, CMI/CMILib, HolographicDisplays, and DecentHolograms. Local compile-only plugin jars may be placed in `libs/` or under `servers/**/plugins/`; those folders are ignored by git.

### Legacy Maven Build

The original Maven files are still present for reference, but the maintained build path for this fork is Gradle.

<!--
3. **Build the plugin:**
   ```bash
   # Development build (no obfuscation)
   make build-dev

   # Production build (with ProGuard obfuscation)
   make

   # Just compile
   make compile
   ```

4. **Find the built JAR:**
   - Development: `bukkit/target/CrateReloaded-{version}.jar`
   - Production: `bin/CrateReloaded-{version}.jar` (after ProGuard)
-->

### Running Tests

```bash
./scripts/gradle-oracle.sh clean check -PincludeLocalPluginJars=false
```

For a local smoke test, use a fresh `servers/Paper-26.4/` instance with Paper
build 53 and Oracle JDK 27. Install the shaded JAR, start the server, run
`crate version`, `crate list`, `crate info FoodChest`, and `crate reload` from
the console, then stop the server cleanly. The server directory is ignored by
Git.

### Code Quality

CrateReloaded uses [Spotless](https://github.com/diffplug/spotless) with [Palantir Java Format](https://github.com/palantir/palantir-java-format) for code formatting:

```bash
# Check formatting
make lint

# Auto-fix formatting issues
make lint-fix
```

### Oracle Java toolchains in CI

GitHub Actions installs Oracle JDK 25 and 27 by major version and passes the installation paths to `scripts/gradle-oracle.sh`. Gradle and the compiler use Oracle 25. Tests and local Paper smoke runs use Oracle 27. On macOS, the launcher discovers installed Oracle JDKs with `java_home` and disables Gradle's automatic JDK downloads.

CI builds the maintained Gradle/Paper target from `gradle.properties`; the retained legacy Maven/Spigot release matrix is not the maintained build path. The existing Maven Spotless lint job remains a separate formatting check.
