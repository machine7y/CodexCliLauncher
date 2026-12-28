# codex-folder Specification

## Purpose

Defines the action that creates the `.codex` folder, where Codex CLI looks for project-level configuration, in the project folder.

## Requirements

### Requirement: Create .codex
"Create .codex" SHALL create an empty `.codex` folder in the project folder and make it visible in the IDE.

#### Scenario: Folder does not exist
- **WHEN** the project folder has no `.codex` and the user clicks "Create .codex"
- **THEN** an empty `.codex` folder is created in the project folder

#### Scenario: Creation fails
- **WHEN** the folder cannot be created
- **THEN** an error dialog gives the reason

### Requirement: Existing folder is kept
When `.codex` already exists in the project folder, the plugin MUST leave it unchanged and SHALL tell the user that it exists.

#### Scenario: Folder exists
- **WHEN** the project folder already has `.codex` and the user clicks "Create .codex"
- **THEN** a message says that the folder already exists and its contents are unchanged

### Requirement: Independent of the launch directory
"Create .codex" SHALL create the folder in the project folder regardless of the "Run in Parent Folder" setting.

#### Scenario: Run in Parent Folder is on
- **WHEN** the project folder is `/work/app`, "Run in Parent Folder" is on and the user clicks "Create .codex"
- **THEN** the folder `/work/app/.codex` is created
