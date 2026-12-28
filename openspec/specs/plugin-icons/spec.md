# plugin-icons Specification

## Purpose

Gives the plugin a recognizable visual identity in the IDE toolbar and in the plugin list, in both light and dark themes.

## Requirements

### Requirement: Toolbar icon
The plugin SHALL provide a 16x16 toolbar icon showing a knot of five interlocking capsule loops around a pentagonal hole, without any frame, drawn in one flat color and filling the icon area.

#### Scenario: Icon at normal size
- **WHEN** the icon is rendered at 16x16 pixels
- **THEN** the five loops and the central hole are distinguishable and no frame or window is drawn around them

#### Scenario: Icon on a high-density display
- **WHEN** the icon is rendered at 32x32 pixels
- **THEN** it shows the same drawing without clipping at the edges

### Requirement: Plugin logo
The plugin SHALL provide a 40x40 logo with the same drawing as the toolbar icon and about 2 pixels of empty padding.

#### Scenario: Logo in the plugin list
- **WHEN** the IDE shows the plugin in its plugin list
- **THEN** the logo shows the same knot as the toolbar icon

### Requirement: Light and dark variants
The toolbar icon and the plugin logo SHALL each have a light-theme variant in #6C707E and a dark-theme variant in #FFFFFF that differ only in color.

#### Scenario: Light theme
- **WHEN** the IDE uses a light theme
- **THEN** the icon and the logo are drawn in #6C707E

#### Scenario: Dark theme
- **WHEN** the IDE uses a dark theme
- **THEN** the icon and the logo are drawn in #FFFFFF
