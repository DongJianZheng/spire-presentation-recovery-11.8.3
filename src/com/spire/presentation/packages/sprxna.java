package com.spire.presentation.packages;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface sprxna {
   String spr_u2153__u2018_/* $VF was: spr⅓‘ */() default "";

   String spr_u2585__u2018_/* $VF was: spr▅‘ */() default "";

   String spr_u2122__u2019_/* $VF was: spr™’ */() default "";

   boolean spr_u203C__u2019_/* $VF was: spr‼’ */() default true;
   String elementName() default "";
   String namespace() default "";
}
