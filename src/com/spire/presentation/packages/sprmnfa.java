package com.spire.presentation.packages;

public class sprmnfa extends spryhea {
   public static final boolean spr_u2031_ = !sprmnfa.class.desiredAssertionStatus();

   public boolean spr_u203C_;
   public String spr_u201D_;

      public static boolean spr_u2502__u201C__uFEFF__u2014_(com.spire.presentation.packages.sprmnfa arg0, com.spire.presentation.packages.sprmnfa arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprmnfa)(arg0)).equals((java.lang.Object)(arg1));
      return recoveredValue0;
   }


   public sprmnfa spr_u215C__u2530_/* $VF was: spr⅜┰ */() {
      sprmnfa sprmnfa = new sprmnfa();
      this.spr_u224B__u201C__uFEFF__u2014_/* $VF was: spr≋“﻿— */(sprmnfa);
      return sprmnfa;
   }

   public void spr_u224B__u201C__uFEFF__u2014_/* $VF was: spr≋“﻿— */(sprmnfa sprmnfa) {
      sprmnfa.spr_u203C_ = this.spr_u203C_;
      sprmnfa.spr_u201D_ = this.spr_u201D_;
   }

   @Override
   public int hashCode() {
      int i = this.spr_u203C_ ? 1 : 0;
      return 31 * i + (this.spr_u201D_ != null ? this.spr_u201D_.hashCode() : 0);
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
         return !(object instanceof sprmnfa) ? false : this.spr_u244A__u201C__uFEFF__u2014_/* $VF was: spr⑊“﻿— */((sprmnfa)object);
      }
   }

   private boolean spr_u244A__u201C__uFEFF__u2014_(com.spire.presentation.packages.sprmnfa arg0) {
      boolean recoveredValue0 = arg0.spr_u203C_;
      boolean recoveredValue1 = this.spr_u203C_;
      if ((recoveredValue0 ? 1 : 0) != (recoveredValue1 ? 1 : 0)) {
         return ((0 & 1) != 0);
      } else {
         java.lang.String recoveredValue2 = arg0.spr_u201D_;
         java.lang.String recoveredValue3 = this.spr_u201D_;
         boolean recoveredValue4 = com.spire.presentation.packages.sprriia.spr_u2533__u2019_((java.lang.Object)(recoveredValue2), (java.lang.Object)(recoveredValue3));
         if ((recoveredValue4 ? 1 : 0) == 0) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }

   public void spr_uFEFF__u2014__u252F_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprmnfa recoveredValue0 = (com.spire.presentation.packages.sprmnfa)((java.lang.Object)(arg0));
      ((com.spire.presentation.packages.sprmnfa)(this)).spr_u224B__u201C__uFEFF__u2014_((com.spire.presentation.packages.sprmnfa)(recoveredValue0));
      return;
   }

}
