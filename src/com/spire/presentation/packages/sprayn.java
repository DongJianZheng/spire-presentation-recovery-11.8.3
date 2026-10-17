package com.spire.presentation.packages;

@sprtea
public class sprayn {
   private String spr_u2018_;
   private sprfzo spr_u2020_;
   private String spr_u2026_;
   private sprvqo spr_u203C_;
   private StringBuilder spr_u201D_ = new StringBuilder();
   private boolean spr_u2031_;

   @sprtea
   public sprfzo spr_u251E__u2510_/* $VF was: spr┞┐ */() {
      return this.spr_u2020_;
   }

   @sprtea
   public sprvqo spr_u06E9__u2508_/* $VF was: spr۩┈ */() {
      return this.spr_u203C_;
   }

   @sprtea
   public String spr_u2102__u250D_/* $VF was: sprℂ┍ */() {
      return this.spr_u2026_;
   }

   @sprtea
   public sprayn(String s, String s1, boolean i) {
      this.spr_u203C__u2511_/* $VF was: spr‼┑ */(s1);
      this.spr_u2031__u2511_/* $VF was: spr‱┑ */(s);
      this.spr_u2021__u2511_/* $VF was: spr‡┑ */((boolean)i);
   }

   @sprtea
   public void spr_u2109__u250D_/* $VF was: spr℉┍ */(sprfzo sprfzo) {
      this.spr_u2020_ = sprfzo;
   }

   @sprtea
   public void spr_u2031__u2511_/* $VF was: spr‱┑ */(String s) {
      this.spr_u2026_ = s;
   }

   @sprtea
   public void spr_u2021__u2511_/* $VF was: spr‡┑ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   @sprtea
   public String spr_u2551__u250C_/* $VF was: spr║┌ */() {
      return this.spr_u2018_;
   }

   @sprtea
   public void spr_u2591__u250D_/* $VF was: spr░┍ */(sprzyn sprzyn) throws Exception {
      new sprqwn(sprzyn).spr_u2042__u2508_/* $VF was: spr⁂┈ */(this.spr_u203C_);
   }

   @sprtea
   public String spr_u25D0__u250C_/* $VF was: spr◐┌ */(String s) {
      this.spr_u201D_.setLength(0);

      for (Object __boxedElement63 : new sprcop(s)) { int i = (Integer)__boxedElement63;
         if (this.spr_u203C_.spr_u3027__u2524_/* $VF was: spr〧┤ */(i) >= 0) {
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(this.spr_u201D_, sprxsp.spr_u253A__u252A_/* $VF was: spr┺┪ */(i));
         }
      }

      return this.spr_u201D_.toString();
   }

   @sprtea
   public sprayn(sprfzo sprfzo) {
      this.spr_u203C__u2511_/* $VF was: spr‼┑ */(sprfzo.spr_u3020__u251C_/* $VF was: spr〠├ */());
      this.spr_u2031__u2511_/* $VF was: spr‱┑ */(sprfzo.spr_u3020__u251C_/* $VF was: spr〠├ */());
      this.spr_u2021__u2511_/* $VF was: spr‡┑ */(false);
      this.spr_u2020_ = sprfzo;
      this.spr_u203C_ = new spryzo(sprfzo, false);
      this.spr_u203C_.spr_u3027__u2524_/* $VF was: spr〧┤ */(32);
   }

   @sprtea
   public boolean spr_u25A4__u250D_/* $VF was: spr▤┍ */() {
      return this.spr_u2031_;
   }

   @sprtea
   public void spr_u203C__u2511_/* $VF was: spr‼┑ */(String s) {
      this.spr_u2018_ = s;
   }
}
