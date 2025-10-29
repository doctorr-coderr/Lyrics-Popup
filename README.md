# Lyrics Popup

**Lyrics Popup** is a simple Java desktop program that displays song lyrics line by line using pop-up message boxes.
Each lyric line appears in a dialog window, and the user can move to the next line by pressing the **“OK”** button.
It’s a fun little interactive lyric viewer that brings your words to life — right on your desktop!

---

## Features

* Displays lyrics line by line in pop-up dialogs
* User advances to the next lyric by clicking **OK**
* Simple and easy-to-understand Java code
* Runs directly on your desktop — no browser needed
* Great example for learning how to use `JOptionPane` in Java

---

## How It Works

The program uses the `javax.swing.JOptionPane` class to show each lyric line in a message box.
The lyrics are stored in an array, and a simple `for` loop displays each one in order.

---

## Requirements

* **Java JDK** installed (version 8 or later)
* A terminal or command prompt

---

## How to Compile and Run

1. **Open your terminal or PowerShell**

   ```bash
   cd Desktop/Lyrics
   ```

2. **Compile the program**

   ```bash
   javac LyricsPopup.java
   ```

3. **Run the program**

   ```bash
   java LyricsPopup
   ```

4. Click **OK** on each pop-up to move through the lyrics

---

## Example

```text
🎵 Hey there, welcome to the show!
The rhythm flows, and the words just glow.
Click OK to move to the next line...
This is how the code starts to shine ✨
```

---

## Project Structure

```
Lyrics/
 ├── LyricsPopup.java     # Source code
 ├── LyricsPopup.class    # Compiled class file
```
---

## Learning Highlights

This project demonstrates:

* Basic Java syntax
* Looping through arrays
* GUI dialogs using `JOptionPane`
* Building simple, interactive desktop apps

---

## Author

Created by **doctorr-coderr**
Bringing creativity to code
