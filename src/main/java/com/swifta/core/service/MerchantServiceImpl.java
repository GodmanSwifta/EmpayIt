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
import java.util.List;
import java.util.Optional;
@RequiredArgsConstructor
@Service
public class MerchantServiceImpl implements MerchantService{

    private final MerchantRepository merchantRepository;
    @Override
    public Merchant save(Merchant merchant) {
        return merchantRepository.save(merchant);
    }

    @Override
    public Merchant findById(long id) {
        return merchantRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Merchant", "id", id));
    }

    @Override
    public List<Merchant> findAll() {
        return merchantRepository.findAll();
    }

    @Override
    public Merchant findByMerchantId(String merchantId) {
        return merchantRepository.findByMerchantId(merchantId).orElseThrow(() -> new ResourceNotFoundException("Merchant", "merchantId", merchantId));
    }
}
