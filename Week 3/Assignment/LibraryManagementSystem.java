import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class LibraryManagementSystem {
    public static void main(String[] args) throws ParseException {
        // Initialize library details
        Book.setLibraryName("City Central Library");
        Book.setFinePerDay(2.0);
        Book.setMaxBooksAllowed(3);

        // Create some books
        Book[] books = {
            new Book("B001", "Java Programming", "John Doe", "978-1", "Programming"),
            new Book("B002", "Data Structures", "Jane Smith", "978-2", "Computer Science"),
            new Book("B003", "World History", "Albert Einstein", "978-3", "History"),
            new Book("B004", "Physics Fundamentals", "Isaac Newton", "978-4", "Science"),
            new Book("B005", "Art of War", "Sun Tzu", "978-5", "Philosophy")
        };

        // Create members
        Member student = new StudentMember("M001", "Alice", "Student", "2022-01-01");
        Member faculty = new FacultyMember("M002", "Dr. Bob", "Faculty", "2021-09-01");
        Member general = new GeneralMember("M003", "Charlie", "General", "2023-03-15");

        Member[] members = {student, faculty, general};

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        // Issue some books
        student.issueBook(books[0], "2023-08-01", "2023-08-10");
        student.issueBook(books[1], "2023-08-01", "2023-08-10");
        faculty.issueBook(books[2], "2023-07-20", "2023-08-20");
        general.issueBook(books[3], "2023-07-25", "2023-08-05");

        // Attempt to issue more than allowed books
        student.issueBook(books[3], "2023-08-01", "2023-08-10"); // Should fail, limit exceeded

        // Return a book late to check fine calculation
        student.returnBook("B001", "2023-08-15"); // 5 days late

        // Renew a book
        faculty.renewBook("B002", "2023-08-30"); // Should fail, book not issued by faculty
        student.renewBook("B002", "2023-08-20"); // Renew successfully

        // Search books by category
        Book[] programmingBooks = Book.searchBooks(books, "Programming");
        System.out.println("\nProgramming books available:");
        for (Book b : programmingBooks) {
            System.out.println("- " + b.getTitle());
        }

        // Reserve a book
        general.reserveBook(books[1]);

        // Generate library report
        Book.generateLibraryReport(books, members);
    }
}

// Book class
class Book {
    private String bookId;
    private String title;
    private String author;
    private String isbn;
    private String category;
    private boolean isIssued;
    private String issueDate;
    private String dueDate;
    private int timesIssued;

    private static int totalBooks = 0;
    private static String libraryName;
    private static double finePerDay;
    private static int maxBooksAllowed;

    public Book(String bookId, String title, String author, String isbn, String category) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.category = category;
        this.isIssued = false;
        this.issueDate = null;
        this.dueDate = null;
        this.timesIssued = 0;
        totalBooks++;
    }

    // Getters and setters
    public String getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public String getCategory() { return category; }
    public boolean isIssued() { return isIssued; }
    public String getIssueDate() { return issueDate; }
    public String getDueDate() { return dueDate; }
    public int getTimesIssued() { return timesIssued; }

    public static int getTotalBooks() { return totalBooks; }
    public static String getLibraryName() { return libraryName; }
    public static double getFinePerDay() { return finePerDay; }
    public static int getMaxBooksAllowed() { return maxBooksAllowed; }

    public static void setLibraryName(String name) { libraryName = name; }
    public static void setFinePerDay(double fine) { finePerDay = fine; }
    public static void setMaxBooksAllowed(int max) { maxBooksAllowed = max; }

    // Issue book
    public boolean issue(String issueDate, String dueDate) {
        if (isIssued) {
            System.out.println("Book '" + title + "' is already issued.");
            return false;
        }
        this.isIssued = true;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
        timesIssued++;
        return true;
    }

    // Return book
    public double returnBook(String returnDate) {
        if (!isIssued) {
            System.out.println("Book '" + title + "' is not issued.");
            return 0;
        }
        double fine = calculateFine(returnDate);
        this.isIssued = false;
        this.issueDate = null;
        this.dueDate = null;
        return fine;
    }

    // Calculate fine based on overdue days
    public double calculateFine(String returnDate) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date due = sdf.parse(dueDate);
            Date ret = sdf.parse(returnDate);
            long diff = ret.getTime() - due.getTime();
            long daysLate = diff / (1000 * 60 * 60 * 24);
            if (daysLate > 0) {
                double fine = daysLate * finePerDay;
                System.out.println("Book '" + title + "' returned late by " + daysLate + " days. Fine: $" + fine);
                return fine;
            }
        } catch (ParseException e) {
            System.out.println("Invalid date format for fine calculation.");
        }
        return 0;
    }

    // Renew book
    public boolean renew(String newDueDate) {
        if (!isIssued) {
            System.out.println("Book '" + title + "' is not issued, cannot renew.");
            return false;
        }
        this.dueDate = newDueDate;
        System.out.println("Book '" + title + "' renewed successfully until " + newDueDate);
        return true;
    }

    // Search books by category
    public static Book[] searchBooks(Book[] books, String category) {
        List<Book> found = new ArrayList<>();
        for (Book b : books) {
            if (b.getCategory().equalsIgnoreCase(category) && !b.isIssued()) {
                found.add(b);
            }
        }
        return found.toArray(new Book[0]);
    }

    // Display book info
    public void displayInfo() {
        System.out.println("BookID: " + bookId + ", Title: " + title + ", Author: " + author + ", Category: " + category +
                ", Issued: " + (isIssued ? "Yes" : "No"));
    }

    // Static methods for library reports

    // List overdue books
    public static void getOverdueBooks(Book[] books, String currentDate) {
        System.out.println("\nOverdue Books:");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date current = sdf.parse(currentDate);
            for (Book b : books) {
                if (b.isIssued()) {
                    Date due = sdf.parse(b.getDueDate());
                    if (current.after(due)) {
                        System.out.println("- " + b.getTitle() + " (Due: " + b.getDueDate() + ")");
                    }
                }
            }
        } catch (ParseException e) {
            System.out.println("Invalid current date format.");
        }
    }

    // Most popular books (by times issued)
    public static void getMostPopularBooks(Book[] books) {
        System.out.println("\nMost Popular Books:");
        Arrays.sort(books, (a, b) -> b.getTimesIssued() - a.getTimesIssued());
        for (int i = 0; i < Math.min(3, books.length); i++) {
            System.out.println((i + 1) + ". " + books[i].getTitle() + " - Issued " + books[i].getTimesIssued() + " times");
        }
    }

    // Generate library report
    public static void generateLibraryReport(Book[] books, Member[] members) {
        System.out.println("\n--- Library Report ---");
        System.out.println("Library: " + libraryName);
        System.out.println("Total Books: " + totalBooks);
        System.out.println("Total Members: " + Member.getTotalMembers());

        int issuedCount = 0;
        for (Book b : books) {
            if (b.isIssued()) issuedCount++;
        }
        System.out.println("Books Issued: " + issuedCount);

        getMostPopularBooks(books);
        getOverdueBooks(books, getCurrentDate());

        double totalFines = 0;
        for (Member m : members) {
            totalFines += m.getTotalFines();
        }
        System.out.printf("Total Fines Collected: $%.2f\n", totalFines);
    }

    // Utility to get current date as String
    public static String getCurrentDate() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        return sdf.format(new Date());
    }
}

// Member abstract class
abstract class Member {
    protected String memberId;
    protected String memberName;
    protected String memberType;
    protected Book[] booksIssued;
    protected int booksCount;
    protected double totalFines;
    protected String membershipDate;

    protected static int totalMembers = 0;

    public Member(String memberId, String memberName, String memberType, String membershipDate) {
        this.memberId = memberId;
        this.memberName = memberName;
        this.memberType = memberType;
        this.membershipDate = membershipDate;
        this.booksIssued = new Book[Book.getMaxBooksAllowed()];
        this.booksCount = 0;
        this.totalFines = 0;
        totalMembers++;
    }

    public String getMemberId() { return memberId; }
    public String getMemberName() { return memberName; }
    public String getMemberType() { return memberType; }
    public double getTotalFines() { return totalFines; }
    public static int getTotalMembers() { return totalMembers; }

    // Abstract methods for borrowing privileges
    public abstract int getMaxBooksAllowed();

    // Issue a book to member
    public boolean issueBook(Book book, String issueDate, String dueDate) {
        if (booksCount >= getMaxBooksAllowed()) {
            System.out.println(memberType + " member " + memberName + " has reached max allowed books.");
            return false;
        }
        if (book.isIssued()) {
            System.out.println("Book '" + book.getTitle() + "' is already issued.");
            return false;
        }
        boolean issued = book.issue(issueDate, dueDate);
        if (issued) {
            booksIssued[booksCount++] = book;
            System.out.println(memberType + " member " + memberName + " issued book '" + book.getTitle() + "'");
            return true;
        }
        return false;
    }

    // Return a book
    public void returnBook(String bookId, String returnDate) {
        for (int i = 0; i < booksCount; i++) {
            if (booksIssued[i] != null && booksIssued[i].getBookId().equals(bookId)) {
                double fine = booksIssued[i].returnBook(returnDate);
                totalFines += fine;
                System.out.println(memberName + " returned book '" + booksIssued[i].getTitle() + "' with fine $" + fine);
                // Remove from issued books list
                for (int j = i; j < booksCount - 1; j++) {
                    booksIssued[j] = booksIssued[j + 1];
                }
                booksIssued[--booksCount] = null;
                return;
            }
        }
        System.out.println("Book with ID " + bookId + " not found in " + memberName + "'s issued books.");
    }

    // Renew a book
    public void renewBook(String bookId, String newDueDate) {
        for (int i = 0; i < booksCount; i++) {
            if (booksIssued[i].getBookId().equals(bookId)) {
                booksIssued[i].renew(newDueDate);
                return;
            }
        }
        System.out.println("Book with ID " + bookId + " not found in " + memberName + "'s issued books.");
    }

    // Reserve a book (simple simulation)
    public void reserveBook(Book book) {
        System.out.println(memberName + " reserved book '" + book.getTitle() + "'.");
    }
}

// Student member with max 3 books
class StudentMember extends Member {
    public StudentMember(String id, String name, String type, String membershipDate) {
        super(id, name, type, membershipDate);
    }
    @Override
    public int getMaxBooksAllowed() {
        return 3;
    }
}

// Faculty member with max 5 books
class FacultyMember extends Member {
    public FacultyMember(String id, String name, String type, String membershipDate) {
        super(id, name, type, membershipDate);
    }
    @Override
    public int getMaxBooksAllowed() {
        return 5;
    }
}

// General member with max 2 books
class GeneralMember extends Member {
    public GeneralMember(String id, String name, String type, String membershipDate) {
        super(id, name, type, membershipDate);
    }
    @Override
    public int getMaxBooksAllowed() {
        return 2;
    }
}
