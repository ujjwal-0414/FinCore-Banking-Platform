package com.ujjwal.account_service.dto.request;

import com.ujjwal.account_service.enums.DocumentType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class KycCreateRequest {

    @NotNull(message = "Document type is required")
    private DocumentType documentType;

}
