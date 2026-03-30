# 🐊 Java OOP Visualizer: Interactive Alligator Scene

![Java](https://img.shields.io/badge/Java-Swing-orange?style=for-the-badge&logo=java)
![OOP](https://img.shields.io/badge/Architecture-OOP-blue?style=for-the-badge)

### 📌 About the Project
This repository contains a dynamic, event-driven desktop application built in Java using the Swing (JFrame) framework. While on the surface it acts as an interactive alligator scene generator, the primary purpose of this project is to demonstrate a strict adherence to **Object-Oriented Programming (OOP)** principles, clean architecture, and GUI event handling.

---

## 📸 Project Demo

<img width="1276" height="702" alt="Screenshot 2026-03-30 at 16 30 46" src="https://github.com/user-attachments/assets/73f4adc0-5d6f-4a69-b194-1aa6612ad55e" />
<img width="1275" height="701" alt="Screenshot 2026-03-30 at 16 35 35" src="https://github.com/user-attachments/assets/b5938765-a0ae-4c8d-afdf-5e90198227b5" />
---

## ⚙️ Key Features
The application features a fully functional control panel that allows users to manipulate objects in real-time:
* **Dynamic Rendering:** Toggle specific visual attributes like scales, spots, stripes, and facial expressions (smiling/sleeping).
* **State Management:** Adjust alligator sizing (Small, Medium, Large) and apply custom color palettes.
* **Scene Control:** Use sliders and buttons to regenerate the environment with multiple alligator instances (up to 15) or completely clear the canvas.
* **Randomized Details:** The system utilizes randomization to decide whether specific structural details are drawn, creating a varied scene.

---

## 💻 Technical Architecture & OOP Concepts
With over 15 unique classes, this project is structured for modularity and maintainability.

* **Inheritance & Polymorphism:** * Utilized a base `Leg` class extended by `FrontLeg` and `BackLeg` to share common rendering logic while allowing for specific anatomical variations.
  * Implemented Java's `ActionListener` interface to handle complex GUI events cleanly.
* **Composition:** * Avoided "God classes" by building the `Alligator` class as a composite of individual component classes (`Head`, `Body`, `Tail`, `Leg`, `Claw`, `Eye`, `Jaw`). 
  * The `Body` class itself is a composite, managing arrays of `Scale` objects.
* **Interfaces & Abstraction:** * Implemented custom interfaces like `LocatedRectangle` to enforce dimensional and positional contracts across drawable objects.
* **Encapsulation:** * Strict use of private access modifiers, controlled getter/setter methods, and `Enum` types (e.g., `AlligatorSize`) to protect internal object states and prevent invalid GUI inputs.
