package com.gdn.training.itest.controller;

import com.gdn.training.itest.entity.Member;
import com.gdn.training.itest.service.MemberService;
import com.gdn.training.itest.web.model.request.UpdateMemberNameRequest;
import com.gdn.training.itest.web.model.response.GetMemberResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class MemberController {

  private MemberService memberService;

  @GetMapping(value = "/member/{id}",
      produces = MediaType.APPLICATION_JSON_VALUE)
  public GetMemberResponse getMemberById(@PathVariable("id") String id) {
    return memberService.getMember(id);
  }

  @PutMapping(value = "/member/{id}/_update",
    produces = MediaType.APPLICATION_JSON_VALUE,
    consumes = MediaType.APPLICATION_JSON_VALUE)
  public GetMemberResponse updateMemberNamd(@PathVariable("id") String id, @RequestBody UpdateMemberNameRequest updateMemberNameRequest) {
    return memberService.updateMemberName(id, updateMemberNameRequest.getName());
  }
}
