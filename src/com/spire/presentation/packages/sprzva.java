package com.spire.presentation.packages;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.ANNOTATION_TYPE)
public @interface sprzva {
   boolean spr_u2158__u2019_/* $VF was: spr⅘’ */() default true;

   boolean spr_u257A__u201C_/* $VF was: spr╺“ */() default false;

   int spr_u2593__u201C_/* $VF was: spr▓“ */() default 32767;
   boolean inherited() default false;
   int validOn() default 32767;
}
