package com.project.toyProject2.validation.member;

import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

public class MemberLoginValidator implements Validator {
    @Override
    public boolean supports(Class<?> clazz) {
        return false;
    }

    @Override
    public void validate(Object target, Errors errors) {
    }
}
