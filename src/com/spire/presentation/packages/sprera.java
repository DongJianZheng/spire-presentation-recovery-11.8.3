package com.spire.presentation.packages;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD, ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface sprera {
   int spr_u250F__u2019_/* $VF was: spr┏’ */() default 0;

   String spr_u2153__u2018_/* $VF was: spr⅓‘ */() default "";

   Class spr_u258F__u2018_/* $VF was: spr▏‘ */() default Object.class;

   String spr_u2500__u2019_/* $VF was: spr─’ */() default "";

   String spr_u2122__u2019_/* $VF was: spr™’ */() default "";
}
