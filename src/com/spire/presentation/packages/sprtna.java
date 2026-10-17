package com.spire.presentation.packages;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.PARAMETER, ElementType.CONSTRUCTOR})
@Retention(RetentionPolicy.RUNTIME)
public @interface sprtna {
   double spr_u2538__u201C_/* $VF was: spr┸“ */() default 0.0;

   String spr_u251F__u201C_/* $VF was: spr┟“ */() default "";

   int spr_u25A1__u201C_/* $VF was: spr□“ */() default 0;

   byte spr_u2509__u201C_/* $VF was: spr┉“ */() default 0;

   long spr_uFE3C__u201C_/* $VF was: spr︼“ */() default 0L;

   Class spr_u258F__u2018_/* $VF was: spr▏‘ */() default Object.class;

   char spr_u00B6__u201C_/* $VF was: spr¶“ */() default '\u0000';

   boolean spr_u25CF__u201C_/* $VF was: spr●“ */() default false;

   short spr_u253F__u201C_/* $VF was: spr┿“ */() default 0;

   float spr_u00AE__u201C_/* $VF was: spr®“ */() default 0.0F;
}
