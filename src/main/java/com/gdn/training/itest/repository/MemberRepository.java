package com.gdn.training.itest.repository;

import com.gdn.training.itest.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, String> {
}
