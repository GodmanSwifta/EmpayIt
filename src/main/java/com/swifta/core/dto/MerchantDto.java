package com.swifta.core.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.swifta.core.models.Merchant;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MerchantDto {
    @JsonIgnore
    private long id;
    private String merchantId;
    private String name;
    private String email;
    private boolean active;
    private boolean deleted;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    public MerchantDto(Merchant merchant) {
        this.id = merchant.getId();
        this.merchantId = merchant.getMerchantId();
        this.name = merchant.getName();
        this.createdAt = merchant.getCreatedAt();
        this.updatedAt = merchant.getUpdatedAt();
        this.active = merchant.isActive();
        this.email = merchant.getEmail();
        this.deleted = merchant.isDeleted();
    }

    public static Merchant toMerchant(MerchantDto merchantDto) {
        Merchant merchant = new Merchant();
        merchant.setId(merchantDto.getId());
        merchant.setMerchantId(merchantDto.getMerchantId());
        merchant.setActive(merchantDto.isActive());
        merchant.setEmail(merchantDto.getEmail());
        merchant.setName(merchantDto.getName());
        merchant.setDeleted(merchant.isDeleted());
        merchant.setCreatedAt(merchantDto.getCreatedAt());
        merchant.setUpdatedAt(merchantDto.getUpdatedAt());
        return merchant;
    }

}
