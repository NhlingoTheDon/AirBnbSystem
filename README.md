<img width="1614" height="975" alt="3D AirB User Dashboard Showcase" src="https://github.com/user-attachments/assets/0def9506-139b-46ea-b932-6c7a8b533b48" />



# Airbnb System

A desktop application for managing Airbnb-style listings, bookings, reviews, and messages. Built with Java and JavaFX.

## Tech stack

- Language: Java 25
- UI: JavaFX 25 (FXML, CSS)
- Build: Apache Ant (NetBeans project)
- Data storage: text files (users, listings, bookings, reviews, chat)
- Optional database: MySQL (for admin features)
- Libraries: MySQL Connector/J, Oracle JDBC, bcrypt, FontAwesomeFX

## Requirements

- Java 25 (or Java 17/21 for better JavaFX compatibility)
- JavaFX SDK 25 installed (for the native graphics libraries)
- Windows (the launch scripts are `.bat` files)
- Optional: MySQL server for admin features

## Project structure

```
AirbnbSystem(Source Code)/
├── src/airbnbsystem/        # Java source, FXML, and CSS files
├── lib/                     # JavaFX and other JAR dependencies
├── build/classes/           # Compiled classes and resources
├── txt Files/               # Data files (users, listings, bookings, reviews, chat)
├── images/                  # Image assets
├── run-local.bat            # Local run script (recommended)
├── run.bat                  # Original run script
└── AirbnbSystem.bat         # Launcher with error checking
```

## How to run locally

1. Make sure Java and the JavaFX SDK 25 are installed.
   - Java: https://adoptium.net/
   - JavaFX SDK: https://openjfx.io/
2. Open the project folder.
3. Double-click `run-local.bat` (or run it from a terminal).
4. The script compiles the app if needed, then starts it.

If your JavaFX SDK is in a different folder, edit the `JFX` path in `run-local.bat`.

## Data storage

- Normal user data is stored in text files under `txt Files/`:
  - `users.txt`
  - `listings.txt`
  - `bookings.txt`
  - `reviews.txt`
  - `chat.txt`
- Admin features use a MySQL database named `airbnb` with `admin` and `transactions` tables.

## Admin features (optional)

Admin sign-in and the admin dashboard need a MySQL server. MySQL is not required for normal user features. To use admin features:

1. Install MySQL.
2. Create a database named `airbnb`.
3. Create the `admin` and `transactions` tables.
4. Update `src/airbnbsystem/database.java` if your MySQL username or password differs.

## Troubleshooting

- "Java is not recognized": install Java and add it to your PATH.
- "JavaFX libraries not found": check that the JAR files are in the `lib` folder.
- "Compilation failed": check that all source files are in `src/airbnbsystem/`.
- Graphics pipeline errors: use the JavaFX SDK native libraries (the `run-local.bat` script does this).

## GitHub topics (tags)

`java` `javafx` `desktop-app` `airbnb` `mysql` `netbeans` `ant`

## License

This project is for educational use.
