package com.laker.api.service;

import com.laker.api.dto.PagedResponse;
import com.laker.api.dto.PaginationRequest;
import com.laker.api.dto.UserSearch;
import com.laker.api.dto.UserSearchRequest;
import com.laker.api.dto.UserSummary;
import com.laker.api.entity.User;
import com.laker.api.repository.UserRepository;
import com.laker.api.util.Ids;
import com.laker.api.util.SearchSpecifications;
import com.laker.api.util.SortMapper;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public PagedResponse<UserSummary> searchUsers(UserSearchRequest request) {
        PaginationRequest pagination = request.getPagination();
        Sort.Direction direction = Sort.Direction.fromString(request.getSort().getSortDir());
        String sortBy = SortMapper.toEntityProperty(request.getSort().getSortBy());
        PageRequest pageRequest = PageRequest.of(pagination.getPage() - 1, pagination.getPageSize(), direction, sortBy);

        Page<User> page = userRepository.findAll(buildSpecification(request.getSearchRequest()), pageRequest);
        List<UserSummary> data = page.getContent().stream()
                .map(this::toSummary)
                .toList();

        return PagedResponse.fromPage(page, data);
    }

    private Specification<User> buildSpecification(UserSearch search) {
        Specification<User> specification = Specification.where(null);
        if (search != null && search.getUserId() != null && !search.getUserId().isBlank()) {
            Long userId = Ids.parseLong(search.getUserId()).orElse(-1L);
            specification = specification.and(SearchSpecifications.equalsIfPresent("id", userId));
        }
        return specification;
    }

    private UserSummary toSummary(User user) {
        return new UserSummary(
                String.valueOf(user.getId()),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getStatus()
        );
    }
}
