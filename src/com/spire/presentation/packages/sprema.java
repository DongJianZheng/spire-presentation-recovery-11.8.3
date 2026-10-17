package com.spire.presentation.packages;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD, ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface sprema {
   boolean spr_u203C__u2019_/* $VF was: spr‼’ */() default false;

   String spr_u2153__u2018_/* $VF was: spr⅓‘ */() default "";

   String spr_u2585__u2018_/* $VF was: spr▅‘ */() default "";

   int spr_u250F__u2019_/* $VF was: spr┏’ */() default 0;

   int spr_u2516__u2019_/* $VF was: spr┖’ */() default -1;
}
