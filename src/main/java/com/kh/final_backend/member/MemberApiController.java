package com.kh.final_backend.member;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/member")
public class MemberApiController {

    private final MemberService memberService;

    @PostMapping("join")
    public ResponseEntity<Integer> join(@RequestBody MemberDto dto) {
         int result = memberService.join(dto);

         if(result == 1) {
             return ResponseEntity.ok().body(1);
         } else {
             return ResponseEntity.badRequest().body(0);
         }
    }

    @PostMapping("logout")
    public ResponseEntity<String> logout(HttpServletResponse response) {

        String result = memberService.logout(response);

        return ResponseEntity.ok().body(result);
    }

    @GetMapping("test")
    public ResponseEntity<String> test() {

        return ResponseEntity.ok().body("성공이에요");
    }

    //시간연장 요청에 대한 처리 메서드
    @GetMapping("refresh")
    public ResponseEntity<String> refresh(HttpServletRequest request, HttpServletResponse response) {

         String result = memberService.reset(request, response);

         return ResponseEntity.ok().body(result);
    }
    
    //멤버 모두 조회 요청
    @GetMapping("memberList")
    public ResponseEntity<List<MemberDto>> memberList() {
        
        List<MemberDto> memberDtoList = memberService.memberList();
        return ResponseEntity.ok().body(memberDtoList);
    }









//    @PostMapping("login")
//    public ResponseEntity<MemberEntity> login(@RequestBody MemberDto dto) {
//        MemberEntity entity = memberService.login(dto);
//
//        if(entity == null) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(entity);
//        } else {
//            return ResponseEntity.ok().body(entity);
//        }
//    }
}
