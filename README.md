# Fitness Tracker

A Java Swing fitness tracker with a shared light theme, sidebar navigation,
weekly summary cards, and consistent entry forms and history tables.

## Run

Use a JDK (Java 8 or newer), or run `Main` from IntelliJ IDEA:

```sh
mkdir -p out
javac -d out src/*.java
java -cp out Main
```

## Styling

`src/UiTheme.java` contains the colors, fonts, rounded buttons and cards, and
shared page layouts. It uses the JDK's Nimbus look and feel with custom Swing
painting, so no libraries or build-tool changes are required.

`src/Main.java` creates the sidebar and registers the existing CardLayout routes.
`src/DashBoardPanel.java` builds the overview and derives summary totals from its
table data. Each activity screen uses the shared helpers in `UiTheme`.

The window resizes down to 960 × 720; tables scroll when needed. Buttons support
keyboard focus, and form labels are associated with their controls.

## Current functionality

The tables retain the original hardcoded sample data. The dashboard and history
screens have separate sample datasets. Add/remove forms validate positive whole
numbers and preview the selected day and amount; entry persistence and daily
averages are not implemented yet.
