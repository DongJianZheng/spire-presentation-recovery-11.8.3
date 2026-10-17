package com.spire.presentation.packages;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD, ElementType.TYPE, ElementType.CONSTRUCTOR})
public @interface spruma {
   Class spr_u258C__u2019_/* $VF was: spr▌’ */() default Object.class;

   Class spr_u258F__u2018_/* $VF was: spr▏‘ */() default Object.class;

   String spr_u25D0__u2018_/* $VF was: spr◐‘ */() default "";
}
