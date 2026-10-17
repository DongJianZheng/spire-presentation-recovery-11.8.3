package com.spire.presentation.packages;

public class sprgmfa extends spryhea {
   public static final boolean spr_u2031_ = !sprgmfa.class.desiredAssertionStatus();

   public String spr_u2026_;
   public boolean spr_u203C_;
   public int spr_u201D_;

   public void spr_u2326__u201C__uFEFF__u2014_/* $VF was: spr⌦“﻿— */(sprgmfa sprgmfa) {
      sprgmfa.spr_u203C_ = this.spr_u203C_;
      sprgmfa.spr_u201D_ = this.spr_u201D_;
      sprgmfa.spr_u2026_ = this.spr_u2026_;
   }

   @Override
   public int hashCode() {
      int i = this.spr_u203C_ ? 1 : 0;
      i = 31 * i + this.spr_u201D_;
      return 31 * i + (this.spr_u2026_ != null ? this.spr_u2026_.hashCode() : 0);
   }

      public static boolean spr_u2243__u201C__uFEFF__u2014_(com.spire.presentation.packages.sprgmfa arg0, com.spire.presentation.packages.sprgmfa arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprgmfa)(arg0)).equals((java.lang.Object)(arg1));
      return recoveredValue0;
   }


   public sprgmfa spr_u215C__u2530_/* $VF was: spr⅜┰ */() {
      sprgmfa sprgmfa = new sprgmfa();
      this.spr_u2326__u201C__uFEFF__u2014_/* $VF was: spr⌦“﻿— */(sprgmfa);
      return sprgmfa;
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
         return !(object instanceof sprgmfa) ? false : this.spr_u2554__u2019__uFEFF__u2014_/* $VF was: spr╔’﻿— */((sprgmfa)object);
      }
   }

   private boolean spr_u2554__u2019__uFEFF__u2014_(com.spire.presentation.packages.sprgmfa arg0) {
      boolean recoveredValue0 = arg0.spr_u203C_;
      boolean recoveredValue1 = this.spr_u203C_;
      if ((recoveredValue0 ? 1 : 0) != (recoveredValue1 ? 1 : 0)) {
         return ((0 & 1) != 0);
      } else {
         int recoveredValue2 = arg0.spr_u201D_;
         int recoveredValue3 = this.spr_u201D_;
         if (recoveredValue2 != recoveredValue3) {
            return ((0 & 1) != 0);
         } else {
            java.lang.String recoveredValue4 = arg0.spr_u2026_;
            java.lang.String recoveredValue5 = this.spr_u2026_;
            boolean recoveredValue6 = com.spire.presentation.packages.sprriia.spr_u2533__u2019_((java.lang.Object)(recoveredValue4), (java.lang.Object)(recoveredValue5));
            if ((recoveredValue6 ? 1 : 0) == 0) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
         }
      }
   }

   public void spr_uFEFF__u2014__u252F_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprgmfa recoveredValue0 = (com.spire.presentation.packages.sprgmfa)((java.lang.Object)(arg0));
      ((com.spire.presentation.packages.sprgmfa)(this)).spr_u2326__u201C__uFEFF__u2014_((com.spire.presentation.packages.sprgmfa)(recoveredValue0));
      return;
   }

}
