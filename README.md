# Customer Directory App

A simple Android application that displays a directory of customers with filtering capabilities and detailed contact actions.

## Features

- **Customer Listing**: View a list of customers including their name, city, and basic contact info.
- **City Filtering**: Filter the customer list by city (Beirut, Tripoli, Byblos, Halba, or All) using a dropdown menu (Spinner).
- **Dynamic Updates**: The app updates the title and result count in real-time as you filter.
- **Empty State**: Displays a friendly message when no customers are found for a selected city.
- **Detailed View**: Tap on any customer to see their full profile.
- **Quick Actions**: From the details screen, you can:
    - **Call**: Initiate a phone call.
    - **WhatsApp**: Open a chat directly on WhatsApp.
    - **Email**: Compose an email to the customer.
    - **Website**: Visit the customer's website in a browser.

## Tech Stack

- **Language**: Kotlin
- **UI Framework**: XML (View-based) with `AppCompatActivity`
- **Components**:
    - `RecyclerView` for efficient list display.
    - `Spinner` for filtering.
    - `Intent` system for external actions (Calls, WhatsApp, Web, Email).
- **Data Source**: Hardcoded in `strings.xml` for demonstration purposes.

## Project Structure

- `MainActivity.kt`: Handles the main list, filtering logic, and spinner setup.
- `DetailsActivity.kt`: Manages the detailed view and external intent actions.
- `CustomerAdapter.kt`: Binds customer data to the RecyclerView and implements filtering logic.
- `Customer.kt`: Data class representing a customer.
- `res/layout/`: Contains UI definitions for activities and list items.
- `res/values/strings.xml`: Contains the customer data arrays and UI strings.

## How to Run

1. Clone this repository.
2. Open the project in Android Studio.
3. Build and run the app on an emulator or physical device.
