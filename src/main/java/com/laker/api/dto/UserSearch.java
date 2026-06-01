package com.laker.api.dto;

import com.fasterxml.jackson.annotation.JsonAlias;

public class UserSearch {

    @JsonAlias({"user_id", "userId"})
    private String userId;

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
