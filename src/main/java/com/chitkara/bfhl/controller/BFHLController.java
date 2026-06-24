package com.chitkara.bfhl.controller;

import com.chitkara.bfhl.dto.BFHLRequest;
import com.chitkara.bfhl.dto.BFHLResponse;
import com.chitkara.bfhl.service.BFHLService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bfhl")
@RequiredArgsConstructor
public class BFHLController {

    private final BFHLService bfhlService;

    @PostMapping
    public ResponseEntity<BFHLResponse> processData(
            @RequestBody BFHLRequest request
    ) {

        return ResponseEntity.ok(
                bfhlService.processData(request)
        );
    }
}