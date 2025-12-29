package com.mohan.sbmongo.dto;


import java.time.LocalDate;
import java.util.List;

import com.mohan.sbmongo.model.Loan;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoanDTO {
    private String id;
    private String loanNumber;
    private String bookId;
    private String bookIsbn;
    private String bookTitle;
    private String memberId;
    private String memberName;
    private LocalDate loanDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private LocalDate actualReturnDate;
    private Loan.LoanStatus status;
    private Integer renewalCount;
    private Double fineAmount;
    private Boolean finePaid;
    private LocalDate finePaymentDate;
    private String remarks;
    private String issuedBy;
    private String receivedBy;
    
    @Data
    public static class LoanCreateRequest {
        @NotBlank(message = "Book ID is required")
        private String bookId;
        
        @NotBlank(message = "Member ID is required")
        private String memberId;
        
        @NotBlank(message = "Issued by is required")
        private String issuedBy; // Librarian ID
    }
    
    @Data
    public static class LoanReturnRequest {
        @NotBlank(message = "Loan ID is required")
        private String loanId;
        
        @NotBlank(message = "Received by is required")
        private String receivedBy; // Librarian ID
        
        private String condition = "Good";
        private String remarks;
    }
    
    @Data
    public static class LoanRenewRequest {
        @NotBlank(message = "Loan ID is required")
        private String loanId;
    }
    
    @Data
    public static class LoanSearchRequest {
        private String memberId;
        private String bookId;
        private String status;
        private LocalDate fromDate;
        private LocalDate toDate;
        private Boolean overdueOnly = false;
        private Integer page = 0;
        private Integer size = 10;
    }
    
    @Data
    public static class LoanWithDetails {
        private LoanDTO loan;
        private BookDTO book;
        private MemberDTO member;
        private List<FineDTO> fines;
    }
}
