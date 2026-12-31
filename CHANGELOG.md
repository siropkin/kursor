# Kursor Changelog

## [Unreleased]

## [1.5.2] - 2026-12-31

### Changed

- Update the plugin description.

## [1.5.1]

### Fixed

- Fix the text indicator drawn cut in half after the keyboard layout changes without a key press.
- Fix `NoClassDefFoundError: com/sun/jna/Platform` on 2026.3 IDEs ([#56](https://github.com/siropkin/kursor/issues/56)). On Windows the layout variant is shown again from the IDE build 263.8311.
- Fix a memory leak: closed projects and their editors were kept in memory ([#57](https://github.com/siropkin/kursor/issues/57)).

## [1.5.0]

### Changed

- Simplify settings: remove font, opacity, and position options (auto-derived from editor).
- Separate cursor color and text indicator color into independent settings.
- Add text indicator background color option.
- Add Apple Chinese input method detection on macOS.
- Improve Linux keyboard layout detection for GNOME-based distributions.
- Fix Chinese input methods displaying "cn" instead of "zh".
- Replace deprecated `IdeEventQueue.addDispatcher` with `addPostprocessor` for IntelliJ 2026.1 compatibility.
- Add support for IntelliJ IDEA 2026.1.
- Remove `pluginUntilBuild` to support all future IDE versions automatically.

## [1.4.8]

### Changed

- Update to IntelliJ Platform Gradle Plugin 2.10.5 and Gradle 9.2.1.

### Fixed

- Fix plugin verifier IDE resolution by using explicit version selection.

## [1.4.7]

### Changed

- Add support for IntelliJ IDEA 2025.3.

## [1.4.6]

### Changed

- Add support for IntelliJ IDEA 2025.2.

## [1.4.5]

### Changed

- #39 Add support for IntelliJ IDEA 2025.1.

## [1.4.4]

### Fixed

- #39 Fix "java.lang.NullPointerException: GetForegroundWindow(...) must not be null"

## [1.4.3]

### Changed

- Add support for IntelliJ IDEA 2024.3.

## [1.4.2]

### Changed

- #30 Add support for "Ukrainian" and "Ukrainian-QWERTY" on macOS.

### Fixed

- #28 Fix "Do not call invokeLater when app is not yet fully initialized" error on startup.
- #29 Fix "Migrate com.github.siropkin.kursor.KursorStartupActivity to ProjectActivity" development warning on startup.

## [1.4.1]

### Changed

- #18 Add support for [Squirrel](https://rime.im) method (Zhuyin) on macOS.
- #20 Add support for "Russian - PC" on macOS.
- #21 Fix color settings save bug; color settings now save correctly.

### For Contributors and Developers

- #24 Update IntelliJ Plugin to v2.0.2.

## [1.4.0]

Version skipped due to a mistake in the release process.

## [1.3.1] - 2024-08-26

### Changed

- Fix NullPointerException for Windows users.

## [1.3.0] - 2024-07-31

### Changed

- Add support of [Sogou Pinyin](https://pinyin.sogou.com/mac) method (Zhuyin) for macOS.

### For Contributors and Developers

- Migrate from Gradle IntelliJ Plugin 1.x to 2.0.

## [1.2.0] - 2024-07-29

### Changed

- Plugin settings moved to Tools: `File` > `Settings` > `Tools` > `Kursor`.
- Fix German keyboard layout abbreviation for Windows.

## [1.1.1] - 2024-07-25

### Changed

- Improved keyboard layout detection for Windows users, including detection of different input methods within the same language. Previously, Kursor would not detect different input methods within one language, but now it does.

## [1.1.0] - 2024-07-19

### Changed

- Improved keyboard layout detection across different operating systems, ensuring more accurate language tracking.
- Transitioned the "Default Language" setting from a ComboBox component to an Input component, allowing for custom default language input and enhancing flexibility beyond pre-filled options.
- Added "Detect Keyboard Layout" button to the settings page, enabling users to manually detect their keyboard layout and update the default language accordingly.

### For Contributors and Developers

- Updated Gradle to version 8.9 to align with the latest development practices and ensure compatibility.

## [1.0.5] - 2023-12-07

### Changed

- Unspecify `pluginUntilBuild` (include all future builds)

## [1.0.4] - 2023-10-25

### Changed

- Improve MacOS support

## [1.0.3] - 2023-07-28

### Changed

- Improve Linux support

## [1.0.2] - 2023-07-27

### Changed

- Update `pluginUntilBuild` to include `232.*` (2023.2.*)

## [1.0.1] - 2023-07-13

### Added

- Added Linux support

### Changed

- Turning "Show default language" off by default

## [1.0.0] - 2023-06-16

### Added

- Initial release

[Unreleased]: https://github.com/siropkin/kursor/compare/v1.5.2...HEAD
[1.5.2]: https://github.com/siropkin/kursor/compare/v1.5.1...v1.5.2
[1.5.1]: https://github.com/siropkin/kursor/compare/v1.5.0...v1.5.1
[1.5.0]: https://github.com/siropkin/kursor/compare/v1.4.8...v1.5.0
[1.4.8]: https://github.com/siropkin/kursor/compare/v1.4.7...v1.4.8
[1.4.7]: https://github.com/siropkin/kursor/compare/v1.4.6...v1.4.7
[1.4.6]: https://github.com/siropkin/kursor/compare/v1.4.5...v1.4.6
[1.4.5]: https://github.com/siropkin/kursor/compare/v1.4.4...v1.4.5
[1.4.4]: https://github.com/siropkin/kursor/compare/v1.4.3...v1.4.4
[1.4.3]: https://github.com/siropkin/kursor/compare/v1.4.2...v1.4.3
[1.4.2]: https://github.com/siropkin/kursor/compare/v1.4.1...v1.4.2
[1.4.1]: https://github.com/siropkin/kursor/compare/v1.4.0...v1.4.1
[1.4.0]: https://github.com/siropkin/kursor/compare/v1.3.1...v1.4.0
[1.3.1]: https://github.com/siropkin/kursor/compare/v1.3.0...v1.3.1
[1.3.0]: https://github.com/siropkin/kursor/compare/v1.2.0...v1.3.0
[1.2.0]: https://github.com/siropkin/kursor/compare/v1.1.1...v1.2.0
[1.1.1]: https://github.com/siropkin/kursor/compare/v1.1.0...v1.1.1
[1.1.0]: https://github.com/siropkin/kursor/compare/v1.0.5...v1.1.0
[1.0.5]: https://github.com/siropkin/kursor/compare/v1.0.4...v1.0.5
[1.0.4]: https://github.com/siropkin/kursor/compare/v1.0.3...v1.0.4
[1.0.3]: https://github.com/siropkin/kursor/compare/v1.0.2...v1.0.3
[1.0.2]: https://github.com/siropkin/kursor/compare/v1.0.1...v1.0.2
[1.0.1]: https://github.com/siropkin/kursor/compare/v1.0.0...v1.0.1
[1.0.0]: https://github.com/siropkin/kursor/commits/v1.0.0
