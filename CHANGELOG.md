# Changelog
All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]
### Added
- More support for v2 language parsing (function declarations)


## [0.12.0] - 2026-12-29
(compatibility: 2026.* - infinite)
### Added
- Support .ah2 file extension
- Initial support for v2 language parsing (line comment, hotstring, hotkey, directive, assignments)


## [0.11.0] - 2026-11-11
(compatibility: 2026.* - infinite)

### Changed
- Dependencies updated to support Rider 2026.*

### Removed
- Dependency on Archive Browser removed. (jchmlib used instead for reading AutoHotkey.chm)


## [0.10.7] - 2026-11-10
(compatibility: 2026.* - infinite)

### Changed
- Dependencies updated to support IntelliJ 2026.*


## [0.10.6] - 2026-11-09
(compatibility: 2025.*)
### Changed
- Tests migrated to JUnit5 off Kotest for IJ Platform Plugin v2


## [0.10.5] - 2024-04-10
(compatibility: 2025.* - infinite)

Note: This is a temporary hotfix release to add support for IJ 2025 while the devs worked on migrating the plugin to IJ Platform Plugin v2.
It was not merged to main nor tagged directly

### Added

### Changed
- Dependencies updated to support IntelliJ 2025.*


## [0.10.4] - 2024-04-10
(compatibility: 2024.1 - 2024.3.*)
### Added
- Added download option to Ahk runner-setup notification

### Changed
- Dependencies updated to support IntelliJ 2024.*

## [0.10.3] - 2023-06-04
#### (compatibility: 2023.1 - 2023.3.*)
### Changed
- Dependencies updated to support IntelliJ 2023.*

## [0.10.2] - 2022-08-07
#### (compatibility: 2022.1 - 2022.3.*)
### Changed
- Dependencies updated to support IntelliJ 2022.1 - 2022.3.

## [0.10.1] - 2022-05-18
#### (compatibility: 2022.1 - 2022.1.*)
### Changed
- Dependencies updated to support IntelliJ 2022.1.

## [0.10.0] - 2022-03-03
#### (compatibility: 2021.2.* - 2021.3.*)
### Added
- "Compile to exe" action available when right-clicking on Ahk files in the project tree

## [0.9.1] - 2021-12-10
#### (compatibility: 2021.2.* - 2021.3.*)
### Changed
- Dependencies updated to support IntelliJ 2021.3.
- Default name of new sdks now includes the patch version

## [0.9.0] - 2021-08-14
#### (compatibility: 2021.2.*)
### Changed
- Dependencies updated to support IntelliJ 2021.2.

### Removed
- Dropped support for IntelliJ 2020.1 - 2021.1 due to breaking API changes in 2021.2.

## [0.8.0] - 2021-05-10
#### (compatibility: 2020.1 - 2021.1.*)
### Added
- Documentation popup (View->Quick Documentation) for built-in commands and variables.
- AutoHotkey v2 sdks are now supported
- Can select a specific exe file to use for a particular Ahk sdk while creating it
- "Default" column header in the sdk table within the Ahk settings now shows a tooltip explaining its purpose

## [0.7.0] - 2021-04-26
#### (compatibility: 2020.1 - 2021.1.*)
### Added
- Syntax highlighting now supports hotstrings and normal labels
- Can now toggle block comments using the standard block-comment-toggle action
- Errors printed to the console should now show a hyperlink allowing you to jump to any files referenced in the error

## [0.6.0] - 2021-04-07 
#### (compatibility: 2020.1 - 2021.1.*) 
### Added
- Can now select a default Ahk sdk from the Ahk settings
- Syntax highlighting now supports hotkeys

### Changed
- Sdk renaming is now done in-line within the Ahk settings
- Can now produce run configs from empty Ahk files when right-clicking them in the project tree

### Fixed
- Fixed a bug with run configs where creating a run config with no ahk sdks declared, and then later adding an ahk sdk, would cause the config to show an error even though editing the config showed no error (since it was showing the project sdk by default)

## [0.5.0] - 2021-03-14
### Added
- Syntax highlighting now supports block comments
- Ide now alerts with a popup notification if there are no Ahk runners configured
- Right-clicking an Ahk file now offers a 'run' option (only if the file has code)
- A run icon will appear in the gutter for the first executable line in an Ahk file 

### Changed
- Modified the Ahk runconfig ID to match the format of the Rust plugin (you will need to modify the "type" in the run config's xml to "AhkRunConfiguration" or just re-create any Ahk run configs you saved) 
- Changed the AutoHotkey file icon to match the icon in Windows File Explorer

## [0.4.0] - 2021-02-14
### Added
- New option "Print errors to console" in run config

### Changed
- Modified syntax-highlighting to just comments. Commented other code to prevent errors.

### Fixed
- Fixed compatibility issues so it works with IntelliJ 2020.*

### Removed
- Removed support for IDEA 2019 and below to support newer IDEs

## [0.3.1] - 2020-08-17 - Replaces 0.3.0
### Added
- New page added to Settings dialog for AutoHotkey settings
- Sdk-management toolbar (eg add/edit/remove sdk) added to AutoHotkey settings

### Changed
- Settings button next to "Script Runner" field in run config UI now points to new AutoHotkey page in Settings
- Updated compatibility to work with IntelliJ 2020.2

### Fixed
- Removed/commented classes that prevented the plugin from working in non-IDEA IDEs 

## [0.3.0] - 2020-07-23 - Not released itself. Only availale bundled with 0.3.1
### Added
- The arguments text field in the run configuration is now expandable
- Added support for selecting a AutoHotkey project SDK in the run config to run the script with
- Ahk SDKs now show their version in the SDK combobox

### Changed
- Moved run config validity verifications from runtime to within the "Edit Configurations" dialog

### Removed
- Removed dependency on Java plugin

## [0.2.0] - 2020-06-07
### Added
- Added support for selecting an AutoHotkey exe file via setting an AutoHotkey project SDK
- Added AutoHotkey run configurations that allow you to select the script to run and provide runtime arguments

### Changed
- Moved Changelog descriptions out of the plugin.xml & build.gradle.kts file into CHANGELOG.md
- Updated plugin description

## [0.1.3] - 2020-05-11
### Fixed
- Crashes

### Added
- Basic Function support and Improved language grammar (Function Bodys are not yet working but WIP)

## [0.1.2] - 2020-05-08
### Fixed
- Make compatible with newer IDE versions

## [0.1.1] - 2020-03-15
### Fixed
- Fix "New File" action

## [0.1.0] 
### Added
- Initial Release
- Added most basic features
