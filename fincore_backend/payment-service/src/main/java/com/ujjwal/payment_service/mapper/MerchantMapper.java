package com.ujjwal.payment_service.mapper;

import com.ujjwal.payment_service.dto.request.MerchantCreateRequest;
import com.ujjwal.payment_service.dto.response.MerchantResponse;
import com.ujjwal.payment_service.entity.Merchant;
import org.springframework.stereotype.Component;

@Component
public class MerchantMapper {

    public Merchant toEntity(MerchantCreateRequest request){

        Merchant merchant = new Merchant();

        merchant.setMerchantCode(request.getMerchantCode());
        merchant.setMerchantName(request.getMerchantName());
        merchant.setCategory(request.getCategory());
        merchant.setEmail(request.getEmail());
        merchant.setPhoneNumber(request.getPhoneNumber());

        return merchant;

    }

    public MerchantResponse toResponse(Merchant merchant){

        MerchantResponse response = new MerchantResponse();

        response.setId(merchant.getId());
        response.setMerchantCode(merchant.getMerchantCode());
        response.setMerchantName(merchant.getMerchantName());
        response.setCategory(merchant.getCategory());
        response.setEmail(merchant.getEmail());
        response.setPhoneNumber(merchant.getPhoneNumber());
        response.setStatus(merchant.getStatus());

        return response;

    }

}
