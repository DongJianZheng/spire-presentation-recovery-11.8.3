package com.spire.presentation.packages;

public final class sprprha extends sprboha {
   public static int spr_u2020_ = 2;
   public int spr_u2026_;
   public static int spr_u203C_ = 3;
   public static int spr_u201D_ = 1;
   public static int spr_u2031_ = 4;

   public int spr_u25A7__u21C7__uFEFF__u2014_/* $VF was: spr▧⇇﻿— */(sprmuha sprmuha, int i, CharSequence charsequence) {
      boolean flag = false;
      int k = sprmuha.spr_u2031_;
      int l = sprmuha.spr_u00A7_;
      if (sprmuha.spr_u2026_) {
         k = 0;
         l = sprmuha.spr_u2120__u25A1_/* $VF was: spr℠□ */();
      }

      if (i > k) {
         int j;
         flag = (j = Character.codePointBefore(charsequence, i)) == 95
            || Character.isLetterOrDigit(j)
            || Character.getType(j) == 6 && sprmvha.spr_u2589__u21C6__uFEFF__u2014_/* $VF was: spr▉⇆﻿— */(sprmuha, i - 1, charsequence);
      }

      boolean flag1 = false;
      boolean flag2;
      if (i < l) {
         int i1;
         flag1 = (i1 = Character.codePointAt(charsequence, i)) == 95
            || Character.isLetterOrDigit(i1)
            || Character.getType(i1) == 6 && sprmvha.spr_u2589__u21C6__uFEFF__u2014_/* $VF was: spr▉⇆﻿— */(sprmuha, i, charsequence);
         flag2 = flag;
      } else {
         sprmuha.spr_u201D_ = sprmuha.spr_u2022_ = true;
         flag2 = flag;
      }

      if (flag2 ^ flag1) {
         return flag1 ? spr_u201D_ : spr_u2020_;
      } else {
         return spr_u2031_;
      }
   }

   @Override
   public boolean spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha sprmuha, int i, CharSequence charsequence) {
      return (this.spr_u25A7__u21C7__uFEFF__u2014_/* $VF was: spr▧⇇﻿— */(sprmuha, i, charsequence) & this.spr_u2026_) > 0
         && super.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i, charsequence);
   }

   public sprprha(int i) {
      this.spr_u2026_ = i;
   }
}
