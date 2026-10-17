package com.spire.presentation;

import com.spire.presentation.packages.sprknp;
import com.spire.presentation.packages.sprquba;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprriia;

public final class FieldType {
   private static FieldType spr_u00A7_ = new FieldType(sprknp.spr_u2156__u201C_/* $VF was: spr⅖“ */("pE`A`MyA'"));
   private static FieldType spr_u2046_ = new FieldType(sprknp.spr_u2156__u201C_/* $VF was: spr⅖“ */("pE`A`MyA%"));
   private static FieldType spr_u2122_ = new FieldType(sprquba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eY\u001e]\u001eQ\u0007]\\"));
   private static FieldType spr_u2021_ = new FieldType(sprquba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\\u000bL\u000fL\u0003U\u000f\tX"));
   private static FieldType spr_u2022_ = new FieldType(sprquba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eY\u001e]\u001eQ\u0007]X"));
   private static FieldType spr_u00AE_ = new FieldType(sprknp.spr_u2156__u201C_/* $VF was: spr⅖“ */("WxMpAzQy"));
   private static FieldType spr_u00A9_ = new FieldType(sprknp.spr_u2156__u201C_/* $VF was: spr⅖“ */("pE`A`MyA!"));
   private String spr_u2019_;
   private static FieldType spr_u00B6_ = new FieldType(sprquba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\\u000bL\u000fL\u0003U\u000f\tZ"));
   private static FieldType spr_u201C_ = new FieldType(sprquba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eY\u001e]\u001eQ\u0007]R"));
   private static FieldType spr_u2018_ = new FieldType(sprknp.spr_u2156__u201C_/* $VF was: spr⅖“ */("@uPqP}Iq\u0015'"));
   private static FieldType spr_u2020_ = new FieldType(sprquba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\\u000bL\u000fL\u0003U\u000f"));
   private static FieldType spr_u2026_ = new FieldType(sprquba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eY\u001e]\u001eQ\u0007]^"));
   private static FieldType spr_u203C_ = new FieldType(sprknp.spr_u2156__u201C_/* $VF was: spr⅖“ */("pE`A`MyA#"));
   private static FieldType spr_u201D_ = new FieldType(sprknp.spr_u2156__u201C_/* $VF was: spr⅖“ */("@uPqP}Iq\u0015%"));
   private static FieldType spr_u2031_ = new FieldType(sprknp.spr_u2156__u201C_/* $VF was: spr⅖“ */("pE`A`MyA-"));

   public static boolean op_Inequality(FieldType fieldtype, FieldType fieldtype1) {
      return sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(fieldtype, null) ? !sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(fieldtype1, null) : !fieldtype.equals(fieldtype1);
   }

   public static FieldType getDateTime1() {
      return spr_u2046_;
   }

   public static FieldType getDateTime9() {
      return spr_u2031_;
   }

   public static boolean op_Equality(FieldType fieldtype, FieldType fieldtype1) {
      return sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(fieldtype, null) ? sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(fieldtype1, null) : fieldtype.equals(fieldtype1);
   }

   public FieldType(String s) {
      this.spr_u2019_ = s;
   }

   public static FieldType getDateTime3() {
      return spr_u00A7_;
   }

   @Override
   public int hashCode() {
      return this.spr_u2019_.hashCode();
   }

   public static FieldType getDateTime10() {
      return spr_u00B6_;
   }

   public static FieldType getDateTime13() {
      return spr_u2018_;
   }

   public static FieldType getDateTime8() {
      return spr_u201C_;
   }

   public static FieldType getDateTime6() {
      return spr_u2122_;
   }

   public static FieldType getDateTime5() {
      return spr_u00A9_;
   }

   public static FieldType getDateTime11() {
      return spr_u201D_;
   }

   public static FieldType getDateTime4() {
      return spr_u2026_;
   }

   public static FieldType getDateTime() {
      return spr_u2020_;
   }

   public String spr_u2447__u2158_/* $VF was: spr⑇⅘ */() {
      return this.spr_u2019_;
   }

   public static FieldType getDateTime12() {
      return spr_u2021_;
   }

   @Override
   public boolean equals(Object object) {
      return object != null && object instanceof FieldType ? sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u2019_, ((FieldType)object).spr_u2019_) : false;
   }

   public static FieldType getDateTime2() {
      return spr_u2022_;
   }

   public static FieldType getDateTime7() {
      return spr_u203C_;
   }

   public static FieldType spr_u2500__u2540_/* $VF was: spr─╀ */() {
      return spr_u00AE_;
   }
}
