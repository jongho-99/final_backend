package com.kh.final_backend.filter;

import com.kh.final_backend.member.MemberDto;
import com.kh.final_backend.member.MemberEntity;
import com.kh.final_backend.member.MemberRepository;
import com.kh.final_backend.security.MyUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional
@RequiredArgsConstructor
public class MyUserDetailsService implements UserDetailsService {

    private final MemberRepository memberRepository;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        MemberEntity find_entity = memberRepository.findByUserIdAndDelYn(username, "N");

        if(find_entity == null) {
            throw new UsernameNotFoundException("user not found");
        }

        MemberDto dto = MemberDto.from(find_entity);
        return new MyUserDetails(dto);
    }
}