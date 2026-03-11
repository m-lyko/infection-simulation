# Infection Simulation



## 🚦How to run
Required: JDK 17+, Maven
<br>
Run the application using Maven:
```bash
▶️ mvn javafx:run
```


## 📄 Short description


A simulation of contagious disease spread within a population, developed for an Object-Oriented Programming (OOP) course and written in Java 17. The primary goal was to demonstrate the practical application of advanced design patterns and clean architecture. To provide better visualization, a JavaFX interface was implemented in a subsequent stage of the project.

<img src="images/simulation.gif" Alt="Simulation" width="40%">


## 🚀 Key functionalities
- **Dynamic Simulation:** Individuals move with random changes in speed and direction.
- **Health State System:** Support for multiple states: Healthy, Symptomatic, Asymptomatic, and Immune.
- **History (Save/Load):** Ability to undo simulation steps and restore previous states using checkpoint.
- **Infection Transmission:** Infection logic based on proximity (distance <2m) and contact duration (min. 3s).

## 🏗️ Design Patterns Applied
- **State Pattern:** Manages the logic of transition between health states (e.g. recovery after a randomized time).
- **Memento Pattern:** Implements the snapshot system, allowing the simulation's full state to be saved and restored.
- **Adapter Pattern:** Integrates different vector representations, allowing polar coordinate logic to work with Cartesian vectors (Vector2DPolarAdapter).

## 🛠️ Technologies
- **Java 17** (usage of modern language features)
- **JavaFX** (simple visualization and UI)
- **Maven** (dependency management)
- **JUnit 5** (unit tests of business logic)


## ⚖️ Principles of operation

Consider the following simulation: in a two-dimensional area n x m (dimensions in meters) i healthy individuals move in random directions with random speeds (not exceeding 2.5 m/s).
Speed and direction may change randomly over time, provided they do not exceed the predefined limit. Upon reaching any boundary, each individual may:
- return to the interior of the area (50% probability)
- leave the area (50% probability)

During the simulation, new individuals enter the area at random points along its boundaries. The enter frequency and initial population size should be adjusted to maintain population continuity. For each entering individual, there is a 10% probability of infection.

<br>
<img src="images/ilustration.jpg" alt="Illustration" width="50%" align="right" style="margin-right: 5%">

Each individual in the population is:
<br>either
- immune 🛡️
<br>or (mutually exclusive)<br>
- susceptible ⚠️

to infection.

If individual is `susceptible ⚠️` to infection, then it is:
- healthy 🙂
<br>or (mutually exclusive)<br>
- infected 🙁.

<br>

If individual is `infected 🙁`, then it is:
- symptomatic 🥵
<br>or (mutually exclusive)<br>
- asymptomatic 🫩.

<br>

`Healthy 🙂` individuals become `infected 🙁` by an infected individual if and only if:
- distance between them does not exceed 2m
<br>and (conjunction)<br>
- the duration for which this distance is maintained is at least 3s of the simulation.

<br>The probability of infection from an `asymptomatic 🫩` individual is 50%, whereas from a `symptomatic 🥵` individual, it is 100%.
<br><br>An `infected 🙁` individual remains infected for 20 to 30 seconds of the simulation and then becomes `immune 🛡️`.

<br>

Own translation based on<br>
**source:** http://retsuz.pl/wp-content/uploads/2021/11/state_memento.pdf (accessed: 2026-03-11)

## 💡 Future Improvements

While the current version of the simulation fulfills its primary educational goals, there are several areas where the project could be expanded and improved:

- **Optimize Proximity Detection:** Currently, the algorithm checks the distance between every pair of individuals, resulting in an $O(N^2)$ time complexity. Implementing a spatial partitioning data structure, such as a **QuadTree**, would significantly optimize performance, allowing for much larger population sizes.
- **Modernize Visualization Technology:** Transition the graphical interface from JavaFX to a more contemporary technology stack. This could involve migrating to a web-based visualization (e.g., using Spring Boot for the backend and React/Vue for the frontend) to make the simulation easily accessible via a browser.