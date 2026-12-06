# Java OOP Design

~~~text
Playable (interface)
   ^
   | implements
Game (abstract)                   UserProfile
   ^                                  |
   | extends                           | saved/loaded by
   +-- LogicGame                   ProfileStore
   +-- AptitudeGame
   +-- PatternGame
          \
           +--> List<Question>

MindForgeUI (Swing) --> Game / UserProfile / ProfileStore
Main --> MindForgeUI
~~~

- Playable specifies a question-generation contract.
- Game supplies shared mode identity (title, skill) and abstract behavior.
- Game subclasses override questions() with their own sets of problems, illustrating runtime polymorphism.
- UserProfile encapsulates XP, streak, attempts, and correct answers by skill.
- ProfileStore handles file persistence using standard Java APIs; no backend needed.
- MindForgeUI handles Swing view logic, input events and a countdown timer.
- Question is an immutable value object with checked answer indices.

**Storage constraint:** A username selects a local profile, not a secure account. Users on the same computer may access another username, and data is not shared across devices.
