## Agent skills

### Issue tracker

Issues are tracked in GitHub Issues for `mrfdev/Crates26`. See `docs/agents/issue-tracker.md`.

### Domain docs

This repository uses a single-context domain-doc layout. See `docs/agents/domain.md`.

## Oracle Java build and CI toolchains

- Use `scripts/gradle-oracle.sh` for builds: it resolves installed Oracle 25 for Gradle/compilation and Oracle 27 for tests, validates vendor/major, and disables additional toolchain downloads. Compilation retains Java 25 bytecode.
- GitHub Actions provisions Oracle majors `25` and `27` with `actions/setup-java`, passes its installation-path outputs through `ONE_MB_BUILD_JAVA_HOME` and `ONE_MB_TEST_JAVA_HOME`, and invokes the same launcher. Keep Java patch versions and installation folders out of workflow configuration.
- Unit/integration test tasks use Oracle 27. Where configured, production client smoke tasks also use Oracle 27. Preserve the project's artifact checks and release conditions when changing CI.
