package com.laker.api.controller;

import com.laker.api.dto.MemberSearchRequest;
import com.laker.api.dto.MemberSummary;
import com.laker.api.dto.PagedResponse;
import com.laker.api.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/members")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @PostMapping("/search")
    public PagedResponse<MemberSummary> searchMembers(@Valid @RequestBody MemberSearchRequest request) {
        return memberService.searchMembers(request);
    }
}
