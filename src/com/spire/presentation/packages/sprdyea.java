package com.spire.presentation.packages;

public class sprdyea extends spryhea {
   public static final boolean spr_u2031_ = !sprdyea.class.desiredAssertionStatus();

   public int spr_u2026_;
   public int spr_u203C_;
   public String spr_u201D_;

   public void spr_u215D__u00AE__uFEFF__u2014_/* $VF was: spr⅝®﻿— */(sprdyea sprdyea) {
      sprdyea.spr_u203C_ = this.spr_u203C_;
      sprdyea.spr_u201D_ = this.spr_u201D_;
      sprdyea.spr_u2026_ = this.spr_u2026_;
   }

      public static boolean spr_u2019__u00A7__uFEFF__u2014_(com.spire.presentation.packages.sprdyea arg0, com.spire.presentation.packages.sprdyea arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprdyea)(arg0)).equals((java.lang.Object)(arg1));
      return recoveredValue0;
   }


   public sprdyea spr_u215C__u2530_/* $VF was: spr⅜┰ */() {
      sprdyea sprdyea = new sprdyea();
      this.spr_u215D__u00AE__uFEFF__u2014_/* $VF was: spr⅝®﻿— */(sprdyea);
      return sprdyea;
   }

   @Override
   public Object clone() {
      return this.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

   @Override
   public boolean equals(Object object) {
      if (!spr_u2031_ && object == null) {
         throw new AssertionError();
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(null, object)) {
         return false;
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(this, object)) {
         return true;
      } else {
         return !(object instanceof sprdyea) ? false : this.spr_u2156__u00AE__uFEFF__u2014_/* $VF was: spr⅖®﻿— */((sprdyea)object);
      }
   }

   @Override
   public int hashCode() {
      int i = this.spr_u203C_;
      i = 31 * i + (this.spr_u201D_ != null ? this.spr_u201D_.hashCode() : 0);
      return 31 * i + this.spr_u2026_;
   }

   private boolean spr_u2156__u00AE__uFEFF__u2014_(com.spire.presentation.packages.sprdyea arg0) {
      int recoveredValue0 = arg0.spr_u203C_;
      int recoveredValue1 = this.spr_u203C_;
      if (recoveredValue0 != recoveredValue1) {
         return ((0 & 1) != 0);
      } else {
         java.lang.String recoveredValue2 = arg0.spr_u201D_;
         java.lang.String recoveredValue3 = this.spr_u201D_;
         boolean recoveredValue4 = com.spire.presentation.packages.sprriia.spr_u2533__u2019_((java.lang.Object)(recoveredValue2), (java.lang.Object)(recoveredValue3));
         if ((recoveredValue4 ? 1 : 0) == 0) {
            return ((0 & 1) != 0);
         } else {
            int recoveredValue5 = arg0.spr_u2026_;
            int recoveredValue6 = this.spr_u2026_;
            if (recoveredValue5 != recoveredValue6) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
         }
      }
   }

   public void spr_uFEFF__u2014__u252F_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprdyea recoveredValue0 = (com.spire.presentation.packages.sprdyea)((java.lang.Object)(arg0));
      ((com.spire.presentation.packages.sprdyea)(this)).spr_u215D__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprdyea)(recoveredValue0));
      return;
   }

}
