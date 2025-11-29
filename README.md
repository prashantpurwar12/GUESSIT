# GuessIt! 🎮

A fun and interactive Number Guessing Game built with Java, JSP, and Servlets following the MVC pattern.

## 🎯 Features

- **Interactive Gameplay**: Guess a randomly generated number within a specified range
- **Real-time Feedback**: Get instant hints whether your guess is too high or too low
- **Attempt Tracking**: Visual progress bar showing remaining attempts
- **Score System**: Earn points based on performance
- **High Score Board**: Track top 10 scores with player names
- **Multiple Rounds**: Play multiple rounds and improve your score
- **Responsive UI**: Modern, gaming-oriented design with vibrant colors and animations

## 🛠️ Technology Stack

- **Backend**: Java Servlets, JSP
- **Build Tool**: Maven
- **Server**: Apache Tomcat
- **Architecture**: MVC Pattern
- **Frontend**: HTML5, CSS3, JavaScript

## 📋 Prerequisites

- Java JDK 8 or higher
- Apache Maven 3.x
- Apache Tomcat 7 or higher (or use embedded Maven plugin)

## 🚀 Getting Started

### Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/GuessIt.git
cd GuessIt
```

### Build and Run

#### Option 1: Using Maven Tomcat Plugin (Recommended)

```bash
mvn clean tomcat7:run
```

The application will be available at: `http://localhost:8081`

#### Option 2: Deploy to External Tomcat

```bash
mvn clean package
```

Deploy the generated `target/NumberGuessingGame.war` file to your Tomcat server's `webapps` directory.

## 🎮 How to Play

1. Enter your name on the welcome screen
2. Click "Start Game" to begin
3. Guess a number between 1 and 100
4. Receive hints if your guess is too high or low
5. Try to guess the correct number within the attempt limit
6. View your score and compete for the high score board!

## 📁 Project Structure

```
GUESSIT!/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── codesoft/
│       │           ├── controller/    # Servlets
│       │           ├── model/         # Game logic and data models
│       │           └── util/          # Utility classes
│       └── webapp/
│           ├── WEB-INF/
│           │   └── web.xml           # Deployment descriptor
│           ├── css/                  # Stylesheets
│           ├── js/                   # JavaScript files
│           ├── index.jsp             # Welcome page
│           ├── game.jsp              # Game interface
│           └── result.jsp            # Results and high scores
├── pom.xml                           # Maven configuration
└── README.md
```

## 🎨 Game Rules

- **Range**: Numbers are between 1 and 100
- **Attempts**: You have a limited number of attempts per round
- **Scoring**: Points are awarded based on:
  - Number of attempts used
  - Difficulty level
  - Consecutive wins

## 🤝 Contributing

Contributions are welcome! Feel free to submit issues and pull requests.

## 📝 License

This project is open source and available under the MIT License.

## 👨‍💻 Author

Created as part of CodeSoft internship program.

---

**Enjoy the game and happy guessing! 🎯**
