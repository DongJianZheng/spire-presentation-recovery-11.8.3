package com.spire.presentation.packages;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface sprkma {
   boolean spr_u252C__u2019_/* $VF was: spr┬’ */() default true;

   String spr_u25D0__u2018_/* $VF was: spr◐‘ */() default "";

   String spr_u2153__u2018_/* $VF was: spr⅓‘ */() default "";

   boolean spr_u25A8__u2018_/* $VF was: spr▨‘ */() default false;
   String typeName() default "";
}
