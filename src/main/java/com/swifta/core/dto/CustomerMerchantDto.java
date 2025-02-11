package com.swifta.core.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.swifta.core.models.Customer;
import com.swifta.core.models.CustomerMerchant;
import com.swifta.core.models.Merchant;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.sql.Timestamp;

public class CustomerMerchantDto {

    private long id;

    private CustomerDto customer;
    private MerchantDto merchant;
    private Boolean active = true;
    private Boolean daasActive = false;
    private String billingTier;
    private String lastProductPurchased;
    private Timestamp lastTransactionDate;
    private Timestamp lastDueDate;

    private Timestamp createdAt;

    private Timestamp updatedAt;

    private String customerNo;

    public CustomerMerchantDto() {
    }

    public CustomerMerchantDto(CustomerDto customer, MerchantDto merchant) {
        this(customer, merchant, true);
    }

    public CustomerMerchantDto(CustomerDto customer, MerchantDto merchant, boolean active) {
        this.customer = customer;
        this.merchant = merchant;
        this.active = active;
    }

    public CustomerMerchantDto(CustomerDto customer, MerchantDto merchant, boolean active, String customerNo) {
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

    public CustomerDto getCustomer() {
        return customer;
    }

    public void setCustomer(CustomerDto customer) {
        this.customer = customer;
    }

    public MerchantDto getMerchant() {
        return merchant;
    }

    public void setMerchant(MerchantDto merchant) {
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

    public static CustomerMerchant toCustomerMerchant(CustomerMerchantDto customerMerchantDto) {
        CustomerMerchant customerMerchant = new CustomerMerchant();
        customerMerchant.setCustomer(new CustomerDto().toCustomer(customerMerchantDto.getCustomer()));
        customerMerchant.setMerchant(MerchantDto.toMerchant(customerMerchantDto.getMerchant()));
        return customerMerchant;
    }
}
