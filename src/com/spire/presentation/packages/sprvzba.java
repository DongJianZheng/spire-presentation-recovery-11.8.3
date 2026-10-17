package com.spire.presentation.packages;

public final class sprvzba {
   private sprwvn spr_u201D_ = new sprwvn();
   private boolean spr_u2031_ = false;

   public void spr_u2556__u3028_/* $VF was: spr╖〨 */(sprdtz sprdtz, sprnhca sprnhca, boolean i) throws Exception {
      if (sprnhca != null) {
         if (sprdtz != null) {
            if (this.spr_u201D_.size() >= 1) {
               float f = ((sprvwba)this.spr_u201D_.get(0)).spr_u2505__u2581_/* $VF was: spr┅▁ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
               if (i) {
                  f = ((sprvwba)this.spr_u201D_.get(0)).spr_u2505__u2581_/* $VF was: spr┅▁ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                     + ((sprvwba)this.spr_u201D_.get(0)).spr_u2505__u2581_/* $VF was: spr┅▁ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
               }

               int j = this.spr_u201D_.size();

               while (j > 0) {
                  sprvwba sprvwba = (sprvwba)this.spr_u201D_.get(--j);
                  if (i) {
                     f -= sprvwba.spr_u2505__u2581_/* $VF was: spr┅▁ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                  }

                  sprgeja a = new sprgeja(
                     new sprsuja(f, sprvwba.spr_u2505__u2581_/* $VF was: spr┅▁ */().spr_u3181_()), sprvwba.spr_u2505__u2581_/* $VF was: spr┅▁ */().spr_u252F__u2013_/* $VF was: spr┯– */()
                  );
                  sprnhca.spr_u2506__u3028_/* $VF was: spr┆〨 */(sprnhca, sprdtz, sprvwba.spr_u2523__u00AC_/* $VF was: spr┣¬ */(), a, sprvwba.spr_u3180__u322C__u20DD_/* $VF was: sprㆀ㈬⃝ */());
                  if (!i) {
                     f += sprvwba.spr_u2505__u2581_/* $VF was: spr┅▁ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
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

   public void spr_u2449__u3028_/* $VF was: spr⑉〨 */(sprvwba sprvwba) {
      if (sprvwba != null) {
         if (this.spr_u201D_.size() < 1) {
            this.spr_u2031_ = true;
         }

         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u201D_, sprvwba);
      }
   }
}
