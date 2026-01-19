package com.gdn.training.itest.service;

import com.gdn.training.itest.entity.Member;
import com.gdn.training.itest.exception.NotFoundException;
import com.gdn.training.itest.repository.MemberRepository;
import com.gdn.training.itest.web.model.response.GetMemberResponse;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class MemberService {

  @Autowired
  private MemberRepository memberRepository;

  public GetMemberResponse getMember(String id) {
    Member member = memberRepository.findById(id).orElseThrow(() -> new NotFoundException());
    return toWebResponse(member);
  }

  private GetMemberResponse toWebResponse(Member member) {
    return GetMemberResponse.builder()
        .id(member.getId())
        .name(member.getName())
        .build();
  }

  public GetMemberResponse updateMemberName(String id, String name){
    Member member = memberRepository.findById(id)
        .orElseThrow(() -> new NotFoundException());

    member.setName(name);
    memberRepository.save(member);

    return toWebResponse(member);
  }
}
