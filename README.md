# 📊 Student Grade Tracker

A command-line Java application for managing students, tracking grades, computing statistics, and ranking performance. Built as a hands-on Java learning project covering core OOP principles, data structures, algorithms, and file I/O.

---

## 🎯 Project Goals

- Practice real-world Java development from scratch
- Build problem-solving intuition applicable to technical interviews and LeetCode
- Produce clean, well-structured code worthy of a professional portfolio

---

## 🗺️ Roadmap

| Phase | Feature | Key Java Concepts |
|-------|---------|-------------------|
| 1 | Student model | Classes, objects, constructors, instance variables |
| 2 | Add & store students | ArrayLists, loops, methods |
| 3 | Grade statistics | Math logic, iterating collections |
| 4 | Ranking students | Sorting algorithms, Comparators |
| 5 | Search & filter | Conditionals, Streams (intro) |
| 6 | Save & load data | File I/O, error handling, exceptions |
| 7 | Polish & refactor | Interfaces, enums, clean code principles |

---

## ✨ Features

- ➕ Add and remove students
- 📝 Assign and update grades per subject
- 📈 Compute statistics — average, highest, lowest, standard deviation
- 🏆 Rank students by GPA or individual subject performance
- 🔍 Search and filter students by name, grade range, or subject
- 💾 Persist data to a file and reload on startup

---

## 🛠️ Tech Stack

- **Language:** Java 17+
- **Build Tool:** None (plain javac) → Maven added in later phases
- **Storage:** CSV / JSON flat file
- **Testing:** Manual CLI testing → JUnit introduced in later phases

---

## 🚀 Getting Started

### Prerequisites
- Java 17 or higher installed
- A terminal / command prompt
- Any IDE (IntelliJ IDEA recommended) or VS Code with the Java extension

### Run the project
```bash
# Clone the repo
git clone https://github.com/YOUR_USERNAME/student-grade-tracker.git
cd student-grade-tracker

# Compile
javac src/*.java

# Run
java -cp src Main
```

---

## 📁 Project Structure

```
student-grade-tracker/
├── src/
│   ├── Main.java             # Entry point
│   ├── Student.java          # Student model
│   ├── GradeTracker.java     # Core logic
│   ├── FileManager.java      # Save & load data (Phase 6)
│   └── Utils.java            # Helper methods
├── data/
│   └── students.csv          # Persisted student data
├── README.md
└── .gitignore
```

---

## 🧠 Learning Outcomes

By completing this project you will be comfortable with:

- **OOP fundamentals** — classes, encapsulation, constructors, getters/setters
- **Collections** — ArrayList, HashMap, sorting and searching
- **Algorithms** — implementing and understanding sort, search, and filter logic
- **File I/O** — reading and writing persistent data
- **Exception handling** — writing robust, crash-resistant code
- **Clean code** — refactoring, naming conventions, and code organisation

---

## 🤝 Contributing

This is a personal learning project but feel free to fork it, suggest improvements, or use it as a template for your own Java journey!

---

## 📄 License

MIT License — use this however you like.