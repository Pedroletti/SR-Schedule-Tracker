# SR Schedule Tracker
SR Schedule Tracker is a Java-based desktop application designed to fetch, structure, and display program schedules from Sveriges Radio (SR) via their open API. The application provides a real-time overview of channels and their respective programming within a 24-hour window.

![Image not found](/assets/preview.png)

## Project Structure
```
SR-Schedule-Tracker/
├── src/                # Source code
│   ├── App.java        # Main application entry point
│   ├── api/            # API package (SAX Parser, Api-calls, Handlers)
│   ├── gui/            # GUI components (Swing, SwingWorker)
│   ├── META-INF/       # Manifest file
│   ├── model/          # Model package (Channel, Schedule, Program)
│   └── utils/          # Utils package (Cache, Timer)
├── assets/             # Asset folder
│   └── preview.png     # README.md preview image
└── Application.jar     # Built Artifact ready to use
```

## Getting Started
### Prerequisites
- Java Development Kit (JDK) 8 or higher

### Installation
1. Download the Application.jar file.
2. Open your terminal and navigate to the directory containing the file.
3. Run the application using the following command:
```bash
java -jar Application.jar
```

## Development
This project was developed as a part of the Software Engineering course @ Umeå University


