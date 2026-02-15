# SR Schedule Tracker
SR Schedule Tracker is a Java-based desktop application designed to fetch, structure, and display program schedules from Sveriges Radio (SR) via their open API. The application provides a real-time overview of channels and their respective programming within a 24-hour window.

![Image not found](/assets/preview.png)

## Features
* Real-Time Data: Fetches live channel and program information directly from the Sveriges Radio API.
* Scheduling: Displays relevant programs from the past 12 hours and the upcoming 12 hours for any selected channel.
* Automated Updates: Updates data every hour but also provides a manual update if needed.
* Caching: A custom cache system (InfoSaver) to store previously loaded data.
* Multithreaded performance: Uses SwingWorker for background tasks, ensuring the UI runs correctly during data fetching.

## Architecture
The project follows a modular architecture to ensure a clear seperation between data, logic and presentation:
* API & Parsing: Handles network communication and utilizes SAX parsing to process XML data.
* Model: Defines the core data structures for Channel, Programs and Schedule.
* GUI: Built with Java Swing, featuring a panel system for channels, program details and imagery.
* Concurrency & Thread Safety: Ensures data integrity across multiple threads using **ConcurrentHashMap**, **CopyOnWriteArrayList** and **ScheduledExecutorService**.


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


