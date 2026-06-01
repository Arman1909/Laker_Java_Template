package com.laker.api.service;

import com.laker.api.dto.MemberSearch;
import com.laker.api.dto.MemberSearchRequest;
import com.laker.api.dto.MemberSummary;
import com.laker.api.dto.PagedResponse;
import com.laker.api.dto.PaginationRequest;
import com.laker.api.entity.Member;
import com.laker.api.repository.MemberRepository;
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
public class MemberService {

    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public PagedResponse<MemberSummary> searchMembers(MemberSearchRequest request) {
        PaginationRequest pagination = request.getPagination();
        Sort.Direction direction = Sort.Direction.fromString(request.getSort().getSortDir());
        String sortBy = SortMapper.toEntityProperty(request.getSort().getSortBy());
        PageRequest pageRequest = PageRequest.of(pagination.getPage() - 1, pagination.getPageSize(), direction, sortBy);

        Page<Member> page = memberRepository.findAll(buildSpecification(request.getSearchRequest()), pageRequest);
        List<MemberSummary> data = page.getContent().stream()
                .map(this::toSummary)
                .toList();

        return PagedResponse.fromPage(page, data);
    }

    private Specification<Member> buildSpecification(MemberSearch search) {
        Specification<Member> specification = Specification.where(SearchSpecifications.isFalse("deleted"));
        if (search != null && search.getMemberId() != null && !search.getMemberId().isBlank()) {
            Long memberId = Ids.parseLong(search.getMemberId()).orElse(-1L);
            specification = specification.and(SearchSpecifications.equalsIfPresent("id", memberId));
        }
        return specification;
    }

    private MemberSummary toSummary(Member member) {
        return new MemberSummary(
                String.valueOf(member.getId()),
                member.getFirstName(),
                member.getLastName(),
                member.getStatus()
        );
    }
}
