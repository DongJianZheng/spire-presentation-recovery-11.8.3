package com.spire.presentation.packages;

public class sprjffa extends spryhea {
   public static final boolean spr_u203C_ = !sprwjfa.class.desiredAssertionStatus();

   public int spr_u201D_;
   public int spr_u2031_;

   @Override
   public int hashCode() {
      int i = this.spr_u2031_;
      return 31 * i + this.spr_u201D_;
   }

   public sprjffa(int i, int j) {
      this.spr_u201D_ = i;
      this.spr_u2031_ = j;
   }

   public sprjffa() {
   }

   @Override
   public boolean equals(Object object) {
      if (!spr_u203C_ && object == null) {
         throw new AssertionError();
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(null, object)) {
         return false;
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(this, object)) {
         return true;
      } else {
         return !(object instanceof sprjffa) ? false : this.spr_u251E__u2026__uFEFF__u2014_/* $VF was: spr┞…﻿— */((sprjffa)object);
      }
   }

      public static boolean spr_u2159__u00B6__uFEFF__u2014_(com.spire.presentation.packages.sprjffa arg0, com.spire.presentation.packages.sprjffa arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprjffa)(arg0)).equals((java.lang.Object)(arg1));
      return recoveredValue0;
   }


   @Override
   public Object clone() {
      return this.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

   public void spr_u222B__u2026__uFEFF__u2014_/* $VF was: spr∫…﻿— */(sprjffa sprjffa) {
      sprjffa.spr_u2031_ = this.spr_u2031_;
      sprjffa.spr_u201D_ = this.spr_u201D_;
   }

   public sprjffa spr_u215C__u2530_/* $VF was: spr⅜┰ */() {
      sprjffa sprjffa = new sprjffa();
      this.spr_u222B__u2026__uFEFF__u2014_/* $VF was: spr∫…﻿— */(sprjffa);
      return sprjffa;
   }

   private boolean spr_u251E__u2026__uFEFF__u2014_(com.spire.presentation.packages.sprjffa arg0) {
      int recoveredValue0 = arg0.spr_u2031_;
      int recoveredValue1 = this.spr_u2031_;
      if (recoveredValue0 != recoveredValue1) {
         return ((0 & 1) != 0);
      } else {
         int recoveredValue2 = arg0.spr_u201D_;
         int recoveredValue3 = this.spr_u201D_;
         if (recoveredValue2 != recoveredValue3) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }

   public void spr_uFEFF__u2014__u252F_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprjffa recoveredValue0 = (com.spire.presentation.packages.sprjffa)((java.lang.Object)(arg0));
      ((com.spire.presentation.packages.sprjffa)(this)).spr_u222B__u2026__uFEFF__u2014_((com.spire.presentation.packages.sprjffa)(recoveredValue0));
      return;
   }

}
