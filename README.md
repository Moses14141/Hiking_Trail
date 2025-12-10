🥾 Kat's Hiking Trail Navigator

Kat's Hiking Trail Navigator is a simple interactive Java program where users explore a virtual hiking trail by typing commands. As you hike north, south, east, or west, the program tracks your path, updates your location based on special rules, and lets you look around at your surroundings.

This project was created for Programming I – Assignment 2, focusing on loops, string manipulation, and input handling in Java.

✨ Features

Interactive command system
Users can type:

go <direction> — hike North, South, East, or West

look — view a description of the current location

help — show all commands and tips

quit — exit the program

Journey tracking
The program records every step using a single string (e.g., NENN).

Smart location system
Your location changes depending on patterns in your journey:

Repeated North steps → Ridge

Long journey ending in North → Summit

Palindromes (like NEN) → Trailhead

East before North → Waterfall

Otherwise → Forest

Formatted status updates
Shows segment counts, direction totals, and current location.

🎯 Learning Goals

This project practices core Java skills:

Using different types of loops (do-while, while, for)

Parsing and validating user input

Using enums and switch statements

Manipulating strings

Displaying formatted output

Using Git correctly throughout development
