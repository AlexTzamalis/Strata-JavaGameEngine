# Strata Java Game Engine

A modular 2d Game framework and editor in Java, developed as a final-year thesis project

![Java](https://img.shields.io/badge/Java-21%20%28shared%2017%29-ED8B00?logo=openjdk&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-9.9.3%20Kotlin%20DSL-02303A?logo=gradle&logoColor=white)
![LWJGL](https://img.shields.io/badge/LWJGL-3.4.3-5C2D91)
![OpenGL](https://img.shields.io/badge/OpenGL-3.3%20core%20%2F%20ES%203.0-5586A4?logo=opengl&logoColor=white)
![Android](https://img.shields.io/badge/Android-API%2026%20to%2036-3DDC84?logo=android&logoColor=white)
![Version](https://img.shields.io/badge/Version-0.3.0-informational)

## Abstract

Strata is a small, documented 2D game framework build around a strict separation between engine and game code. 
A platform-independent core (game loop, events, inputs, files, audio) exposes its platform services as ports, 
implemented by one adapter per target: Windows desktop through LWJGL 3 and Android through OpenGL ES 3.0. On top of the core sit a 2D Renderer, 
a lightweight Entity Component System, a scene and asset pipeline, and gameplay modules such as tilemaps, animation, cllision and UI. 
a desktop editor build with Dear ImGui is used to author content. The framework is evaluated by building and shipping a small top-down action RPG, *Emberfall*, on both platforms.

## Objectives

1. a modular engine with an enforced engine/game boundary.
2. One game codebase that runs unchanged on Windows and Android
3. a desktop editor for scenes, tilemaps, entities and UI screens.
4. Measurable evaluation: performance, test coverage and editor usability.

## Architecture

Layered architecture combined with Ports and Adapters (Hexagonal Architecture). Dependencies point inward, toward stable abstractions.

| Layer     | Responsibility |
|-----------|----------------|
| Game      | |
| Framework | |
| Scene     | |
| Graphics  | |
| Core      | |
| Backends  | |

## Modules (More to come)

| Module                    | Purpose |
|---------------------------|-|
| `engine-core`             | |
| `engine-graphics`         | |
| `engine-scene`            | |
| `engine-backend-desktop`  | |
| `engine-backend-android`  | |
| `engine-backend-headless` | |
| `engine-tools`            | |
| `game-core`               | |
| `game-desktop`            | |

shared modules ...

## Technology

Java 21 (shared modules target Java 17 for Android), Gradle kotlin DSL, LWJGL 3, OpenGL 3.3 / OpenGL ES 3.0, Dear ImGui (`imgui-java`), JOML, Jackson, JUnit 6, ArchUnit.

![Dear ImGui](https://img.shields.io/badge/Dear%20ImGui-1.92.7-1F6FEB)
![JOML](https://img.shields.io/badge/JOML-1.10.9-6E4C9E)
![Jackson](https://img.shields.io/badge/Jackson-2.23.0-2E7D32)
![JUnit](https://img.shields.io/badge/JUnit-6.1.3-25A162?logo=junit5&logoColor=white)

## Getting Started (not fully implemented yet)

Requirements: JDK 21 and the Android SDK (platform 36). The Gradle Wrapper downloads everything else.

```sh
./gradle build                      # compile, test and check javadoc
./gradcle :game-desktop:run         # run the game on "desktop"
# ... more to come
```

# License and Citation

Released under the [Strata Engine Academic License](LICENSE): free for study, teaching and non-commercial research, with attribution. Please cite as:
> * A. Tzamalis, "Strata: A Modular 2D Game Framework and Editor in Java"
> * A. Tzamalis, "Emberfall: A top-down RPG Game made in Java with Strata"

