package com.spire.presentation.packages;

public final class sprboaa {
   private static sprvgka spr_u2018_ = sprvgka.spr_u25A6__u2446__uFEFF__u2014_/* $VF was: spr▦⑆﻿— */();
   private static final int spr_u2020_ = 66;
   public sprruha spr_u2026_;
   private boolean spr_u203C_ = false;
   private String spr_u201D_;
   private sprqwaa spr_u2031_;

   public sprboaa(String s, boolean i, sprqwaa sprqwaa) {
      this.spr_u2026_ = null;
      this.spr_u201D_ = s;
      this.spr_u203C_ = (boolean)i;
      if (i) {
         this.spr_u2026_ = new sprruha(s, 66);
      }

      this.spr_u2031_ = sprqwaa;
   }

   public boolean spr_u215B__u3180_/* $VF was: spr⅛ㆀ */() {
      return this.spr_u203C_;
   }

   public void spr_u2513__u3180_/* $VF was: spr┓ㆀ */(sprqwaa sprqwaa) {
      this.spr_u2031_ = sprqwaa;
   }

   public boolean spr_u2046__u3181_/* $VF was: spr⁆ㆁ */(String s) {
      return this.spr_u203C_ ? this.spr_u2026_.spr_u2046__u3181_/* $VF was: spr⁆ㆁ */(s) : spr_u2018_.compare(s, this.spr_u201D_) == 0;
   }

   public sprqwaa spr_u254B__u3180_/* $VF was: spr╋ㆀ */() {
      return this.spr_u2031_;
   }

   public String spr_u215A__u25A2_/* $VF was: spr⅚▢ */() {
      return this.spr_u201D_;
   }
}
