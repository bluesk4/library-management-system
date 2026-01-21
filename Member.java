/*
import java.util.ArrayList;
import java.util.List;

class Member {
    private String id;
    private String name;
    private List<String> borrowedBooks;
    
    public Member(String id, String name) {
        this.id = id;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
    }
    
    public String getId() { return id; }
    public String getName() { return name; }
    public List<String> getBorrowedBooks() { return borrowedBooks; }
    
    public boolean canBorrow() {
        return borrowedBooks.size() < 3;
    }
    
    public void borrowBook(String bookId) {
        borrowedBooks.add(bookId);
    }
    
    public void returnBook(String bookId) {
        borrowedBooks.remove(bookId);
    }
    
    @Override
    public String toString() {
        return id + " | " + name + " | Books: " + borrowedBooks.size();
    }
}

*/

import java.util.ArrayList;
import java.util.List;

class Member {
    private String id;
    private String name;
    private List<String> borrowedBooks;
    
    public Member(String id, String name) {
        this.id = id;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
    }
    
    public String getId() { return id; }
    public String getName() { return name; }
    public List<String> getBorrowedBooks() { return borrowedBooks; }
    
    public boolean canBorrow() {
        return borrowedBooks.size() < 3; // Max 3 books
    }
    
    public boolean borrowBook(String bookId) {
        if (borrowedBooks.contains(bookId)) {
            return false; // Already has this book
        }
        borrowedBooks.add(bookId);
        return true;
    }
    
    public boolean returnBook(String bookId) {
        return borrowedBooks.remove(bookId);
    }
    
    @Override
    public String toString() {
        return id + " | " + name + " | Books borrowed: " + borrowedBooks.size() + 
               " [" + String.join(", ", borrowedBooks) + "]";
    }
}