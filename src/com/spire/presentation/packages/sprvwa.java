package com.spire.presentation.packages;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.PACKAGE)
@Retention(RetentionPolicy.RUNTIME)
public @interface sprvwa {
   String spr_u2153__u2018_/* $VF was: spr⅓‘ */() default "";

   String spr_u2524__u2018_/* $VF was: spr┤‘ */() default "";

   Class spr_u258F__u2018_/* $VF was: spr▏‘ */() default Object.class;

   String spr_u2513__u2018_/* $VF was: spr┓‘ */() default "";
}
