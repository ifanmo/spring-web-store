package com.codewithmosh.store.validation;

import jakarta.validation.Payload;

public @interface Lowercase {
    String message() default "must be lowercase characters";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
