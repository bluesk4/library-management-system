
/*
import java.util.*;

class Library {
    private Map<String, Book> books;
    private Map<String, Member> members;
    
    public Library() {
        books = new HashMap<>();
        members = new HashMap<>();
        addSampleData();
    }
    
    private void addSampleData() {
        addBook("B001", "Java Programming", "John Doe");
        addBook("B002", "Data Structures", "Jane Smith");
        addBook("B003", "Algorithms", "Robert Johnson");
        
        addMember("M001", "Alice");
        addMember("M002", "Bob");
    }
    
    // Book management
    public void addBook(String id, String title, String author) {
        books.put(id, new Book(id, title, author));
        System.out.println("Book added: " + title);
    }
    
    public void showAllBooks() {
        System.out.println("\n=== All Books ===");
        for (Book book : books.values()) {
            System.out.println(book);
        }
    }
    
    // Member management
    public void addMember(String id, String name) {
        members.put(id, new Member(id, name));
        System.out.println("Member added: " + name);
    }
    
    public void showAllMembers() {
        System.out.println("\n=== All Members ===");
        for (Member member : members.values()) {
            System.out.println(member);
        }
    }
    
    // Issue book
    public void issueBook(String bookId, String memberId) {
        Book book = books.get(bookId);
        Member member = members.get(memberId);
        
        if (book == null) {
            System.out.println("Book not found!");
            return;
        }
        if (member == null) {
            System.out.println("Member not found!");
            return;
        }
        if (!book.isAvailable()) {
            System.out.println("Book is not available!");
            return;
        }
        if (!member.canBorrow()) {
            System.out.println("Member has reached borrowing limit!");
            return;
        }
        
        book.setAvailable(false);
        member.borrowBook(bookId);
        System.out.println("Book issued: " + book.getTitle() + 
                          " to " + member.getName());
    }
    
    // Return book
    public void returnBook(String bookId, String memberId) {
        Book book = books.get(bookId);
        Member member = members.get(memberId);
        
        if (book == null || member == null) {
            System.out.println("Invalid book or member!");
            return;
        }
        
        if (book.isAvailable()) {
            System.out.println("Book was not issued!");
            return;
        }
        
        book.setAvailable(true);
        member.returnBook(bookId);
        System.out.println("Book returned: " + book.getTitle());
    }
    
    // Check availability
    public void checkAvailability(String bookId) {
        Book book = books.get(bookId);
        if (book != null) {
            System.out.println(book.getTitle() + " is " + 
                (book.isAvailable() ? "available" : "not available"));
        } else {
            System.out.println("Book not found!");
        }
    }
}

*/
import java.util.*;

class Library {
    private Map<String, Book> books;
    private Map<String, Member> members;
    private Map<String, String> issuedTo; // bookId -> memberId
    
    public Library() {
        books = new HashMap<>();
        members = new HashMap<>();
        issuedTo = new HashMap<>();
        addSampleData();
    }
    
    private void addSampleData() {
        addBook("B001", "Java Programming", "John Doe");
        addBook("B002", "Data Structures", "Jane Smith");
        addBook("B003", "Algorithms", "Robert Johnson");
        
        addMember("M001", "Alice");
        addMember("M002", "Bob");
    }
    
    // Book management
    public void addBook(String id, String title, String author) {
        if (books.containsKey(id)) {
            System.out.println("Error: Book ID already exists!");
            return;
        }
        books.put(id, new Book(id, title, author));
        System.out.println("Book added: " + title);
    }
    
    public void showAllBooks() {
        System.out.println("\n=== All Books ===");
        if (books.isEmpty()) {
            System.out.println("No books in library.");
            return;
        }
        for (Book book : books.values()) {
            System.out.println(book);
        }
    }
    
    // Member management
    public void addMember(String id, String name) {
        if (members.containsKey(id)) {
            System.out.println("Error: Member ID already exists!");
            return;
        }
        members.put(id, new Member(id, name));
        System.out.println("Member added: " + name);
    }
    
    public void showAllMembers() {
        System.out.println("\n=== All Members ===");
        if (members.isEmpty()) {
            System.out.println("No members registered.");
            return;
        }
        for (Member member : members.values()) {
            System.out.println(member);
        }
    }
    
    // Issue book
    public void issueBook(String bookId, String memberId) {
        // Check if book exists
        if (!books.containsKey(bookId)) {
            System.out.println("Error: Book not found!");
            return;
        }
        
        // Check if member exists
        if (!members.containsKey(memberId)) {
            System.out.println("Error: Member not found!");
            return;
        }
        
        Book book = books.get(bookId);
        Member member = members.get(memberId);
        
        // Check if book is available
        if (!book.isAvailable()) {
            System.out.println("Error: Book is already issued!");
            return;
        }
        
        // Check if member can borrow more
        if (!member.canBorrow()) {
            System.out.println("Error: Member has reached borrowing limit (3 books)!");
            return;
        }
        
        // Check if member already has this book
        if (member.getBorrowedBooks().contains(bookId)) {
            System.out.println("Error: Member already has this book!");
            return;
        }
        
        // Issue the book
        book.setAvailable(false);
        member.borrowBook(bookId);
        issuedTo.put(bookId, memberId);
        
        System.out.println("Book issued: " + book.getTitle() + 
                          " to " + member.getName());
    }
    
    // Return book
    public void returnBook(String bookId, String memberId) {
        // Check if book exists
        if (!books.containsKey(bookId)) {
            System.out.println("Error: Book not found!");
            return;
        }
        
        // Check if member exists
        if (!members.containsKey(memberId)) {
            System.out.println("Error: Member not found!");
            return;
        }
        
        Book book = books.get(bookId);
        Member member = members.get(memberId);
        
        // Check if book is actually issued
        if (book.isAvailable()) {
            System.out.println("Error: Book was not issued!");
            return;
        }
        
        // Check if this member issued this book
        String issuedMemberId = issuedTo.get(bookId);
        if (issuedMemberId == null || !issuedMemberId.equals(memberId)) {
            System.out.println("Error: This book was not issued to this member!");
            return;
        }
        
        // Return the book
        book.setAvailable(true);
        member.returnBook(bookId);
        issuedTo.remove(bookId);
        
        System.out.println("✓ Book returned: " + book.getTitle());
    }
    
    // Check availability
    public void checkAvailability(String bookId) {
        Book book = books.get(bookId);
        if (book == null) {
            System.out.println("Error: Book not found!");
        } else {
            if (book.isAvailable()) {
                System.out.println("✓ " + book.getTitle() + " is available");
            } else {
                String memberId = issuedTo.get(bookId);
                if (memberId != null) {
                    Member member = members.get(memberId);
                    System.out.println("✗ " + book.getTitle() + " is issued to " + 
                                      member.getName());
                }
            }
        }
    }
}