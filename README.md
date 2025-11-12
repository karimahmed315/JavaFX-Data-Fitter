# JavaFX Polynomial Data Fitter

A cross-platform desktop application built in Java that loads 2D data from plain text files, performs a least-squares polynomial fit, and plots the original data against the computed polynomial curve.

Date Completed: Jan 2025

## Highlights
- Clean separation of concerns across dedicated packages.
- Event-driven JavaFX GUI with FXML for layout and a controller for user interaction.
- Extensible math utilities for polynomial fitting using standard linear algebra constructs.
- Histogram binning strategies implemented via an abstract base and concrete rule classes.
- Lightweight statistical helpers for quick exploratory analysis.

## Technology Stack
| Aspect        | Details |
|---------------|---------|
| Language      | Java (JDK 8) |
| GUI           | JavaFX 8 |
| Math Library  | Apache Commons Math 3.6.1 (LU decomposition, matrix operations) |
| Build / IDE   | NetBeans (any modern Java IDE works) |

## Architecture Overview
```
src/
  GUI/          -> JavaFX entry point, FXML controller, scene setup
  mathutils/    -> Polynomial data fitting logic (matrix assembly & solve)
  statutils/    -> Statistical helper routines
  binmethod/    -> Histogram bin size selection rules (Sturges, Rice, etc.)
  TestPackages/ -> Unit tests for core packages
```
Core responsibilities:
- `GUI` package manages user actions (loading files, selecting polynomial order) and rendering a `ScatterChart` with both raw and fitted data.
- `mathutils.DataFitting` constructs the normal equations (A^T A and A^T y) for a chosen polynomial degree and solves for coefficient vector x.
- `binmethod` package defines an abstract `BinFormulae` base with specialized implementations (`SturgesFormula`, `RiceRule`, `SquareRootChoice`).
- `statutils` provides computation of summary figures and normalization helpers.

## Polynomial Fitting Method
Given data points (x_i, y_i) and a desired polynomial degree d:
1. Construct design matrix A where each row i is `[1, x_i, x_i^2, ..., x_i^d]`.
2. Form vector y of observed values.
3. Build the normal equation components: `N = A^T A` and `b = A^T y`.
4. Solve `N x = b` for coefficient vector x using LU decomposition (via Apache Commons Math).
5. Evaluate the polynomial P(x) = Σ x_k * X^k for plotting.

This approach minimizes the sum of squared residuals between observed y_i and predicted values.

## Data File Format
Input files (e.g., `measurementData.txt`, `measurementData2.txt`) are simple text files containing two numeric columns per line:
```
X Y
X Y
...
```
- Columns separated by whitespace (space or tab).
- Lines beginning with non-numeric content are ignored (if any; optional enhancement).

## Features
- Load arbitrary 2D numeric datasets.
- Choose polynomial order interactively.
- Visual overlay of raw data and fitted polynomial curve.
- Flexible histogram bin selection utilities for distribution analysis.
- Basic statistical summaries (counts, normalization).

## Installation & Setup
### Prerequisites
- Java JDK 8
- JavaFX 8 SDK available on your classpath (if using a JDK without bundled JavaFX)
- Apache Commons Math JAR (`commons-math3-3.6.1.jar`)

### Option 1: NetBeans / IDE
1. Clone or download this repository.
2. Open the project in NetBeans (or IntelliJ / Eclipse).
3. Add JavaFX libraries to the project classpath if not auto-detected.
4. Add `commons-math3-3.6.1.jar` to the project libraries.
5. Run the main class: `GUI.MainInterface`.

### Option 2: Command Line (Example)
Adjust paths as needed:
```
set JAVAFX_LIB=C:\path\to\javafx\lib
set CMATH=C:\path\to\commons-math3-3.6.1.jar
javac --class-path "%JAVAFX_LIB%\*;%CMATH%" -d out src\**\*.java
java  --class-path "out;%JAVAFX_LIB%\*;%CMATH%" GUI.MainInterface
```
If using JDK 8 with a bundled JavaFX, the `--class-path` segment may be simplified.

## Usage
1. Launch the application.
2. Click "Load Data" and select one of the sample measurement files.
3. Choose a polynomial order (e.g., 2, 3, 4...).
4. View plot: scatter points (original data) and smooth polynomial curve.
5. (Optional) Explore histogram and stats panels if implemented in the GUI.

## Testing
Unit tests reside in `src/TestPackages/` covering bin methods, math fitting, and statistical utilities. Run them via your IDE's test runner or integrate with a build tool (future enhancement: migrate to Maven/Gradle for automation).

## Extensibility
- Add new binning strategies by extending `BinFormulae`.
- Introduce regularization (e.g., ridge) by modifying the normal matrix before solve.
- Swap LU decomposition for QR or SVD for improved numerical stability on ill-conditioned datasets.
- Integrate an error metrics panel (R^2, RMSE) for fit quality evaluation.

## Roadmap / Potential Improvements
- Maven or Gradle build script for dependency management.
- Packaging as a self-contained runtime image (jlink / jpackage).
- Enhanced input validation and error dialogs.
- Export fitted coefficients to CSV/JSON.
- Add interactive axis scaling and tooltips.
- Optional logarithmic or weighted fitting modes.

## Sample Polynomial Coefficient Output (Conceptual)
After fitting a degree-3 polynomial:
```
P(x) = a0 + a1*x + a2*x^2 + a3*x^3
Coefficients: [a0=..., a1=..., a2=..., a3=...]
```
Values depend on the loaded dataset.

## Contributing
Issues and pull requests are welcome. Please keep changes focused and well-tested.
