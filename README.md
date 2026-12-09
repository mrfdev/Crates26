# CrateReloaded

[![Build Status](https://github.com/Hazebyte/CrateReloaded/workflows/CI/badge.svg)](https://github.com/Hazebyte/CrateReloaded/actions)
[![License: GPL v3](https://img.shields.io/badge/License-GPLv3-blue.svg)](https://www.gnu.org/licenses/gpl-3.0)
[![Version](https://img.shields.io/badge/version-2.3.17-green.svg)](https://github.com/mrfdev/Crates26/releases)
[![Discord](https://img.shields.io/discord/YOUR_DISCORD_ID?label=Discord&logo=discord)](https://discord.gg/0srgnnU1nbB8wMML)
[![Minecraft](https://img.shields.io/badge/Minecraft-26.2-orange.svg)](https://papermc.io/)

A powerful and flexible crate plugin for Minecraft servers. Create customizable crates with animated openings, varied rewards, and a comprehensive claim system. Perfect for Spigot, Paper, and compatible server software.

---

## 📚 Documentation

- **[Wiki](https://github.com/Hazebyte/CrateReloaded/wiki)** - Comprehensive guides and tutorials
- **[API Documentation](https://github.com/Hazebyte/CrateReloadedAPI)** - For plugin developers
- **[Configuration Guide](https://github.com/Hazebyte/CrateReloaded/wiki/Configuration)** - All config options explained
- **[Examples](./examples/)** - Example crate configurations

---

## 🛠️ Development

### Prerequisites

Use JDK 25 to build. The Gradle build emits Java 25 bytecode and targets Paper API
`26.2.build.84-stable`, matching stable Paper `26.2-84`.

```bash
java -version  # Should show Java 25+
```

### Building from Source

1. **Clone the repository:**
   ```bash
   git clone https://github.com/mrfdev/Crates26.git
   cd Crates26
   ```

2. **Build the plugin with Gradle:**
   ```bash
   ./scripts/gradle-oracle.sh clean pluginJar
   ```

3. **Find the built JAR:**
   - Gradle: `bukkit/build/libs/CrateReloaded-2.3.17.jar`

The build uses public API artifacts for Paper, PlaceholderAPI, Vault, CMI/CMILib, HolographicDisplays, and DecentHolograms. Local compile-only plugin jars may be placed in `libs/` or under `servers/**/plugins/`; those folders are ignored by git.

### Legacy Maven Build

The original Maven files are still present for reference, but the maintained build path for this fork is Gradle.

```bash
./gradlew clean pluginJar
```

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
./gradlew clean check
```

### Code Quality

CrateReloaded uses [Spotless](https://github.com/diffplug/spotless) with [Palantir Java Format](https://github.com/palantir/palantir-java-format) for code formatting:

```bash
# Check formatting
make lint

# Auto-fix formatting issues
make lint-fix
```

### Oracle Java toolchains in CI

GitHub Actions installs the current Oracle JDK 25 and 27 releases using major-version selectors. Gradle and compilation use Oracle 25 with Java 25 bytecode; automated tests use Oracle 27. The workflows pass the action's resolved installation paths into `ONE_MB_BUILD_JAVA_HOME` and `ONE_MB_TEST_JAVA_HOME` and invoke `scripts/gradle-oracle.sh`, which disables additional JDK downloads. On this Mac, the same launcher discovers installed Oracle JDKs dynamically with `java_home`; patch updates need no path edits.

CI builds the maintained Gradle/Paper target from `gradle.properties`; the retained legacy Maven/Spigot release matrix is not the maintained build path. The existing Maven Spotless lint job remains a separate formatting check.
