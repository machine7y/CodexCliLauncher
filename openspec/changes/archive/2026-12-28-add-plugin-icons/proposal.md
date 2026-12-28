# Proposal

## Why

The button that launches Codex CLI needs an icon the user can recognize at a glance in a crowded IDE toolbar, and the IDE's plugin list needs a logo so the plugin does not appear with a generic placeholder.

## What Changes

- Add a 16x16 toolbar icon: a knot of five interlocking capsule loops around a pentagonal hole, without a frame.
- Add a 40x40 plugin logo with the same drawing.
- Provide both in a light-theme and a dark-theme variant.
- The knot resembles the OpenAI mark; the plugin descriptions state that it is unofficial.

Out of scope: registering the toolbar action that uses the icon.

## Capabilities

### New Capabilities

- `plugin-icons`: the toolbar icon and plugin logo, and their light and dark variants.

### Modified Capabilities

None.

## Impact

- New resources: `src/main/resources/icons/codex.svg`, `codex_dark.svg`, `src/main/resources/META-INF/pluginIcon.svg`, `pluginIcon_dark.svg`.
- No code, API or dependency changes.
