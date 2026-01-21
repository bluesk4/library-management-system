# Library Management System

A simple Java-based Library Management System for managing books and members.

## Features
- Add and manage books
- Register and manage members
- Issue books to members
- Return books
- Check book availability
- Prevent issuing unavailable books

## How to Run
1. Make sure you have Java installed
2. Compile all files using the command: javac *.java
3. Run the program: java Main

## Sample Data
The system starts with 3 sample books and 2 sample members:
- Books: B001, B002, B003
- Members: M001, M002

## Code Structure
- `Book.java` - Book entity
- `Member.java` - Member entity  
- `Library.java` - Core library operations
- `Main.java` - User interface with menu

## Notes
- Members can borrow up to 3 books at a time
- Simple console-based interface
- No external database is required. Data is stored in the memory