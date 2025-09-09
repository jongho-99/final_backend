package com.kh.final_backend.member;

import com.kh.final_backend.department.DepartmentEntity;
import com.kh.final_backend.department.DepartmentRepository;
import com.kh.final_backend.role.RoleEntity;
import com.kh.final_backend.role.RoleRepository;
import com.kh.final_backend.security.MyJwtUtil;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;
    private final DepartmentRepository departmentRepository;
    private final RoleRepository roleRepository;

    private final MyJwtUtil myJwtUtil;


//    @Override
//    public UserDetails loadUserByUsername(String name) throws UsernameNotFoundException {
//
//        //1. repo에 가서 Entity 추출해오는넘
//        MemberEntity res_entity = memberRepository.findByUserIdAndDelYn(name, "N");
//
//        //예외처리
//        if(res_entity == null) throw new UsernameNotFoundException("User not found: " + name);
//
//        MemberDto dto = MemberDto.from(res_entity);
//
//        //2. 추출된 새끼로 MyUserDetails 객체 생성 후 반환
//        return new MyUserDetails(dto);
//    }

    public int join(MemberDto dto) {
        try{
            DepartmentEntity dEntity = departmentRepository.findById(dto.getDepartmentNo()).get();
            RoleEntity rEntity = roleRepository.findById(dto.getRoleNo()).get();

            // 영속성 컨텍스트에 등록되기 직전 dto로 받아온 회원가입 정보에 대해서
            // entity로의 변환과정에 사용되는 from() 메서드 내에서
            // BCrypt를 통해서 비밀번호 암호화를 거치고 DB에 저장
            MemberEntity entity = MemberEntity.from(dto, dEntity, rEntity);

            System.out.println("entity = " + entity);
            memberRepository.save(entity);

        } catch (Exception e) {
            throw new IllegalStateException(e);
        }

        return 1;

    }

    public String reset(HttpServletRequest request, HttpServletResponse response) {

        String oldToken = Arrays.stream(request.getCookies())
                .filter(c -> c.getName().equals("accessToken"))
                .findFirst()
                .map(Cookie::getValue)
                .orElse(null);

        if(oldToken == null || myJwtUtil.isExpired(oldToken)) {
            throw new RuntimeException("토큰 없던지 만료댔음 ㅋㅋ");
        }

        String userId = myJwtUtil.getUserId(oldToken);
        String userNick = myJwtUtil.getUserNick(oldToken);
        String userRole = myJwtUtil.getUserRole(oldToken);

        String newToken = myJwtUtil.createJwt(userId, userNick, userRole);

        Cookie cookie = new Cookie("accessToken", newToken);
        cookie.setHttpOnly(true);
        cookie.setPath("/");
        response.addCookie(cookie);

        return "토큰 갱신 완료 ㅋㅋ";
    }


    public List<MemberDto> memberList() {

        List<MemberEntity> memberEntityList =  memberRepository.findAll();
        return memberEntityList.stream().map(MemberDto::from).toList();
    }

    public String logout(HttpServletResponse response) {

        Cookie cookie = new Cookie("accessToken", null);
        cookie.setHttpOnly(true);
        cookie.setSecure(false);
        cookie.setPath("/");
        cookie.setMaxAge(0); //만료즉시삭제

        response.addCookie(cookie);

        return "로그아웃 잘댔어여 !!!";
    }
}
