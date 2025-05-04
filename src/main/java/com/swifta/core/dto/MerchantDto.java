package com.swifta.core.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.swifta.core.models.Merchant;
import com.swifta.core.request.MerchantRequest;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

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

//    private String role;
    private String phone;

    private String createdAt;

    private String updatedAt;

    public MerchantDto(MerchantRequest merchantRequest) {
        this.email = merchantRequest.getEmail();
        this.name = merchantRequest.getName();
        this.phone = merchantRequest.getPhone();
        this.active = merchantRequest.isActive();
//        this.type = merchantRequest.getType();
    }

    public MerchantDto(Merchant merchant) {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        this.id = merchant.getId();
        this.merchantId = merchant.getMerchantId();
        this.name = merchant.getName();
        this.createdAt = merchant.getCreatedAt().format(dtf);
        this.updatedAt = merchant.getUpdatedAt().format(dtf);;
        this.active = merchant.isActive();
        this.email = merchant.getEmail();
        this.deleted = merchant.isDeleted();
    }

    public static Merchant toMerchant(MerchantDto merchantDto) {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        Merchant merchant = new Merchant();
        merchant.setId(merchantDto.getId());
        merchant.setMerchantId(merchantDto.getMerchantId());
        merchant.setActive(merchantDto.isActive());
        merchant.setEmail(merchantDto.getEmail());
        merchant.setName(merchantDto.getName());
        merchant.setDeleted(merchant.isDeleted());
        merchant.setCreatedAt(merchantDto.getCreatedAt() != null ? LocalDateTime.parse(merchantDto.getCreatedAt(), dtf) : null);
        merchant.setUpdatedAt(merchantDto.getUpdatedAt() != null ? LocalDateTime.parse(merchantDto.getUpdatedAt(), dtf) : null);
        return merchant;
    }

}
