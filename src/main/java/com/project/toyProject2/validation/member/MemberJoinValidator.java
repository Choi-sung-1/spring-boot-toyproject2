package com.project.toyProject2.validation.member;

import com.project.toyProject2.domain.vo.MemberVO;
import org.springframework.stereotype.Service;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

@Service
public class MemberJoinValidator implements Validator {
    @Override
    public boolean supports(Class<?> clazz) {
        return false;
    }

    @Override
    public void validate(Object target, Errors errors) {
        MemberVO member = (MemberVO) target;
        //memberId: 길이 5~15자, 영문/숫자만 가능
        if (member.getMemberLoginId() == null || member.getMemberLoginId().isBlank()) {
            errors.rejectValue("memberLoginId", "memberVO.memberLoginId.notBlank");
        } else if (member.getMemberLoginId().length() < 5 || member.getMemberLoginId().length() > 15) {
            errors.rejectValue("memberLoginId", "memberVO.memberLoginId.size");
        } else if (!member.getMemberLoginId().matches("^[a-zA-Z0-9]+$")) {
            errors.rejectValue("memberLoginId", "memberVO.memberLoginId.pattern");
        }
    }

    @Override
    public Errors validateObject(Object target) {
        return Validator.super.validateObject(target);
    }
}
