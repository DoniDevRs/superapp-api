package com.superapp.api.controller;

import com.superapp.api.dto.PixTransferRequest;
import com.superapp.api.dto.PixTransferResponse;
import com.superapp.api.service.PixService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pix")
public class PixController {

    private final PixService pixService;

    public PixController(PixService pixService) {
        this.pixService = pixService;
    }

    @PostMapping("/transfer")
    public ResponseEntity<PixTransferResponse> transfer(@Valid @RequestBody PixTransferRequest request) {
        PixTransferResponse response = pixService.transfer(request);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
