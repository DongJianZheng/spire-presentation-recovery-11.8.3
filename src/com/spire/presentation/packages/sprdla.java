package com.spire.presentation.packages;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD, ElementType.METHOD})
public @interface sprdla {
   String[] spr_u2159__u00A9_/* $VF was: spr⅙© */() default {};

   String spr_u2522__u00AE_/* $VF was: spr┢® */();
}
