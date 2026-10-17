package com.spire.presentation.packages;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD, ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface sprypa {
   Class spr_u258F__u2018_/* $VF was: spr▏‘ */() default Object.class;

   String spr_u2122__u2019_/* $VF was: spr™’ */() default "";
}
