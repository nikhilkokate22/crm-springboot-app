package com.mini_crm.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "leads")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Lead {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;

    private String name;
    private String email;
    private String status; // "New", "Contacted", "Converted"

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @jakarta.persistence.Column(name = "created_at", updatable = false)
    private java.time.Instant createdAt;

    @jakarta.persistence.Column(name = "updated_at")
    private java.time.Instant updatedAt;

    @jakarta.persistence.PrePersist
    protected void onCreate() {
        createdAt = java.time.Instant.now();
        updatedAt = createdAt;
    }

    @jakarta.persistence.PreUpdate
    protected void onUpdate() {
        updatedAt = java.time.Instant.now();
    }
}
