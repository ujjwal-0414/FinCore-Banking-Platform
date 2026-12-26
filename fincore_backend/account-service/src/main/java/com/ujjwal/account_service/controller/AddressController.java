package com.ujjwal.account_service.controller;

import com.ujjwal.account_service.dto.request.AddressCreateRequest;
import com.ujjwal.account_service.dto.request.AddressUpdateRequest;
import com.ujjwal.account_service.dto.response.AddressResponse;
import com.ujjwal.account_service.service.AddressService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/customers/{customerId}/addresses")
@RequiredArgsConstructor
@Validated
public class AddressController {

    private final AddressService addressService;

    @PostMapping
    public ResponseEntity<AddressResponse> createAddress(@PathVariable Long customerId, @Valid @RequestBody AddressCreateRequest request){
        AddressResponse response = addressService.createAddress(customerId, request);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{addressId}")
                .buildAndExpand(response.getId())
                .toUri();

        return ResponseEntity
                .created(location)
                .body(response);

    }

    @GetMapping("/{addressId}")
    public ResponseEntity<AddressResponse> getAddressById(@PathVariable Long customerId, @PathVariable Long addressId){
        AddressResponse response =
                addressService.getAddressById(customerId, addressId);

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<AddressResponse>> getAddressesByCustomerId(@PathVariable Long customerId){
        List<AddressResponse> addresses =
                addressService.getAddressesByCustomerId(customerId);

        return ResponseEntity.ok(addresses);
    }

    @PutMapping("/{addressId}")
    public ResponseEntity<AddressResponse> updateAddress(@PathVariable Long customerId, @PathVariable Long addressId, @Valid @RequestBody AddressUpdateRequest request){
        AddressResponse response =
                addressService.updateAddress(
                        customerId,
                        addressId,
                        request
                );

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{addressId}")
    public ResponseEntity<Void> deleteAddress(@PathVariable Long customerId, @PathVariable Long addressId){
        addressService.deleteAddress(customerId, addressId);

        return ResponseEntity.noContent().build();
    }

}
