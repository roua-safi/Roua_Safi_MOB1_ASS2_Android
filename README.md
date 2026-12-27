# Android Versions App

An Android application built in Java using XML Views, `RecyclerView`, `CardView`, and `ConstraintLayout` to display and interact with Android OS release versions.

## Features

- **Single-File Java Architecture**: All Java implementation details (the `AndroidVersion` model, data loading, sorting logic, and the `AndroidVersionAdapter` with `VersionViewHolder`) are housed entirely inside [`MainActivity.java`](app/src/main/java/com/example/rs_ass2_mob1_android/MainActivity.java) as static inner classes.
- **Responsive Item Layout**: Item cards are implemented in [`item_android_version.xml`](app/src/main/res/layout/item_android_version.xml) using `androidx.cardview.widget.CardView` as the root element and `androidx.constraintlayout.widget.ConstraintLayout` internally for responsive sizing across different screen aspect ratios.
- **Dual-Mode Dynamic Sorting**:
  - **Alphabetical (A -> Z)**: Sorts versions by code name (e.g. *Donut*, *Éclair*, *Froyo*, ...).
  - **Numeric Version Descending**: Parses the primary numeric version (e.g., `8.0` from `8.0-8.1`, `2.0` from `2.0-2.1`) to cleanly sort from newest to oldest.
- **Alternating Row Visuals**: Alternates card background colors between even (`#FFFFFF`) and odd (`#EAF2FB`) rows for high readability.
- **Item Selection Feedback**: Displays a Toast notification formatted as `"You selected: <CodeName> (<Version>)"` when any list item is clicked.

## Android Version Dataset

The app populates 12 Android versions with custom vector drawables in `res/drawable/`:

1. **Donut** | `1.6` (`ic_donut.xml`)
2. **Éclair** | `2.0-2.1` (`ic_eclair.xml`)
3. **Froyo** | `2.2-2.2.3` (`ic_froyo.xml`)
4. **Gingerbread** | `2.3-2.3.7` (`ic_gingerbread.xml`)
5. **Honeycomb** | `3.0-3.2.6` (`ic_honeycomb.xml`)
6. **Ice Cream Sandwich** | `4.0-4.0.4` (`ic_ice_cream_sandwich.xml`)
7. **Jelly Bean** | `4.1-4.3.1` (`ic_jelly_bean.xml`)
8. **KitKat** | `4.4-4.4.4` (`ic_kitkat.xml`)
9. **Lollipop** | `5.0-5.1.1` (`ic_lollipop.xml`)
10. **Marshmallow** | `6.0-6.0.1` (`ic_marshmallow.xml`)
11. **Nougat** | `7.0-7.1.2` (`ic_nougat.xml`)
12. **Oreo** | `8.0-8.1` (`ic_oreo.xml`)

## Building and Running

1. Open the project in Android Studio.
2. Build the project using Gradle task `:app:assembleDebug` or Sync Gradle files.
3. Deploy to an emulator or Android device running Android 7.0 (API 24) or higher.
