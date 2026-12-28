# Tasks

## 1. Workflows

- [x] 1.1 Add `.github/workflows/ci.yml` running the tests on pushes to `master` and pull requests targeting it; verify it parses as YAML and its `run` block passes `bash -n`
- [x] 1.2 Add `.github/workflows/release.yml` with the release job and the opt-in Marketplace job; verify it parses as YAML and every `run` block passes `bash -n`
- [x] 1.3 Make the pre-publish check reject a missing token and a non-numeric plugin ID; verify by running the extracted script with the option off, on without a token, on with a token and the placeholder ID, and on with a token and a numeric ID

## 2. Documentation

- [x] 2.1 Add `README.md` covering features, requirements, installation, building, updating, releasing and license; verify that it has no image links and that its relative links and file names exist or are produced by the build

## 3. Integration check

- [x] 3.1 Verify that the asset name, branch, secret and variable names match between the workflows, `README.md` and the spec, and that `openspec validate add-ci-cd-and-docs --strict` passes
