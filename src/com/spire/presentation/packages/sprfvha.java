package com.spire.presentation.packages;

public class sprfvha extends sprboha {
   public int spr_u201D_;
   public boolean spr_u2031_;

   @Override
   public boolean spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha sprmuha, int i, CharSequence charsequence) {
      int j = sprmuha.spr_u00AE_[this.spr_u201D_];
      int k = sprmuha.spr_u00AE_[this.spr_u201D_ + 1] - j;
      if (j < 0) {
         return false;
      }

      if (i + k > sprmuha.spr_u00A7_) {
         sprmuha.spr_u2022_ = true;
         return false;
      }

      int l = i;

      int i1;
      for (int j2 = i1 = 0; j2 < k; j2 = i1) {
         int j1 = Character.codePointAt(charsequence, l);
         int k1 = Character.codePointAt(charsequence, j);
         if (j1 != k1) {
            if (this.spr_u2031_) {
               int l1 = Character.toUpperCase(j1);
               int i2 = Character.toUpperCase(k1);
               if (l1 != i2 && Character.toLowerCase(l1) != Character.toLowerCase(i2)) {
                  return false;
               }
            } else if (sprzwha.spr_u2529__u21C7__uFEFF__u2014_/* $VF was: spr┩⇇﻿— */(j1) != sprzwha.spr_u2529__u21C7__uFEFF__u2014_/* $VF was: spr┩⇇﻿— */(k1)) {
               return false;
            }
         }

         l += Character.charCount(j1);
         i1++;
         j += Character.charCount(k1);
      }

      return super.spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i + k, charsequence);
   }

   public sprfvha(int i, boolean j) {
      this.spr_u201D_ = i + i;
      this.spr_u2031_ = (boolean)j;
   }

   @Override
   public boolean spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha sprtlha) {
      sprtlha.spr_u203C_ = false;
      return super.spr_u2031_.spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha);
   }
}
