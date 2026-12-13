# Library Manager


**Name:** [XZ Kiel C. Villarin]
**Section:** [CSIT227 G7]

## Description
Library Manager is a desktop app that lets a user add, view, search, edit, borrow/return, and remove books from their collection.

### Features:
- Add books (title, author, genre, year) and magazines (title, issue number, year)
- Edit and delete items (delete asks for confirmation)
- Search by title, with a Clear button to show everything again
- Borrow and return items (asks for the borrower's name)
- Sort the table by clicking a column header
- File > Exit menu
- Input validation with error dialogs; the program does not crash on bad input

## How to run
1. Open the project in IntelliJ IDEA (JDK 17 or newer).
2. Open `src/com/library/Main.java`.
3. Click the green `run arrow` next to `main`.
---
## Screenshot
![Library Manager](docs/screenshot.PNG)

---
## UML Class Diagram
![UML](docs/uml.PNG)

>coded in mermaid.live
---
## Reflection
Based on my experiences and the topics that I've tackled through my OOP journey, the hardest thing that I'm still mastering or learning more is exception handling. I find it difficult sometimes to identify what kind of exception should be handled and what message should be displayed to the user. Although I understand the basic concepts of it, I still find myself struggling sometimes, and that is why for me it is the hardest lesson so far.

I have learned a lot from this subject, especially the four main principles of OOP, which are Encapsulation, Inheritance, Polymorphism, and Abstraction. These four principles helped me understand how to create basic or simple programs that are structured and easy to manage. Honestly speaking, I still need more practice, especially in applying these concepts independently, because I know these will improve my problem-solving skills and my understanding beyond just writing code.

As for where I used each OOP principle, firstly, Encapsulation. I used this when creating classes with private attributes to prevent other parts of the program from directly changing the data, meaning keeping it protected inside a class.

Secondly, Inheritance. I used this when I was creating a child class that inherits from a parent class, meaning this allows one class to acquire the properties and methods of another class.

Thirdly, Polymorphism. I used this when different classes share the same method name but each performs it in its own way, meaning one method call can produce different results depending on the object.

Lastly, Abstraction. I used this when I wanted to hide the complex details of a class and only show what is necessary to the user, such as using abstract classes or interfaces. This helped making my programs cleaner and easier to understand.

---
