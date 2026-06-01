package com.laker.api.dto;

import com.fasterxml.jackson.annotation.JsonAlias;

public class ClaimSearch {

    @JsonAlias({"rx_number", "rxNumber"})
    private String rxNumber;

    @JsonAlias({"member_id", "memberId"})
    private String memberId;

    private String status;

    public String getRxNumber() {
        return rxNumber;
    }

    public void setRxNumber(String rxNumber) {
        this.rxNumber = rxNumber;
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
