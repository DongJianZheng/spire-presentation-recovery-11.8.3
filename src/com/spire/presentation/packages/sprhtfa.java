package com.spire.presentation.packages;

import java.util.Arrays;

public class sprhtfa extends spryhea {
   public static final boolean spr_u2020_ = !sprhtfa.class.desiredAssertionStatus();

   public byte[] spr_u2026_;
   public int spr_u203C_;
   public String spr_u201D_;
   public int spr_u2031_;

   @Override
   public boolean equals(Object object) {
      if (!spr_u2020_ && object == null) {
         throw new AssertionError();
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(null, object)) {
         return false;
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(this, object)) {
         return true;
      } else {
         return !(object instanceof sprhtfa) ? false : this.spr_u2159__u201D__uFEFF__u2014_/* $VF was: spr⅙”﻿— */((sprhtfa)object);
      }
   }

   public void spr_u201C__u2021__uFEFF__u2014_/* $VF was: spr“‡﻿— */(sprhtfa sprhtfa) {
      sprhtfa.spr_u2026_ = this.spr_u2026_;
      sprhtfa.spr_u203C_ = this.spr_u203C_;
      sprhtfa.spr_u2031_ = this.spr_u2031_;
      sprhtfa.spr_u201D_ = this.spr_u201D_;
   }

   @Override
   public Object clone() {
      return this.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

      public static boolean spr_u215D__u201D__uFEFF__u2014_(com.spire.presentation.packages.sprhtfa arg0, com.spire.presentation.packages.sprhtfa arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprhtfa)(arg0)).equals((java.lang.Object)(arg1));
      return recoveredValue0;
   }


   @Override
   public int hashCode() {
      int i = this.spr_u2026_ != null ? Arrays.hashCode(this.spr_u2026_) : 0;
      i = 31 * i + this.spr_u203C_;
      i = 31 * i + this.spr_u2031_;
      return 31 * i + (this.spr_u201D_ != null ? this.spr_u201D_.hashCode() : 0);
   }

   public sprhtfa spr_u215C__u2530_/* $VF was: spr⅜┰ */() {
      sprhtfa sprhtfa = new sprhtfa();
      this.spr_u201C__u2021__uFEFF__u2014_/* $VF was: spr“‡﻿— */(sprhtfa);
      return sprhtfa;
   }

   private boolean spr_u2159__u201D__uFEFF__u2014_(com.spire.presentation.packages.sprhtfa arg0) {
      byte[] recoveredValue0 = arg0.spr_u2026_;
      byte[] recoveredValue1 = this.spr_u2026_;
      boolean recoveredValue2 = com.spire.presentation.packages.sprriia.spr_u2533__u2019_((java.lang.Object)(recoveredValue0), (java.lang.Object)(recoveredValue1));
      if ((recoveredValue2 ? 1 : 0) == 0) {
         return ((0 & 1) != 0);
      } else {
         int recoveredValue3 = arg0.spr_u203C_;
         int recoveredValue4 = this.spr_u203C_;
         if (recoveredValue3 != recoveredValue4) {
            return ((0 & 1) != 0);
         } else {
            int recoveredValue5 = arg0.spr_u2031_;
            int recoveredValue6 = this.spr_u2031_;
            if (recoveredValue5 != recoveredValue6) {
               return ((0 & 1) != 0);
            } else {
               java.lang.String recoveredValue7 = arg0.spr_u201D_;
               java.lang.String recoveredValue8 = this.spr_u201D_;
               boolean recoveredValue9 = com.spire.presentation.packages.sprriia.spr_u2533__u2019_((java.lang.Object)(recoveredValue7), (java.lang.Object)(recoveredValue8));
               if ((recoveredValue9 ? 1 : 0) == 0) {
                  return ((0 & 1) != 0);
               } else {
                  return ((1 & 1) != 0);
               }
            }
         }
      }
   }

   public void spr_uFEFF__u2014__u252F_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprhtfa recoveredValue0 = (com.spire.presentation.packages.sprhtfa)((java.lang.Object)(arg0));
      ((com.spire.presentation.packages.sprhtfa)(this)).spr_u201C__u2021__uFEFF__u2014_((com.spire.presentation.packages.sprhtfa)(recoveredValue0));
      return;
   }

}
