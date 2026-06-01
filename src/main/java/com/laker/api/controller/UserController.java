package com.laker.api.controller;

import com.laker.api.dto.PagedResponse;
import com.laker.api.dto.UserSearchRequest;
import com.laker.api.dto.UserSummary;
import com.laker.api.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/search")
    public PagedResponse<UserSummary> searchUsers(@Valid @RequestBody UserSearchRequest request) {
        return userService.searchUsers(request);
    }
}
