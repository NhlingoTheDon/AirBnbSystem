# Airbnb System - JavaFX Desktop Application

## Overview

Airbnb System is a modern JavaFX desktop application for managing Airbnb-style property listings, bookings, reviews, user accounts, and admin operations. It features a user-friendly interface, robust file-based data storage, and supports both user and admin roles.

## Features

- **User Authentication:** Sign up and log in with validation and secure file-based storage.
- **User Dashboard:** View and manage bookings, reviews, chat, and property listings.
- **Admin Dashboard:** Manage users, listings, and transactions with advanced controls.
- **Booking Management:** Book properties, view booking history, and generate receipts.
- **Review System:** Submit and view reviews with statistics and filtering.
- **Chat:** In-app chat for users.
- **Modern UI:** Custom-styled JavaFX interface with FXML and CSS.

## Folder Structure

```
AirbnbSystem/
├── src/airbnbsystem/          # Source code, FXML, CSS, images
├── txt Files/                 # Data files (users, bookings, reviews, chat, listings)
├── lib/                       # JavaFX libraries (required for running)
├── build/classes/             # Compiled classes (auto-generated)
├── images/                    # Property images (auto-generated)
├── AirbnbSystem.bat           # Main batch launcher
├── AirbnbSystem.vbs           # Silent VBScript launcher
├── Setup.bat                  # Setup and compile script
├── CreateJAR.bat              # JAR creation script
├── README.md                  # This file
```

## Requirements

- **Java 11 or higher** ([Download from Adoptium](https://adoptium.net/))
- **JavaFX libraries** in the `lib` folder:
  - `javafx.controls.jar`
  - `javafx.fxml.jar`
  - `javafx.graphics.jar`
  - `javafx.base.jar`
- **Windows 10/11** (recommended)

## Setup & Running

### 1. First-Time Setup

1. Ensure Java and JavaFX are installed and the `lib` folder contains all required JARs.
2. Run `Setup.bat` to create directories and compile the application.

### 2. Launching the Application

- **Option 1:** Double-click `AirbnbSystem.bat` (shows command window)
- **Option 2:** Double-click `AirbnbSystem.vbs` (silent, no command window)
- **Option 3:** Run the JAR (after creating it with `CreateJAR.bat`):
  ```sh
  java -jar AirbnbSystem.jar
  ```

## Data Storage

- User, booking, review, listing, and chat data are stored as CSV/text files in the `txt Files/` directory.
- Images are stored in the `images/` directory.

## Development

- Source code is in [`src/airbnbsystem/`](src/airbnbsystem/).
- Main entry point: [`airbnbsystem.AirbnbSystem`](src/airbnbsystem/AirbnbSystem.java)
- User dashboard controller: [`airbnbsystem.userDashController`](src/airbnbsystem/userDashController.java)
- Admin dashboard controller: [`airbnbsystem.AdmindashboardController`](src/airbnbsystem/AdmindashboardController.java)
- FXML layouts and CSS styles are in the same folder.

## Troubleshooting

- **Java not found:** Install Java and add it to your PATH.
- **JavaFX libraries missing:** Download from [OpenJFX](https://openjfx.io/) and place in `lib/`.
- **Compilation errors:** Run `Setup.bat` and check the console for details.
- **Application won't start:** Use the batch launcher to see error messages.

## Credits

- Developed by Blessing Shabangu

---

For more details, see [DESKTOP_DEPLOYMENT.md](DESKTOP_DEPLOYMENT.md) and [JAR_DEPLOYMENT.md](JAR_DEPLOYMENT.md).