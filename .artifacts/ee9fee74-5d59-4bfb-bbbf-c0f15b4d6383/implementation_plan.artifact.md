# Fix System Back Button Closing App

The app currently closes when the system back button is pressed on the Chat Detail screen. This is because the nested `NavHostFragment` (inside `HomeFragment`) is not correctly linked to the Activity's `OnBackPressedDispatcher`.

## Proposed Changes

### [app]

#### [MODIFY] [MainActivity.kt](file:///Users/dheerajkumar/Documents/WhatsApp/app/src/main/java/com/android/whatsapp/MainActivity.kt)
- Update the fragment transaction in `onCreate` to set `homeFragment` as the primary navigation fragment using `.setPrimaryNavigationFragment(homeFragment)`. This ensures that the system back button events are delegated down through `HomeFragment` to its child `NavHostFragment`.

## Verification Plan

### Manual Verification
- Deploy the app to a device or emulator.
- Navigate from the Chats Listing to a Chat Detail screen.
- Press the system back button (hardware back button or gesture navigation).
- **Expected Result**: The app should navigate back to the Chats Listing screen instead of closing.
- Press the system back button again from the Chats Listing screen.
- **Expected Result**: The app should close (since it's at the start destination).
