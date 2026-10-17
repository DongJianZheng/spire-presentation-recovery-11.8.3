package com.spire.presentation.packages;

public final class spracs {
   private sprfcs spr_u00B6_;
   private sprzvr spr_u201C_;
   private boolean spr_u2018_;
   private sprsuja spr_u2020_;
   private spracs[] spr_u2026_;
   private double spr_u203C_;
   private double spr_u201D_;
   private sprqcs spr_u2031_;

   public spracs(spracs spracs) {
      this(spracs.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), spracs.spr_u3181_());
   }

   public sprzvr spr_u2541__u2545_/* $VF was: spr╁╅ */() {
      return this.spr_u201C_;
   }

   public boolean spr_u2159__u2546_/* $VF was: spr⅙╆ */(spracs spracs) {
      return sprryr.spr_u2021__u253E_/* $VF was: spr‡┾ */(this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - spracs.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), 1.0E-5F)
         && sprryr.spr_u2021__u253E_/* $VF was: spr‡┾ */(this.spr_u3181_() - spracs.spr_u3181_(), 1.0E-5F);
   }

   public sprfcs spr_u00AE__u2547_/* $VF was: spr®╇ */() {
      return this.spr_u00B6_;
   }

   public spracs[] spr_u2509__u2546_/* $VF was: spr┉╆ */() {
      return this.spr_u2026_;
   }

   public boolean spr_u2444__u2546_/* $VF was: spr⑄╆ */() {
      return this.spr_u2018_;
   }

   public sprqcs spr_u2526__u2544_/* $VF was: spr┦╄ */() {
      return this.spr_u2031_;
   }

   public void spr_u25A2__u2545_/* $VF was: spr▢╅ */(spracs[] aspracs) {
      this.spr_u2026_ = aspracs;
   }

   public void spr_u253F__u2546_/* $VF was: spr┿╆ */(boolean i) {
      this.spr_u2018_ = (boolean)i;
   }

   public double spr_u3181_() {
      return this.spr_u201D_;
   }

   public double spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() {
      return this.spr_u203C_;
   }

   public sprsuja spr_u2023__u2546_/* $VF was: spr‣╆ */() {
      return this.spr_u2020_;
   }

   public spracs(double d0, double d1) {
      this.spr_u203C_ = d0;
      this.spr_u201D_ = d1;
      this.spr_u00B6_ = new sprfcs(d0, d1);
      this.spr_u2020_ = new sprsuja((float)d0, (float)d1);
      this.spr_u2031_ = new sprqcs();
      this.spr_u2026_ = null;
      this.spr_u2018_ = false;
      this.spr_u201C_ = new sprzvr();
   }
}
