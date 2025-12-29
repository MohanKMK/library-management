package com.mohan.sbmongo.model;


import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Document(collection = "loans")
public class Loan {
    @Id
    private String id;
    
    @Indexed
    private String loanNumber; // L-2024-001
    
    @Field("book_id")
    @Indexed
    private String bookId;
    
    @Field("book_isbn")
    private String bookIsbn;
    
    @Field("book_title")
    private String bookTitle;
    
    @Field("member_id")
    @Indexed
    private String memberId;
    
    @Field("member_name")
    private String memberName;
    
    @Field("loan_date")
    private LocalDate loanDate;
    
    @Field("due_date")
    private LocalDate dueDate;
    
    @Field("return_date")
    private LocalDate returnDate;
    
    @Field("actual_return_date")
    private LocalDate actualReturnDate;
    
    @Field("loan_status")
    private LoanStatus status = LoanStatus.ACTIVE;
    
    @Field("renewal_count")
    private Integer renewalCount = 0;
    
    @Field("fine_amount")
    private Double fineAmount = 0.0;
    
    @Field("fine_paid")
    private Boolean finePaid = false;
    
    @Field("fine_payment_date")
    private LocalDate finePaymentDate;
    
    @Field("remarks")
    private String remarks;
    
    @Field("issued_by")
    private String issuedBy; // Librarian ID
    
    @Field("received_by")
    private String receivedBy; // Librarian ID for return
    
    @Field("created_at")
    private LocalDateTime createdAt;
    
    @Field("updated_at")
    private LocalDateTime updatedAt;
    
    public enum LoanStatus {
        ACTIVE, RETURNED, OVERDUE, LOST, DAMAGED
    }
}
