package com.spire.presentation.packages;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface sprfga {
   boolean spr_u2556__u00AE_/* $VF was: spr╖® */() default true;

   boolean spr_u2326__u00AE_/* $VF was: spr⌦® */() default true;
}
