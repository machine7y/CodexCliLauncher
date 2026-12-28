# Proposal

## Why

The repository has no automated checks, no way to publish a tested build and no user documentation. Users need a downloadable zip and instructions, and the maintainer needs a release process that cannot publish an untested or half-configured version.

## What Changes

- Add a CI workflow that runs the unit tests on pushes to `master` and on pull requests targeting it.
- Add a manually started release workflow that tests and builds the plugin and publishes a GitHub release `v<version>` with `codex-cli-launcher-<version>.zip`.
- Add an opt-in upload of that same zip to JetBrains Marketplace. It is refused before anything is published while the token or the plugin ID is missing.
- Add `README.md`: features, requirements, installation, building from source and releasing.

Out of scope: the first Marketplace upload (made by hand on the website), plugin signing and README screenshots.

## Capabilities

### New Capabilities
- `ci-cd`: automatic test runs, manual GitHub releases and opt-in JetBrains Marketplace publishing.

### Modified Capabilities

None.

## Impact

- New files: `.github/workflows/ci.yml`, `.github/workflows/release.yml`, `README.md`.
- The release workflow relies on the Gradle project having a single `version` and producing `build/distributions/codex-cli-launcher-<version>.zip`.
- Marketplace publishing needs the `PUBLISH_TOKEN` repository secret and a numeric plugin ID in the release workflow.
