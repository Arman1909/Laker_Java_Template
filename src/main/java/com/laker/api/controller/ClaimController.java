package com.laker.api.controller;

import com.laker.api.dto.ClaimSearchRequest;
import com.laker.api.dto.ClaimSummary;
import com.laker.api.dto.PagedResponse;
import com.laker.api.service.ClaimService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/claims")
public class ClaimController {

    private final ClaimService claimService;

    public ClaimController(ClaimService claimService) {
        this.claimService = claimService;
    }

    @PostMapping("/search")
    public PagedResponse<ClaimSummary> searchClaims(@Valid @RequestBody ClaimSearchRequest request) {
        return claimService.searchClaims(request);
    }
}
