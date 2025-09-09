package com.kh.final_backend.member;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<MemberEntity, Long> {

    MemberEntity findByUserIdAndDelYn(String userId, String delYn);
}
