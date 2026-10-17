package com.spire.presentation.packages;

public final class sprqvaa implements Comparable {
   private sprssaa spr_u203C_;
   private int spr_u201D_;
   public sprwpaa spr_u2031_;

   public sprssaa spr_u2525__u2592_/* $VF was: spr┥▒ */() {
      return this.spr_u203C_;
   }

   public int spr_u25A6_/* $VF was: spr▦ */() {
      return this.spr_u201D_;
   }

   public void spr_u252A__u2508_/* $VF was: spr┪┈ */(int i) throws sprdwaa {
      if (this.spr_u201D_ != i) {
         sprwpaa a = this.spr_u2031_;
         a.spr_uFEFF__u2014__u2586_/* $VF was: spr﻿—▆ */(this.spr_u201D_);
         this.spr_u201D_ = i;
         a.spr_u232B__u3181_/* $VF was: spr⌫ㆁ */(this);
      }
   }

   @Override
   public int compareTo(Object object) {
      return sprmija.spr_u215D__u21C7__uFEFF__u2014_/* $VF was: spr⅝⇇﻿— */(this.spr_u25A6_/* $VF was: spr▦ */(), ((sprqvaa)object).spr_u25A6_/* $VF was: spr▦ */());
   }

   public sprqvaa(int i, sprssaa sprssaa) {
      this.spr_u201D_ = i;
      this.spr_u203C_ = sprssaa;
   }

   public void spr_u3028__u25A2_/* $VF was: spr〨▢ */(sprssaa sprssaa) {
      this.spr_u203C_ = sprssaa;
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   private void spr_u2546__u253F_() {
      com.spire.presentation.packages.sprwpaa recoveredValue0 = this.spr_u2031_;
      if (recoveredValue0 == null) {
         return;
      } else {
         com.spire.presentation.packages.sprwpaa recoveredValue1 = this.spr_u2031_;
         ((com.spire.presentation.packages.sprwpaa)(recoveredValue1)).spr_u2546__u253F_();
         return;
      }
   }
}
