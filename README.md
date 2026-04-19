# 🎯 Number Guessing Game (Java)

A fun and interactive **Number Guessing Game** built using **Java**.
The program generates a random number, and the player has limited attempts to guess it correctly.

---

## 🚀 Features

* 🎲 Random number generation (1–100)
* 🔢 User input through console
* 📉 Hints ("Too High" / "Too Low")
* ⏳ Limited attempts (7 tries)
* 🏆 Win/Lose outcome system

---

## 🛠️ Tech Stack

* **Java**
* **OOP Basics**
* **Random Class**
* **Scanner Class (User Input)**

---

## 📂 Project Structure

```id="code3"
📁 NumberGuessingGame
│── NumberGuessingGame.java   # Main program
```

---

## ⚙️ How It Works

* A random number between **1 and 100** is generated
* User gets **7 attempts** to guess the number
* After each guess:

  * 📉 "Too Low" → guess higher
  * 📈 "Too High" → guess lower
* Game ends when:

  * User guesses correctly ✅
  * Attempts are exhausted ❌

Example from your code:
👉 

---

## 💻 How to Run

1. Compile the program:

   ```bash
   javac NumberGuessingGame.java
   ```

2. Run the program:

   ```bash
   java NumberGuessingGame
   ```

---

## 📸 Sample Output

```id="code4"
NUMBER GUESSING GAME
Guess number between 1 to 100
Enter your guess: 50
Too Low
Enter your guess: 75
Too High
```

---

## ⚠️ Limitations

* Fixed number of attempts (7)
* No difficulty levels
* Console-based (no GUI)

---

## 🔮 Future Improvements

* Add difficulty levels (Easy/Medium/Hard)
* Track score and leaderboard
* Add GUI using Java Swing
* Allow replay option

---

## 👨‍💻 Author

**Aditya Chavhan**

* 💼 Aspiring Full Stack Developer
* 🚀 Passionate about building web applications and AI-based projects

---

## ⭐ If you like this project

Give it a ⭐ on GitHub!
