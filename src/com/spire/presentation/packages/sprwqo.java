package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public abstract class sprwqo implements sprkr {
   private double spr_u2020_;
   private sprgro spr_u2026_ = new sprgro();
   private double spr_u203C_;
   private sprwvn spr_u201D_ = new sprwvn();
   private double spr_u2031_;

   @Override
   public abstract int spr_u2583_/* $VF was: spr▃ */();

   @Override
   public sprrv spr_u00AC__u00A9_/* $VF was: spr¬© */() {
      return this.spr_u2026_;
   }

   @Override
   public double spr_uFE34__u00A9_/* $VF was: spr︴© */() {
      return this.spr_u2020_;
   }

   public sprwvn spr_u2042__u2519_/* $VF was: spr⁂┙ */() {
      return this.spr_u201D_;
   }

   @Override
   public String toString() {
      return sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(this.spr_u2042__u2519_/* $VF was: spr⁂┙ */().toArray());
   }

   @Override
   public double spr_u254B__u00AC_/* $VF was: spr╋¬ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprmrn spr_u215C__u00AC_/* $VF was: spr⅜¬ */() {
      sprmrn sprmrn = new sprmrn();
      Iterator iterator = this.spr_u201D_.iterator();

      while (iterator.hasNext()) {
         sprvjn sprvjn;
         if ((sprvjn = ((sprwz)iterator.next()).spr_u215C__u00AC_/* $VF was: spr⅜¬ */()) != null) {
            sprmrn.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprvjn);
         }
      }

      sprmrn.spr_u2595__u2508_/* $VF was: spr▕┈ */(new sprqgp());
      sprmrn.spr_u322B__u20E1__u00AC_/* $VF was: spr㈫⃡¬ */().spr_u252F__u00A9_/* $VF was: spr┯© */((float)this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), 0.0F);
      return sprmrn;
   }

   @Override
   public double spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() {
      return this.spr_u203C_;
   }

   public void spr_u2556__u2519_/* $VF was: spr╖┙ */(sprwz sprwz) {
      sprwz.spr_u233A__u00A9_/* $VF was: spr⌺© */(this.spr_u254B__u00AC_/* $VF was: spr╋¬ */());
      this.spr_u2031_ = this.spr_u2031_ + sprwz.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      this.spr_u2020_ = this.spr_u2031_;
      this.spr_u2026_.spr_uFEFF__u2014__u2519_/* $VF was: spr﻿—┙ */(sprwz);
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u201D_, sprwz);
   }

   @Override
   public void spr_u201D__u00A9_/* $VF was: spr”© */(double d0) {
      this.spr_u2020_ = d0;
   }

   @Override
   public void spr_u233A__u00A9_/* $VF was: spr⌺© */(double d0) {
      this.spr_u203C_ = d0;
   }
}
