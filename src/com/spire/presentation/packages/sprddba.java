package com.spire.presentation.packages;

public final class sprddba {
   private sprwvn spr_u201D_ = new sprwvn();
   private boolean spr_u2031_ = false;

   public void spr_u251E__u322C__u20DD_/* $VF was: spr┞㈬⃝ */(sprmhba sprmhba) {
      if (sprmhba != null) {
         if (this.spr_u201D_.size() < 1) {
            this.spr_u2031_ = true;
         }

         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u201D_, sprmhba);
      }
   }

   public void spr_u257B__u322C__u20DD_/* $VF was: spr╻㈬⃝ */(sprdtz sprdtz, sprqoaa sprqoaa, boolean i) {
      if (sprqoaa != null) {
         if (sprdtz != null) {
            if (this.spr_u201D_.size() >= 1) {
               float f = ((sprmhba)this.spr_u201D_.get(0)).spr_u2505__u2581_/* $VF was: spr┅▁ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
               if (i) {
                  f = ((sprmhba)this.spr_u201D_.get(0)).spr_u2505__u2581_/* $VF was: spr┅▁ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                     + ((sprmhba)this.spr_u201D_.get(0)).spr_u2505__u2581_/* $VF was: spr┅▁ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
               }

               int j = this.spr_u201D_.size();

               while (j > 0) {
                  sprmhba sprmhba = (sprmhba)this.spr_u201D_.get(--j);
                  if (i) {
                     f -= sprmhba.spr_u2505__u2581_/* $VF was: spr┅▁ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                  }

                  sprgeja a = new sprgeja(
                     new sprsuja(f, sprmhba.spr_u2505__u2581_/* $VF was: spr┅▁ */().spr_u3181_()), sprmhba.spr_u2505__u2581_/* $VF was: spr┅▁ */().spr_u252F__u2013_/* $VF was: spr┯– */()
                  );
                  sprqoaa.spr_u2514__u3180_/* $VF was: spr└ㆀ */(sprdtz, sprmhba.spr_u2523__u00AC_/* $VF was: spr┣¬ */(), a, sprmhba.spr_u3180__u322C__u20DD_/* $VF was: sprㆀ㈬⃝ */());
                  if (!i) {
                     f += sprmhba.spr_u2505__u2581_/* $VF was: spr┅▁ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                  }
               }

               this.spr_u201D_.clear();
               this.spr_u2031_ = false;
            }
         }
      }
   }

   public void spr_u201C__u322F__u20E0_/* $VF was: spr“㈯⃠ */() {
      this.spr_u201D_.clear();
      this.spr_u2031_ = false;
   }

   public boolean spr_u253B__u322C__u20DD_/* $VF was: spr┻㈬⃝ */() {
      return this.spr_u2031_;
   }
}
