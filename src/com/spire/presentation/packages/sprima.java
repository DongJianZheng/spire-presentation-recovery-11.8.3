package com.spire.presentation.packages;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD, ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface sprima {
   int spr_u250F__u2019_/* $VF was: spr┏’ */() default 0;

   String spr_u2585__u2018_/* $VF was: spr▅‘ */() default "";

   String spr_u2153__u2018_/* $VF was: spr⅓‘ */() default "";

   boolean spr_u203C__u2019_/* $VF was: spr‼’ */() default false;

   boolean spr_u2523__u2018_/* $VF was: spr┣‘ */() default false;

   Class spr_u258F__u2018_/* $VF was: spr▏‘ */() default Object.class;

   int spr_u203B__u2019_/* $VF was: spr※’ */() default 0;

   String spr_u2122__u2019_/* $VF was: spr™’ */() default "";
}
