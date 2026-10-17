package com.spire.presentation.packages;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD, ElementType.TYPE, ElementType.CONSTRUCTOR})
public @interface sprcsa {
   int spr_u2544__u2018_/* $VF was: spr╄‘ */() default 0;

   boolean spr_u2154__u2018_/* $VF was: spr⅔‘ */() default false;
   int action() default 0;
   boolean unrestricted() default false;
}
