# Bubble Sort Algorithm Visualization

## Overview

This project provides a visual, step-by-step animation of the Bubble Sort algorithm. It demonstrates how elements are compared, swapped, and progressively moved into their sorted positions through a graphical user interface.

The application is designed as an educational desktop tool for understanding how Bubble Sort works at each iteration in real time.

## Visualized Components

The application focuses on illustrating the core mechanics of Bubble Sort through interactive visualization.

Key elements include:

- Array state representation as dynamic visual bars
- Active comparison highlighting between elements
- Visual indication of sorted elements
- Real-time updates during swaps and iterations
- Random array generation for each new run

## Implementation Approach

The visualization is built around step-by-step execution of the sorting algorithm, allowing each operation to be rendered independently.

Key aspects of the implementation:

- Bubble Sort is executed incrementally to support animation
- Each comparison and swap triggers a UI update
- Sorting state is tracked throughout the process
- Rendering logic is separated from algorithm logic
- User controls manage execution flow (start, pause, reset, speed control)

## Tech Stack

- **Java 17** — core programming language
- **Java Swing** — GUI framework for visualization
- **Maven** — build and dependency management

## Requirements

Before running the project, make sure you have installed:

- Java JDK 17 or higher
- Apache Maven

Verify installations:

```bash
java -version
mvn -version
```

## Running the application

Clone the repository:

```bash
git clone <repository-url>
```

Navigate to the project directory:

```bash
cd bubble_sort_animation
```

Compile the project:

```bash
mvn clean compile
```

Run the application:

```bash
mvn exec:java -Dexec.mainClass="visualizer.MainWindow"
```

## How It Works

The application generates a random array of values and visualizes the Bubble Sort algorithm by animating each comparison and swap operation.

Users can control the animation speed and observe how the algorithm gradually moves the largest unsorted elements toward the end of the array.