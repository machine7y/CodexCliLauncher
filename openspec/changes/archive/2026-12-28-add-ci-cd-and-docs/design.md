# Design

## Context

See proposal.md for motivation. The Gradle wrapper is in the repository. Workflows can only run on GitHub, so local verification is limited to syntax and to running extracted scripts. The plugin is not on Marketplace yet, and its upload API accepts only updates to an existing plugin, identified by a numeric ID.

## Goals / Non-Goals

**Goals:**
- Every condition that can be checked before publishing is checked before publishing.
- A failed Marketplace upload can be retried without touching the GitHub release.

**Non-Goals:**
- Running tests on several operating systems, signing the plugin, or publishing to channels other than Stable.

## Decisions

- **Two workflows.** CI has read-only permissions; only the manual release workflow gets `contents: write`. A single workflow with conditions would give test runs more rights than they need.
- **Version comes from Gradle, not from an input.** The tag, asset name and plugin version cannot drift apart.
- **Tag is checked twice**, before the build and right before publishing. `gh release create` would reuse a tag pushed meanwhile and attach a zip built from another commit.
- **Marketplace upload is a separate job** that downloads the zip from the release. "Re-run failed jobs" then repeats only the upload, and the uploaded file is the released one. A step in the release job would fail on the existing tag when re-run.
- **Plugin ID is a workflow-level variable, `MARKETPLACE_PLUGIN_ID`,** initially `MARKETPLACE_PLUGIN_ID_TODO`. Both jobs read it, so there is one place to edit. A repository variable was rejected: the ID is public and should be visible and versioned.
- **The pre-publish check requires a numeric ID** instead of comparing with the placeholder, which also catches an empty or mistyped value. It is in the same step as the token check, the first one after the branch check.
- **The token check gets only whether the secret is set,** so the token itself reaches the upload step alone.
- **The wrapper is called through `bash`,** so it does not depend on the executable bit, which is easily lost when committing from Windows.

## Risks / Trade-offs

- [Workflows are not run before they reach GitHub] → Parse the YAML, check every script with `bash -n`, run the pre-publish check locally, and make the first release with the Marketplace option off.
- [A wrong but numeric ID passes the check] → Marketplace rejects uploads to plugins the token has no rights to; the job fails with the response in the log.
- [macOS and Linux behaviour is not tested by CI beyond unit tests] → README states that only Windows has been tested.

## Migration Plan

1. Publish `1.0.0` on GitHub with the Marketplace option off.
2. Upload that zip to Marketplace by hand and set `MARKETPLACE_PLUGIN_ID` to the assigned number.
3. Add the `PUBLISH_TOKEN` secret and use the option from the next version on.

Rollback: delete the workflow files; published releases are unaffected.
