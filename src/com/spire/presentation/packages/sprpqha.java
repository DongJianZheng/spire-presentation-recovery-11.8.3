package com.spire.presentation.packages;

public final class sprpqha extends sprswha {
   public int spr_u2031_;

   @Override
   public boolean spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha sprmuha, int i, CharSequence charsequence) {
      int[] aint = this.spr_u203C_;
      int j = this.spr_u203C_.length;
      int k = sprmuha.spr_u00A7_ - this.spr_u2031_;
      int i2 = i;

      label30:
      while (i2 <= k) {
         int i1 = sprmvha.spr_u2593__u21C6__uFEFF__u2014_/* $VF was: spr▓⇆﻿— */(charsequence, i, j);
         int j1 = j - 1;

         for (int l1 = i1; l1 > 0; l1 = i1) {
            int l;
            if ((l = Character.codePointBefore(charsequence, i + i1)) != aint[j1]) {
               int k1 = Math.max(j1 + 1 - ((sprswha)this).spr_u201D_[l & 127], ((sprswha)this).spr_u2031_[j1]);
               i2 = i += sprmvha.spr_u2593__u21C6__uFEFF__u2014_/* $VF was: spr▓⇆﻿— */(charsequence, i, k1);
               continue label30;
            }

            j1--;
            i1 -= Character.charCount(l);
         }

         sprmuha.spr_u203C_ = i;
         if (((sprboha)this).spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i + this.spr_u2031_, charsequence)) {
            sprmuha.spr_u203C_ = i;
            sprmuha.spr_u00AE_[0] = sprmuha.spr_u203C_;
            sprmuha.spr_u00AE_[1] = sprmuha.spr_u2122_;
            return true;
         }

         i2 = i += sprmvha.spr_u2593__u21C6__uFEFF__u2014_/* $VF was: spr▓⇆﻿— */(charsequence, i, 1);
      }

      sprmuha.spr_u2022_ = true;
      return false;
   }

   public sprpqha(int[] aint, int[] aint1, int[] aint2, sprboha sprboha) {
      super(aint, aint1, aint2, sprboha);
      int[] aint3 = this.spr_u203C_;
      int i = this.spr_u203C_.length;

      int j;
      for (int l = j = 0; l < i; l = j) {
         int k = aint3[j];
         j++;
         this.spr_u2031_ = this.spr_u2031_ + Character.charCount(k);
      }
   }
}
