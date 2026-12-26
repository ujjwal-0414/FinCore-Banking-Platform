package com.ujjwal.payment_service.service.impl;

import com.ujjwal.payment_service.dto.request.MerchantCreateRequest;
import com.ujjwal.payment_service.dto.request.MerchantUpdateRequest;
import com.ujjwal.payment_service.dto.response.MerchantResponse;
import com.ujjwal.payment_service.entity.Merchant;
import com.ujjwal.payment_service.enums.MerchantStatus;
import com.ujjwal.payment_service.exception.MerchantConflictException;
import com.ujjwal.payment_service.exception.MerchantNotFoundException;
import com.ujjwal.payment_service.mapper.MerchantMapper;
import com.ujjwal.payment_service.repository.MerchantRepository;
import com.ujjwal.payment_service.service.MerchantService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MerchantServiceImpl implements MerchantService {

    private final MerchantRepository merchantRepository;
    private final MerchantMapper merchantMapper;

    @Override
    @Transactional
    public MerchantResponse createMerchant(MerchantCreateRequest request){

        if (merchantRepository.existsByMerchantCode(request.getMerchantCode())) {
            throw new MerchantConflictException("Merchant already exists with code: " + request.getMerchantCode());
        }

        Merchant merchant = merchantMapper.toEntity(request);

        Merchant savedMerchant = merchantRepository.save(merchant);

        return merchantMapper.toResponse(savedMerchant);

    }

    @Override
    @Transactional
    public MerchantResponse updateMerchant(Long id, MerchantUpdateRequest request){

        Merchant merchant = merchantRepository.findById(id)
                .orElseThrow(() -> new MerchantNotFoundException("Merchant not found with id: " + id));

        merchant.setMerchantName(request.getMerchantName());
        merchant.setCategory(request.getCategory());
        merchant.setEmail(request.getEmail());
        merchant.setPhoneNumber(request.getPhoneNumber());

        Merchant updatedMerchant = merchantRepository.save(merchant);

        return merchantMapper.toResponse(updatedMerchant);

    }

    // Retrieve merchant by database ID
    @Override
    @Transactional(readOnly = true)
    public MerchantResponse getMerchantById(Long id){

        Merchant merchant = merchantRepository.findById(id)
                .orElseThrow(() -> new MerchantNotFoundException("Merchant not found with id: " + id));

        return merchantMapper.toResponse(merchant);

    }

    // Retrieve merchant by public merchant code
    @Override
    @Transactional(readOnly = true)
    public MerchantResponse getMerchantByCode(String merchantCode){

        Merchant merchant = merchantRepository.findByMerchantCode(merchantCode)
                .orElseThrow(() -> new MerchantNotFoundException("Merchant not found with code: " + merchantCode));

        return merchantMapper.toResponse(merchant);

    }

    @Override
    @Transactional(readOnly = true)
    public List<MerchantResponse> getAllMerchants(){

        return merchantRepository.findAll()
                .stream()
                .map(merchantMapper::toResponse)
                .toList();

    }

    @Override
    @Transactional(readOnly = true)
    public List<MerchantResponse> getMerchantsByStatus(MerchantStatus status){

        return merchantRepository.findAllByStatus(status)
                .stream()
                .map(merchantMapper::toResponse)
                .toList();

    }

}
