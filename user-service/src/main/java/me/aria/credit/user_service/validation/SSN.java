package me.aria.credit.user_service.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Retention(RUNTIME)
@Target({ElementType.FIELD})
@Constraint(validatedBy = SSNValidator.class)
public @interface SSN {
    String message() default "Invalid SSN";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
