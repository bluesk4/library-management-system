
/*
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("\n=== Library Management System ===");
            System.out.println("1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Show All Books");
            System.out.println("4. Show All Members");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. Check Availability");
            System.out.println("8. Exit");
            System.out.print("Choose option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    String bid = scanner.nextLine();
                    System.out.print("Enter Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter Author: ");
                    String author = scanner.nextLine();
                    library.addBook(bid, title, author);
                    break;
                    
                case 2:
                    System.out.print("Enter Member ID: ");
                    String mid = scanner.nextLine();
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();
                    library.addMember(mid, name);
                    break;
                    
                case 3:
                    library.showAllBooks();
                    break;
                    
                case 4:
                    library.showAllMembers();
                    break;
                    
                case 5:
                    System.out.print("Enter Book ID: ");
                    String issueBookId = scanner.nextLine();
                    System.out.print("Enter Member ID: ");
                    String issueMemberId = scanner.nextLine();
                    library.issueBook(issueBookId, issueMemberId);
                    break;
                    
                case 6:
                    System.out.print("Enter Book ID: ");
                    String returnBookId = scanner.nextLine();
                    System.out.print("Enter Member ID: ");
                    String returnMemberId = scanner.nextLine();
                    library.returnBook(returnBookId, returnMemberId);
                    break;
                    
                case 7:
                    System.out.print("Enter Book ID: ");
                    String checkBookId = scanner.nextLine();
                    library.checkAvailability(checkBookId);
                    break;
                    
                case 8:
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;
                    
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

*/
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("\n=== Library Management System ===");
            System.out.println("1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Show All Books");
            System.out.println("4. Show All Members");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. Check Availability");
            System.out.println("8. Exit");
            System.out.print("Choose option (1-8): ");
            
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                
                switch (choice) {
                    case 1:
                        System.out.print("Enter Book ID: ");
                        String bid = scanner.nextLine().trim();
                        System.out.print("Enter Title: ");
                        String title = scanner.nextLine().trim();
                        System.out.print("Enter Author: ");
                        String author = scanner.nextLine().trim();
                        
                        if (bid.isEmpty() || title.isEmpty() || author.isEmpty()) {
                            System.out.println("Error: All fields are required!");
                        } else {
                            library.addBook(bid, title, author);
                        }
                        break;
                        
                    case 2:
                        System.out.print("Enter Member ID: ");
                        String mid = scanner.nextLine().trim();
                        System.out.print("Enter Name: ");
                        String name = scanner.nextLine().trim();
                        
                        if (mid.isEmpty() || name.isEmpty()) {
                            System.out.println("Error: All fields are required!");
                        } else {
                            library.addMember(mid, name);
                        }
                        break;
                        
                    case 3:
                        library.showAllBooks();
                        break;
                        
                    case 4:
                        library.showAllMembers();
                        break;
                        
                    case 5:
                        System.out.print("Enter Book ID: ");
                        String issueBookId = scanner.nextLine().trim();
                        System.out.print("Enter Member ID: ");
                        String issueMemberId = scanner.nextLine().trim();
                        
                        if (issueBookId.isEmpty() || issueMemberId.isEmpty()) {
                            System.out.println("Error: Both IDs are required!");
                        } else {
                            library.issueBook(issueBookId, issueMemberId);
                        }
                        break;
                        
                    case 6:
                        System.out.print("Enter Book ID: ");
                        String returnBookId = scanner.nextLine().trim();
                        System.out.print("Enter Member ID: ");
                        String returnMemberId = scanner.nextLine().trim();
                        
                        if (returnBookId.isEmpty() || returnMemberId.isEmpty()) {
                            System.out.println("Error: Both IDs are required!");
                        } else {
                            library.returnBook(returnBookId, returnMemberId);
                        }
                        break;
                        
                    case 7:
                        System.out.print("Enter Book ID: ");
                        String checkBookId = scanner.nextLine().trim();
                        
                        if (checkBookId.isEmpty()) {
                            System.out.println("Error: Book ID is required!");
                        } else {
                            library.checkAvailability(checkBookId);
                        }
                        break;
                        
                    case 8:
                        System.out.println("Thank you for using Library System. Goodbye!");
                        scanner.close();
                        return;
                        
                    default:
                        System.out.println("Error: Please enter a number between 1 and 8!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number!");
            }
        }
    }
}