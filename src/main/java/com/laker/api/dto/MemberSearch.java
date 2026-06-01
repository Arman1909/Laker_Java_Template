package com.laker.api.dto;

import com.fasterxml.jackson.annotation.JsonAlias;

public class MemberSearch {

    @JsonAlias({"member_id", "memberId"})
    private String memberId;

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }
}
