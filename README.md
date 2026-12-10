# 2D Numerical Double Integral Calculator (Simpson's Rule)

A desktop application written in **Java** with a **Swing** graphical user interface that numerically approximates 2D double integrals using the composite **Simpson's rule**, powered by the `exp4j` mathematical expression parser.

## Features
- **Custom Mathematical Expressions:** Evaluate arbitrary multivariable functions $f(x, y)$ at runtime using `exp4j`.
- **Two Integration Orders:**
  - **Standard (`dx dy`):** Supports outer constant limits $[a_y, b_y]$ and inner limits $a_x(y), b_x(y)$ as functions of $y$.
  - **Reverse (`dy dx`):** Supports outer constant limits $[a_x, b_x]$ and inner limits $a_y(x), b_y(x)$ as functions of $x$.
- **Input Validation:** Enforces even subinterval counts (`nx` and `ny`) required by Simpson's rule and handles numeric/expression parsing errors gracefully.
- **Interactive GUI:** Built with `javax.swing` (`JFrame`, `JTextField`, `JComboBox`, `JButton`, and `JLabel`) for straightforward input and result display.

## Project Structure
- `Main.java` — Application entry point that initializes the GUI.
- `Gui.java` — Swing interface, user input fields, integration mode selection, input validation, and action handling.
- `IntegralCalculator.java` — Numerical integration engine implementing `simpson2D` and `simpson2DReverse` using composite Simpson's rule.

## Prerequisites & Setup
1. **Java Development Kit (JDK):** Java 8 or newer installed.
2. **`exp4j` Library:** Include the `exp4j` JAR dependency in your project classpath (or build tool such as Maven/Gradle).
3. **Compile & Run (example via terminal):**
   ```bash
   javac -cp ".:path/to/exp4j.jar" Main.java Gui.java IntegralCalculator.java
   java -cp ".:path/to/exp4j.jar" Main
   ```
   *(On Windows, use `;` instead of `:` in `-cp`.)*

## Usage
1. Enter the integrand function `f(x, y)` (default: `x^2 + y^2`).
2. Enter the lower and upper limits (`ax`, `bx`, `ay`, `by`) according to the chosen integration mode.
3. Enter **even** positive integers for `nx` and `ny` (default: `10` and `10`).
4. Select `dx dy` or `dy dx (reverse)` from the **Mode** dropdown and click **Calculate**.

## Mathematical Method
For a composite Simpson's rule over $n$ even subintervals with step size $h = \frac{b - a}{n}$, weights follow the pattern $(1, 4, 2, 4, \dots, 2, 4, 1)$ across grid points $x_i = a + i h$. The calculator nests this weighting across the inner and outer dimensions for both `dx dy` and `dy dx` evaluations.
