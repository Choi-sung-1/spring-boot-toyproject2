package com.project.toyProject2.util;

import com.project.toyProject2.domain.vo.MemberVO;
import com.project.toyProject2.service.member.MemberService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class LoginUtils {

    private final MemberService memberService;

    public Optional<MemberVO> getLoginMember(HttpSession session) {
        SecurityContext context = (SecurityContext) session.getAttribute("SPRING_SECURITY_CONTEXT");
        if (context == null) return Optional.empty();
        return memberService.findMember(context.getAuthentication().getName());
    }
}
