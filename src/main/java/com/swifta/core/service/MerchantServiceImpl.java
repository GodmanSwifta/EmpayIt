package com.swifta.core.service;

import com.swifta.core.dto.MerchantDto;
import com.swifta.core.errors.ResourceNotFoundException;
import com.swifta.core.models.Merchant;
import com.swifta.core.repository.MerchantRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.nio.file.ReadOnlyFileSystemException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
@RequiredArgsConstructor
@Service
public class MerchantServiceImpl implements MerchantService{

    private final MerchantRepository merchantRepository;
    @Override
    public MerchantDto save(MerchantDto merchantDto) {
        Merchant merchant = merchantRepository.save(MerchantDto.toMerchant(merchantDto));
        return new MerchantDto(merchant);
    }

    @Override
    public MerchantDto findById(long id) {
        Merchant merchant = merchantRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Merchant", "id", id));
        return new MerchantDto(merchant);
    }

    @Override
    public List<MerchantDto> findAll() {
        List<Merchant> merchantList = merchantRepository.findAll();
        List<MerchantDto> merchantDtoList = new ArrayList<>();
        merchantList.stream().forEach(x -> {
            merchantDtoList.add(new MerchantDto(x));
        });
        return merchantDtoList;
    }

    @Override
    public MerchantDto findByMerchantId(String merchantId) {
        Merchant merchant = merchantRepository.findByMerchantId(merchantId).orElseThrow(() -> new ResourceNotFoundException("Merchant", "merchantId", merchantId));
        return new MerchantDto(merchant);
    }

    @Override
    public MerchantDto update(String merchantId, MerchantDto merchantDto) {
        MerchantDto merchantDtoExist = findByMerchantId(merchantId);
        merchantDto.setId(merchantDtoExist.getId());
        return save(merchantDto);

    }
}
