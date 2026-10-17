package com.spire.presentation.packages;

@sprtea
public class sprcko implements spryr {
   private sprgeja spr_u2020_;
   private sprphja spr_u2026_;
   private sprzap spr_u203C_;
   private sprdmo spr_u201D_;
   private boolean spr_u2031_;

   @Override
   public void spr_u2327__u00A9_/* $VF was: spr⌧© */(double d0) {
      if (this.spr_u2031_) {
         this.spr_u203C_.spr_u2327__u00A9_/* $VF was: spr⌧© */(d0);
      }
   }

   @Override
   public void spr_u3181__u00AC_/* $VF was: sprㆁ¬ */(sprpq sprpq, spreu spreu, double d0, double d1, int i) {
      if (this.spr_u2031_) {
         sprpq.spr_u251B__u00A9_/* $VF was: spr┛© */(false);
      } else if (!this.spr_u2153__u250F_/* $VF was: spr⅓┏ */() && !this.spr_u203C_.spr_u2013__u00A9_/* $VF was: spr–© */(sprpq, spreu)) {
         this.spr_u2031_ = true;
         sprpq.spr_u251B__u00A9_/* $VF was: spr┛© */(false);
      } else {
         this.spr_u203C_.spr_u2513__u00AC_/* $VF was: spr┓¬ */(sprpq, spreu);
         sprpq.spr_u251B__u00A9_/* $VF was: spr┛© */(true);
         this.spr_u2446__u2513_/* $VF was: spr⑆┓ */(sprpq, i, d0, d1);
      }
   }

   @Override
   public void spr_u25A7__u00AC_/* $VF was: spr▧¬ */(int i) {
      double d0 = 0.0;
      sprcko sprcko;
      switch (i) {
         case 0:

            d0 = 0.0;
            sprcko = this;
            break;
         case 1:
            sprcko = this;
            d0 = (this.spr_u2020_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - this.spr_u203C_.spr_u232E__u2013_/* $VF was: spr⌮– */()) / 2.0;
            break;
         case 2:
            sprcko = this;
            d0 = this.spr_u2020_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - this.spr_u203C_.spr_u232E__u2013_/* $VF was: spr⌮– */();
            break;
         default:
            sprcko = this;
      }

      sprcko.spr_u203C_.spr_u2031__u2519_/* $VF was: spr‱┙ */(this.spr_u2020_.spr_u3181_() + d0);
   }

   @Override
   public void spr_u250D__u00AC_/* $VF was: spr┍¬ */(double d0) {
      if (this.spr_u2031_) {
         this.spr_u203C_.spr_u250D__u00AC_/* $VF was: spr┍¬ */(d0);
      }
   }

   @Override
   public double spr_u2528__u00AC_/* $VF was: spr┨¬ */() {
      return this.spr_u2026_.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
   }

   public sprcko(sprphja sprphja, sprgeja sprgeja, sprdmo sprdmo) {
      this.spr_u2026_ = sprphja;
      this.spr_u2020_ = sprgeja;
      this.spr_u201D_ = sprdmo;
      this.spr_u203C_ = new sprzap();
      this.spr_u203C_.spr_u2516__u00AC_/* $VF was: spr┖¬ */(sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
      this.spr_u203C_.spr_u203C__u00A9_/* $VF was: spr‼© */(sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
      this.spr_u203C_.spr_u233A__u00A9_/* $VF was: spr⌺© */(sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
      this.spr_u203C_.spr_u2502__u00A9_/* $VF was: spr│© */(sprgeja.spr_u3181_());
   }

   private void spr_u2446__u2513_(com.spire.presentation.packages.sprpq arg0, int arg1, double arg2, double arg3) {
      com.spire.presentation.packages.sprgeja recoveredValue0 = this.spr_u2020_;
      float recoveredValue1 = ((com.spire.presentation.packages.sprgeja)(recoveredValue0)).spr_u2546__uFEFF__u2014_();
      double recoveredValue2 = (double)(recoveredValue1);
      double recoveredValue3 = (recoveredValue2 + arg2);
      com.spire.presentation.packages.sprgeja recoveredValue4 = this.spr_u2020_;
      float recoveredValue5 = ((com.spire.presentation.packages.sprgeja)(recoveredValue4)).spr_u2546__uFEFF__u2014_();
      com.spire.presentation.packages.sprgeja recoveredValue6 = this.spr_u2020_;
      float recoveredValue7 = ((com.spire.presentation.packages.sprgeja)(recoveredValue6)).spr_u222B__u00AC_();
      float recoveredValue8 = (recoveredValue5 + recoveredValue7);
      double recoveredValue9 = (double)(recoveredValue8);
      double recoveredValue10 = (recoveredValue9 - arg3);
      ((com.spire.presentation.packages.sprpq)(arg0)).spr_u2520__u00A9_((int)(arg1), (double)(recoveredValue3), (double)(recoveredValue10));
      return;
   }

   private boolean spr_u2153__u250F_() {
      com.spire.presentation.packages.sprdmo recoveredValue0 = this.spr_u201D_;
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprdmo)(recoveredValue0)).spr_u25A6__u2514_();
      if ((recoveredValue1 ? 1 : 0) != 0) {
         return ((0 & 1) != 0);
      } else {
         com.spire.presentation.packages.sprdmo recoveredValue2 = this.spr_u201D_;
         int recoveredValue3 = ((com.spire.presentation.packages.sprdmo)(recoveredValue2)).spr_u257A__u2514_();
         if (recoveredValue3 != 0) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }
}
