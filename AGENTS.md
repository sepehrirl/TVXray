# TVXray Engineering and UI Rules

## Project facts
- TVXray is the television sibling in the Xray product family.
- First native target: Android TV and Google TV, using Kotlin + Jetpack Compose + Material 3.
- Android application ID: com.sepehrirl.tvxray. The inherited Kotlin namespace is temporarily retained as com.sepehrirl.phonexray during the migration.
- Current build uses Compose BOM 2025.02.00, compileSdk/targetSdk 35, minSdk 26, and JDK 17.
- Preserve Persian-first localization, RTL behavior, English option, and system-following theme default.
- Keep the Xray green/black visual identity.

## TV interaction requirements
- Every interactive control must be reachable and activatable with a standard TV remote (D-pad, Select/Enter, and Back).
- Focus must always be visible with a high-contrast treatment; do not rely on hover or touch feedback.
- Keep logical focus order and use focus groups for navigation regions where helpful.
- Use large, readable typography and generous spacing for 10-foot viewing; avoid phone-sized dense layouts.
- Keep primary actions within comfortable safe areas and avoid placing essential controls at screen edges.
- Support 16:9 layouts first, while remaining usable at other TV aspect ratios and densities.
- Text entry must work with an on-screen TV keyboard; avoid flows that require touch gestures.
- Hide or replace phone-only affordances (home-screen widgets, touch gestures, sensor interactions) when unavailable on a TV.

## UI quality bar
- Prefer native Material 3 components and coherent design tokens over one-off styling.
- Keep composables stateless where practical, hoist state, and use lifecycle-aware Flow collection.
- Support RTL and long Persian labels in every new screen.
- Provide loading, empty, unavailable, restricted, and error states where relevant.
- Do not invent hardware readings. Android TV devices and external TV panels expose different capabilities; label unsupported measurements clearly.
- Animations must be purposeful, short, interruptible, and respectful of reduced-motion preferences.

## Safety and compatibility
- Do not add Android permissions, network services, analytics, trackers, or third-party UI dependencies without explicit review and justification.
- Keep the PhoneXray repository and its pending Myket release untouched.
- Keep TVXray changes in feature branches and use pull requests.
- Keep existing tests and add unit/Compose UI tests for behavior changed by UI work.
- Before claiming completion, run unit tests, lint, and release/debug build workflows. A CI pass does not replace physical Android TV remote testing.
- Samsung Tizen and LG webOS are separate platform targets; do not claim the Android APK runs on them.
