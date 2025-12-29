package com.mohan.sbmongo.model;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import lombok.Data;

@Data
@Document(collection = "librarians")
public class Librarian {
    @Id
    private String id;
    
    @Indexed(unique = true)
    private String employeeId;
    
    private String firstName;
    private String lastName;
    
    @Indexed(unique = true)
    private String email;
    
    private String phone;
    
    @Field("hire_date")
    private LocalDate hireDate;
    
    @Field("position")
    private String position; // Head Librarian, Assistant, etc.
    
    @Field("department")
    private String department;
    
    @Field("is_active")
    private Boolean isActive = true;
    
    @Field("username")
    @Indexed(unique = true)
    private String username;
    
    @Field("password_hash")
    private String passwordHash;
    
    @Field("role")
    private Role role = Role.LIBRARIAN;
    
    @Field("permissions")
    private List<String> permissions;
    
    @Field("created_at")
    private LocalDateTime createdAt;
    
    public enum Role {
        ADMIN, HEAD_LIBRARIAN, LIBRARIAN, ASSISTANT
    }
}