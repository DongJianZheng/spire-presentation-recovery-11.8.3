package com.spire.presentation.packages;

public class sprfam extends sprqqe {
   public static final int spr_u00A9_ = 2;
   public static final int spr_u2019_ = 16;
   private sprgbf spr_u00B6_;
   public static final int spr_u201C_ = 8;
   public static final int spr_u2018_ = 4;
   public static final int spr_u2020_ = 128;
   public static final int spr_u2026_ = 32768;
   public static final int spr_u203C_ = 32;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 64;

   public byte[] spr_u00A7__u00AC_/* $VF was: spr§¬ */() {
      return this.spr_u00B6_.spr_u00A7__u00AC_/* $VF was: spr§¬ */();
   }

   public boolean spr_u215A__u21AE_/* $VF was: spr⅚↮ */(int i) {
      return (this.spr_u00B6_.spr_u25A1__u201C_/* $VF was: spr□“ */() & i) == i;
   }

   

   @Override
   public String toString() {
      byte[] abyte;
      return (abyte = this.spr_u00B6_.spr_u00A7__u00AC_/* $VF was: spr§¬ */()).length == 1
         ? new StringBuilder().insert(0, sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010^\"n(Z<^a\u001bkC")).append(Integer.toHexString(abyte[0] & 255)).toString()
         : new StringBuilder()
            .insert(0, sprkhfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u0010M G\u0014S\u0010\u000eU\u0004\r"))
            .append(Integer.toHexString((abyte[1] & 255) << 8 | abyte[0] & 255))
            .toString();
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u00B6_;
   }

   public static com.spire.presentation.packages.sprfam spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprfam);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprfam)(null);
         } else {
            com.spire.presentation.packages.sprfam recoveredValue3 = new com.spire.presentation.packages.sprfam((com.spire.presentation.packages.sprgbf)((com.spire.presentation.packages.sprgbf.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprfam)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprfam recoveredValue4 = (com.spire.presentation.packages.sprfam)(arg0);
         return (com.spire.presentation.packages.sprfam)(recoveredValue4);
      }
   }

   public int spr_u258C__uFEFF__u2014_/* $VF was: spr▌﻿— */() {
      return this.spr_u00B6_.spr_u258C__uFEFF__u2014_/* $VF was: spr▌﻿— */();
   }

   public static sprfam spr_u2122__u222C_/* $VF was: spr™∬ */(sprhgm sprhgm) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprhgm.spr_u2440__u2501_/* $VF was: spr⑀━ */(sprhgm, sprrdm.spr_u2013_));
   }


   public sprfam(int arg0) {
      super();
      com.spire.presentation.packages.sprdye recoveredValue1 = new com.spire.presentation.packages.sprdye((int)(arg0));
      this.spr_u00B6_ = recoveredValue1;
      return;
   }

   private sprfam(com.spire.presentation.packages.sprgbf arg0) {
      super();
      this.spr_u00B6_ = arg0;
      return;
   }
}
