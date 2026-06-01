package com.laker.api.service;

import com.laker.api.dto.ClaimSearch;
import com.laker.api.dto.ClaimSearchRequest;
import com.laker.api.dto.ClaimSummary;
import com.laker.api.dto.PagedResponse;
import com.laker.api.dto.PaginationRequest;
import com.laker.api.entity.Claim;
import com.laker.api.repository.ClaimRepository;
import com.laker.api.util.SearchSpecifications;
import com.laker.api.util.SortMapper;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
public class ClaimService {

    private final ClaimRepository claimRepository;

    public ClaimService(ClaimRepository claimRepository) {
        this.claimRepository = claimRepository;
    }

    public PagedResponse<ClaimSummary> searchClaims(ClaimSearchRequest request) {
        PaginationRequest pagination = request.getPagination();
        Sort.Direction direction = Sort.Direction.fromString(request.getSort().getSortDir());
        String sortBy = SortMapper.toEntityProperty(request.getSort().getSortBy());
        PageRequest pageRequest = PageRequest.of(pagination.getPage() - 1, pagination.getPageSize(), direction, sortBy);

        Page<Claim> page = claimRepository.findAll(buildSpecification(request.getSearchRequest()), pageRequest);
        List<ClaimSummary> data = page.getContent().stream()
                .map(this::toSummary)
                .toList();

        return PagedResponse.fromPage(page, data);
    }

    private Specification<Claim> buildSpecification(ClaimSearch search) {
        Specification<Claim> specification = Specification.where(SearchSpecifications.isFalse("deleted"));
        if (search != null) {
            specification = specification
                    .and(SearchSpecifications.equalsIfPresent("rxNumber", search.getRxNumber()))
                    .and(SearchSpecifications.equalsIfPresent("memberId", search.getMemberId()))
                    .and(SearchSpecifications.equalsIfPresent("status", search.getStatus()));
        }
        return specification;
    }

    private ClaimSummary toSummary(Claim claim) {
        return new ClaimSummary(
                claim.getAuthNum(),
                claim.getRxNumber(),
                claim.getMemberId(),
                claim.getStatus()
        );
    }
}
