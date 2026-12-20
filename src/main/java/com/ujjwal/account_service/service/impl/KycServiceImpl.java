package com.ujjwal.account_service.service.impl;

import com.ujjwal.account_service.dto.request.KycCreateRequest;
import com.ujjwal.account_service.dto.request.KycReviewRequest;
import com.ujjwal.account_service.dto.response.KycVerificationResponse;
import com.ujjwal.account_service.entity.Customer;
import com.ujjwal.account_service.entity.KycVerification;
import com.ujjwal.account_service.enums.KycStatus;
import com.ujjwal.account_service.exception.CustomerNotFoundException;
import com.ujjwal.account_service.exception.InvalidKycReviewException;
import com.ujjwal.account_service.exception.KycVerificationNotFoundException;
import com.ujjwal.account_service.mapper.KycVerificationMapper;
import com.ujjwal.account_service.repository.CustomerRepository;
import com.ujjwal.account_service.repository.KycVerificationRepository;
import com.ujjwal.account_service.service.KycService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class KycServiceImpl implements KycService {

    private final CustomerRepository customerRepository;
    private final KycVerificationRepository kycVerificationRepository;
    private final KycVerificationMapper kycVerificationMapper;

    @Override
    @Transactional
    public KycVerificationResponse createKyc(Long customerId, KycCreateRequest request){

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new CustomerNotFoundException(customerId));

        KycVerification kycVerification = new KycVerification();
        kycVerification.setCustomer(customer);
        kycVerification.setDocumentType(request.getDocumentType());
        kycVerification.setStatus(KycStatus.PENDING);
        kycVerification.setReviewedAt(null);
        kycVerification.setRejectionReason(null);

        KycVerification savedVerification = kycVerificationRepository.save(kycVerification);
        return kycVerificationMapper.toResponse(savedVerification);
    }

    @Override
    @Transactional(readOnly = true)
    public List<KycVerificationResponse> getKycRecordsByCustomerId(Long customerId){
        if(!customerRepository.existsById(customerId)){
            throw new CustomerNotFoundException(customerId);
        }
        return kycVerificationRepository.findAllByCustomer_Id(customerId)
                .stream()
                .map(kycVerificationMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public KycVerificationResponse getKycById(Long customerId, Long kycId){

        KycVerification verification = findKycVerification(customerId,kycId);
        return kycVerificationMapper.toResponse(verification);

    }

    @Override
    @Transactional
    public KycVerificationResponse reviewKyc(Long customerId, Long kycId, KycReviewRequest request){

        KycVerification verification = findKycVerification(customerId,kycId);

        if(verification.getStatus() != KycStatus.PENDING){
            throw new InvalidKycReviewException(
                    "Only pending KYC records can be reviewed");
        }

        KycStatus requestedStatus = request.getStatus();

        if (requestedStatus == null) {
            throw new InvalidKycReviewException(
                    "Review status is required");
        }

        if (requestedStatus == KycStatus.PENDING) {
            throw new InvalidKycReviewException(
                    "A review decision must be VERIFIED or REJECTED");
        }

        if (requestedStatus == KycStatus.REJECTED
                && (request.getRejectionReason() == null
                || request.getRejectionReason().isBlank())) {
            throw new InvalidKycReviewException(
                    "A rejection reason is required when rejecting KYC");
        }

        verification.setStatus(requestedStatus);
        verification.setReviewedAt(LocalDateTime.now());

        if (requestedStatus == KycStatus.VERIFIED) {
            verification.setRejectionReason(null);
        } else {
            verification.setRejectionReason(
                    request.getRejectionReason().trim());
        }

        KycVerification savedVerification =
                kycVerificationRepository.save(verification);

        return kycVerificationMapper.toResponse(savedVerification);

    }

    private KycVerification findKycVerification(
            Long customerId,
            Long kycId) {

        if (!customerRepository.existsById(customerId)) {
            throw new CustomerNotFoundException(customerId);
        }

        return kycVerificationRepository
                .findByIdAndCustomer_Id(kycId, customerId)
                .orElseThrow(() -> new KycVerificationNotFoundException(kycId, customerId));
    }

}