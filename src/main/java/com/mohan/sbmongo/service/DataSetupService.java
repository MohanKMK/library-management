package com.mohan.sbmongo.service;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import com.mohan.sbmongo.model.Book;
import com.mohan.sbmongo.model.LibrarySettings;
import com.mohan.sbmongo.model.Member;
import com.mohan.sbmongo.repo.BookRepository;
import com.mohan.sbmongo.repo.LibrarySettingsRepository;
import com.mohan.sbmongo.repo.MemberRepository;

@Service
public class DataSetupService implements CommandLineRunner {
    
    @Autowired
    private BookRepository bookRepository;
    
    @Autowired
    private MemberRepository memberRepository;
    
    @Autowired
    private LibrarySettingsRepository settingsRepository;
    
    @Override
    public void run(String... args) throws Exception {
        System.out.println("\n🚀 Starting Data Initialization...\n");
        
        // Initialize data only if collections are empty
        if (bookRepository.count() == 0) {
            initializeBooks();
        } else {
            System.out.println("📚 Books already exist (" + bookRepository.count() + " books)");
        }
        
        if (memberRepository.count() == 0) {
            initializeMembers();
        } else {
            System.out.println("👥 Members already exist (" + memberRepository.count() + " members)");
        }
        
        if (settingsRepository.count() == 0) {
            initializeSettings();
        } else {
            System.out.println("⚙️  Settings already exist");
        }
        
        printSummary();
    }
    
    private void initializeBooks() {
        System.out.println("📚 Initializing sample books...");
        
        // Fiction Books
        Book book1 = createBook(
            "978-0451524935",
            "1984",
            Arrays.asList("George Orwell"),
            "Secker & Warburg",
            1949,
            "1st",
            "Fiction",
            "English",
            328,
            5,
            new BigDecimal("12.99"),
            "A dystopian social science fiction novel",
            "https://images.example.com/1984.jpg",
            "Fiction Section, Shelf A-12"
        );
        
        Book book2 = createBook(
            "978-0061120084",
            "To Kill a Mockingbird",
            Arrays.asList("Harper Lee"),
            "J. B. Lippincott & Co.",
            1960,
            "1st",
            "Fiction",
            "English",
            281,
            3,
            new BigDecimal("14.99"),
            "Novel about racial injustice in the American South",
            "https://images.example.com/mockingbird.jpg",
            "Fiction Section, Shelf A-15"
        );
        
        Book book3 = createBook(
            "978-0743273565",
            "The Great Gatsby",
            Arrays.asList("F. Scott Fitzgerald"),
            "Charles Scribner's Sons",
            1925,
            "1st",
            "Fiction",
            "English",
            180,
            4,
            new BigDecimal("10.99"),
            "Tragic story of Jay Gatsby",
            "https://images.example.com/gatsby.jpg",
            "Fiction Section, Shelf A-10"
        );
        
        // Technology Books
        Book book4 = createBook(
            "978-0134685991",
            "Effective Java",
            Arrays.asList("Joshua Bloch"),
            "Addison-Wesley",
            2018,
            "3rd",
            "Technology",
            "English",
            416,
            7,
            new BigDecimal("45.99"),
            "A must-have book for every Java programmer",
            "https://images.example.com/effective-java.jpg",
            "Technology Section, Shelf T-05"
        );
        
        Book book5 = createBook(
            "978-1617293290",
            "Spring in Action",
            Arrays.asList("Craig Walls"),
            "Manning Publications",
            2018,
            "5th",
            "Technology",
            "English",
            592,
            6,
            new BigDecimal("49.99"),
            "Comprehensive guide to Spring Framework",
            "https://images.example.com/spring-action.jpg",
            "Technology Section, Shelf T-08"
        );
        
        // Save all books
        List<Book> books = Arrays.asList(book1, book2, book3, book4, book5);
        bookRepository.saveAll(books);
        
        System.out.println("✅ " + books.size() + " sample books created");
        books.forEach(book -> 
            System.out.println("   • " + book.getTitle() + " by " + book.getAuthors().get(0)));
    }
    
    private Book createBook(String isbn, String title, List<String> authors, String publisher,
                           Integer year, String edition, String genre, String language,
                           Integer pages, Integer copies, BigDecimal price,
                           String description, String imageUrl, String location) {
        
        Book book = new Book();
        book.setIsbn(isbn);
        book.setTitle(title);
        book.setAuthors(authors);
        book.setPublisher(publisher);
        book.setPublicationYear(year);
        book.setEdition(edition);
        book.setGenre(genre);
        book.setLanguage(language);
        book.setPages(pages);
        book.setTotalCopies(copies);
        book.setAvailableCopies(copies);
        book.setStatus(Book.BookStatus.AVAILABLE);
        book.setPrice(price);
        book.setDescription(description);
        book.setImageUrl(imageUrl);
        book.setLocation(location);
        book.setDateAdded(LocalDate.now());
        book.setCreatedAt(LocalDateTime.now());
        book.setUpdatedAt(LocalDateTime.now());
        
        // Generate simple keywords
        if (title != null && authors != null && !authors.isEmpty()) {
            String[] titleWords = title.split(" ");
            String firstAuthor = authors.get(0);
            String[] authorWords = firstAuthor.split(" ");
            
            book.setKeywords(Arrays.asList(
                title.toLowerCase(),
                genre.toLowerCase(),
                authorWords[0].toLowerCase()
            ));
        }
        
        return book;
    }
    
    private void initializeMembers() {
        System.out.println("\n👥 Initializing sample members...");
        
        // Member 1
        Member member1 = new Member();
        member1.setMemberId("LIB-2024-001");
        member1.setFirstName("John");
        member1.setLastName("Doe");
        member1.setEmail("john.doe@example.com");
        member1.setPhone("+1234567890");
        member1.setDateOfBirth(LocalDate.of(1990, 5, 15));
        member1.setMemberType(Member.MemberType.STANDARD);
        member1.setMembershipStart(LocalDate.now());
        member1.setMembershipEnd(LocalDate.now().plusYears(1));
        member1.setMaxBooksAllowed(5);
        member1.setIsActive(true);
        member1.setTotalFines(0.0);
        member1.setPaidFines(0.0);
        
        Member.Address address1 = new Member.Address();
        address1.setStreet("123 Main Street");
        address1.setCity("New York");
        address1.setState("NY");
        address1.setZipCode("10001");
        address1.setCountry("USA");
        member1.setAddress(address1);
        
        member1.setCreatedAt(LocalDateTime.now());
        member1.setUpdatedAt(LocalDateTime.now());
        
        // Member 2 (Student)
        Member member2 = new Member();
        member2.setMemberId("LIB-2024-002");
        member2.setFirstName("Jane");
        member2.setLastName("Smith");
        member2.setEmail("jane.smith@example.com");
        member2.setPhone("+0987654321");
        member2.setDateOfBirth(LocalDate.of(1995, 8, 22));
        member2.setMemberType(Member.MemberType.STUDENT);
        member2.setMembershipStart(LocalDate.now());
        member2.setMembershipEnd(LocalDate.now().plusYears(1));
        member2.setMaxBooksAllowed(10);
        member2.setIsActive(true);
        member2.setTotalFines(0.0);
        member2.setPaidFines(0.0);
        
        Member.Address address2 = new Member.Address();
        address2.setStreet("456 Oak Avenue");
        address2.setCity("Los Angeles");
        address2.setState("CA");
        address2.setZipCode("90001");
        address2.setCountry("USA");
        member2.setAddress(address2);
        
        member2.setCreatedAt(LocalDateTime.now());
        member2.setUpdatedAt(LocalDateTime.now());
        
        // Save all members
        List<Member> members = Arrays.asList(member1, member2);
        memberRepository.saveAll(members);
        
        System.out.println("✅ " + members.size() + " sample members created");
        members.forEach(member -> 
            System.out.println("   • " + member.getFirstName() + " " + member.getLastName() + 
                             " (" + member.getMemberType() + ")"));
    }
    
    private void initializeSettings() {
        System.out.println("\n⚙️  Initializing library settings...");
        
        LibrarySettings settings = new LibrarySettings();
        settings.setLibraryName("Central Public Library");
        settings.setLibraryAddress("123 Library Street, Knowledge City, KC 12345");
        settings.setLibraryPhone("+1 (555) 123-4567");
        settings.setLibraryEmail("info@library.com");
        settings.setLibraryWebsite("https://library.example.com");
        
        // Opening hours
        settings.setOpeningHours(java.util.Map.of(
            "Monday", "9:00 AM - 6:00 PM",
            "Tuesday", "9:00 AM - 6:00 PM",
            "Wednesday", "9:00 AM - 6:00 PM",
            "Thursday", "9:00 AM - 8:00 PM",
            "Friday", "9:00 AM - 6:00 PM",
            "Saturday", "10:00 AM - 4:00 PM",
            "Sunday", "Closed"
        ));
        
        // Loan settings
        settings.setDefaultLoanDays(14);
        settings.setStudentLoanDays(21);
        settings.setFacultyLoanDays(30);
        settings.setMaxRenewals(2);
        settings.setRenewalDays(7);
        settings.setMaxBooksPerMember(5);
        settings.setReservationExpiryDays(3);
        settings.setMaxReservationsPerMember(3);
        
        // Fine settings
        settings.setOverdueFinePerDay(0.50);
        settings.setMaxOverdueFine(50.00);
        settings.setDamageFineMinor(10.00);
        settings.setDamageFineMajorPercentage(50.0);
        settings.setLostBookMultiplier(2.0);
        settings.setGracePeriodDays(3);
        
        // Membership settings
        settings.setStandardMembershipFee(50.00);
        settings.setPremiumMembershipFee(100.00);
        settings.setStudentMembershipFee(25.00);
        settings.setFacultyMembershipFee(0.00);
        settings.setMembershipDurationMonths(12);
        settings.setRenewalReminderDays(30);
        
        // Notification settings
        settings.setSendDueReminders(true);
        settings.setDaysBeforeDueForReminder(2);
        settings.setSendOverdueAlerts(true);
        settings.setOverdueAlertFrequencyDays(7);
        settings.setEmailFromAddress("noreply@library.com");
        settings.setEmailFromName("Library Management System");
        
        settings.setIsMaintenanceMode(false);
        settings.setMaintenanceMessage("");
        settings.setUpdatedBy("SYSTEM");
        settings.setUpdatedAt(java.time.LocalDateTime.now());
        
        settingsRepository.save(settings);
        
        System.out.println("✅ Library settings created");
        System.out.println("   • Library: " + settings.getLibraryName());
        System.out.println("   • Address: " + settings.getLibraryAddress());
        System.out.println("   • Loan Days: " + settings.getDefaultLoanDays() + " days");
        System.out.println("   • Fine Rate: $" + settings.getOverdueFinePerDay() + "/day");
    }
    
    private void printSummary() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("✅ DATA INITIALIZATION COMPLETE");
        System.out.println("=".repeat(50));
        System.out.println("📊 Summary:");
        System.out.println("   📚 Books: " + bookRepository.count());
        System.out.println("   👥 Members: " + memberRepository.count());
        System.out.println("   ⚙️  Settings: " + settingsRepository.count());
        System.out.println("\n🚀 Application is ready to use!");
        System.out.println("🌐 API will be available at: http://localhost:8080");
        System.out.println("=".repeat(50) + "\n");
    }
}