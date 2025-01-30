package com.swifta.core.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.sql.Timestamp;

@Entity
@Table(name = "customer_merchants")
public class CustomerMerchant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "customer_id")
    private Customer customer;
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "merchant_id")
    private Merchant merchant;
    private Boolean active = true;
    private Boolean daasActive = false;
    private String billingTier;
    private String lastProductPurchased;
    private Timestamp lastTransactionDate;
    private Timestamp lastDueDate;
    @CreationTimestamp
    @Column(name = "created_at")
    private Timestamp createdAt;
    @UpdateTimestamp
    @Column(name = "updated_at")
    private Timestamp updatedAt;
    @Column(name = "client_customer_id")
    private String customerNo;

    public CustomerMerchant() {
    }

    public CustomerMerchant(Customer customer, Merchant merchant) {
        this(customer, merchant, true);
    }

    public CustomerMerchant(Customer customer, Merchant merchant, boolean active) {
        this.customer = customer;
        this.merchant = merchant;
        this.active = active;
    }

    public CustomerMerchant(Customer customer, Merchant merchant, boolean active, String customerNo) {
        this.customer = customer;
        this.merchant = merchant;
        this.active = active;
        this.customerNo = customerNo;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Merchant getMerchant() {
        return merchant;
    }

    public void setMerchant(Merchant merchant) {
        this.merchant = merchant;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public Timestamp getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Timestamp updatedAt) {
        this.updatedAt = updatedAt;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public Boolean getActive() {
        return active;
    }

    public void setDaasActive(boolean daasActive) {
        this.daasActive = daasActive;
    }

    public boolean isDaasActive() {
        return daasActive;
    }

    public String getBillingTier() {
        return billingTier;
    }

    public void setBillingTier(String billingTier) {
        this.billingTier = billingTier;
    }

    public String getLastProductPurchased() {
        return lastProductPurchased;
    }

    public void setLastProductPurchased(String lastProductPurchased) {
        this.lastProductPurchased = lastProductPurchased;
    }

    public Timestamp getLastTransactionDate() {
        return lastTransactionDate;
    }

    public void setLastTransactionDate(Timestamp lastTransactionDate) {
        this.lastTransactionDate = lastTransactionDate;
    }

    public Timestamp getLastDueDate() {
        return lastDueDate;
    }

    public void setLastDueDate(Timestamp lastDueDate) {
        this.lastDueDate = lastDueDate;
    }

    public String getCustomerNo() {
        return customerNo;
    }

    public void setCustomerNo(String customerNo) {
        this.customerNo = customerNo;
    }

    @JsonIgnore
    public void setDetails(boolean daasActive, String billingTier,
                                           String productName, Timestamp transactionDate,
                                           Timestamp dueDate) {
        this.daasActive = daasActive;
        this.billingTier = billingTier;
        this.lastProductPurchased = productName;
        this.lastTransactionDate = transactionDate;
        if (dueDate != null) {
            this.lastDueDate = dueDate;
        }
    }
}
