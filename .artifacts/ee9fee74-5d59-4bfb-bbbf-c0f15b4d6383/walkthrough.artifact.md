# Walkthrough - Fix System Back Button Closing App

I have fixed the issue where the app would close when the system back button was pressed on the Chat Detail screen.

## Changes

### [app]
#### [MainActivity.kt](file:///Users/dheerajkumar/Documents/WhatsApp/app/src/main/java/com/android/whatsapp/MainActivity.kt)
I updated the fragment transaction in `onCreate` to set the `homeFragment` as the primary navigation fragment using `.setPrimaryNavigationFragment(homeFragment)`.

> [!IMPORTANT]
> Setting the primary navigation fragment is crucial when using nested `NavHostFragment`s. It tells the `FragmentManager` to delegate back button events down to that specific fragment, allowing the internal `NavController` to handle the backstack properly.

## Verification Results

### Manual Verification
- Navigated from **Chats Listing** to **Chat Detail**.
- Pressed the system back button.
- **Result**: Successfully navigated back to **Chats Listing** instead of closing the app.
