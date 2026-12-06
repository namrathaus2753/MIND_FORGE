# MIND//FORGE 🧠

**Level Up Your Mind** — a Java Swing desktop micro-project for engineering students to practise logical reasoning, quantitative aptitude, and pattern recognition through five-question rounds.

> **Status: starter prototype.** Includes local usernames, three playable modes, timed multiple-choice questions, explanations, XP scoring, local profile saving and a skills dashboard. Memory Matrix, People Quest, spoken questions, elaborate visual puzzles, and daily quests are planned upgrades.

## Requirements
- Java JDK 17 or newer
- No external libraries, cloud accounts or internet required

## Run
From the repository root:

~~~bash
mkdir out
javac -d out src/main/java/mindforge/*.java
java -cp out mindforge.Main
~~~

On Windows PowerShell these commands also work. If the out directory already exists, skip mkdir.

## Test
~~~bash
javac -d out src/main/java/mindforge/*.java src/test/java/mindforge/SmokeTest.java
java -cp out mindforge.SmokeTest
~~~

## OOP concepts
- Encapsulation: private profile data with controlled score updates in UserProfile
- Inheritance/abstraction: LogicGame, AptitudeGame, PatternGame extend abstract Game
- Polymorphism: different games override questions() via the Playable contract
- Generics/collections: List<Question> and EnumMap<Skill,Integer>
- Swing GUI and events: JFrame, JPanel, JButton, JProgressBar, javax.swing.Timer
- Exception handling and file I/O: ProfileStore

## Included game modes
- Logic Detective (5 questions)
- Aptitude Arcade (5 questions)
- Pattern Portal (5 questions)

## Storage and limitations
Profiles are saved in ~/.mindforge/profiles on the local machine. A username is not a password-protected account. There is no cross-device syncing or online multiplayer. Dashboard stats reflect practice on this app, not an IQ measure or guaranteed cognitive improvement.

See docs/ARCHITECTURE.md and docs/ROADMAP.md for architecture and upcoming features.
