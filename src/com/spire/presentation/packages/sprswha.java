package com.spire.presentation.packages;

public class sprswha extends sprboha {
   public int[] spr_u203C_;
   public int[] spr_u201D_;
   public int[] spr_u2031_;

   public sprswha(int[] aint, int[] aint1, int[] aint2, sprboha sprboha) {
      this.spr_u203C_ = aint;
      this.spr_u201D_ = aint1;
      this.spr_u2031_ = aint2;
      super.spr_u2031_ = sprboha;
   }

   public static sprboha spr_u2546__u21C7__uFEFF__u2014_/* $VF was: spr╆⇇﻿— */(sprboha sprboha) {
      if (!(sprboha instanceof sprgtha)) {
         return sprboha;
      }

      int[] aint = ((sprgtha)sprboha).spr_u2031_;
      int i;
      if ((i = ((sprgtha)sprboha).spr_u2031_.length) < 4) {
         return sprboha;
      }

      int[] aint3 = new int[128];
      int j2 = 1;
      int[] aint1 = aint3;
      aint3 = new int[i];
      j2 = 1;
      int[] aint2 = aint3;

      int j;
      for (int l = j = 0; l < i; l = j) {
         int i2 = aint[j] & 127;
         j2 = j + 1;
         j++;
         aint1[i2] = j2;
      }

      label42:
      for (int i1 = j = i; i1 > 0; i1 = --j) {
         int k;
         for (int j1 = k = i - 1; j1 >= j; j1 = k) {
            if (aint[k] != aint[k - j]) {
               continue label42;
            }

            int l1 = k - 1;
            k--;
            aint2[l1] = j;
         }

         for (int k1 = k; k1 > 0; k1 = k) {
            aint2[--k] = j;
         }
      }

      aint2[i - 1] = 1;
      return new sprswha(aint, aint1, aint2, sprboha.spr_u2031_);
   }

   @Override
   public boolean spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha sprtlha) {
      sprtlha.spr_u2031_ = sprtlha.spr_u2031_ + this.spr_u203C_.length;
      sprtlha.spr_u203C_ = false;
      return super.spr_u2031_.spr_uFE3B__u21C7__uFEFF__u2014_/* $VF was: spr︻⇇﻿— */(sprtlha);
   }

   @Override
   public boolean spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha sprmuha, int i, CharSequence charsequence) {
      int[] aint = this.spr_u203C_;
      int j = this.spr_u203C_.length;
      int k = sprmuha.spr_u00A7_ - j;
      int j1 = i;

      label30:
      while (j1 <= k) {
         int l;
         for (int i1 = l = j - 1; i1 >= 0; i1 = --l) {
            char c0;
            if ((c0 = charsequence.charAt(i + l)) != aint[l]) {
               j1 = i += Math.max(l + 1 - this.spr_u201D_[c0 & 127], this.spr_u2031_[l]);
               continue label30;
            }
         }

         sprmuha.spr_u203C_ = i;
         if (((sprboha)this).spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, i + j, charsequence)) {
            sprmuha.spr_u203C_ = i;
            sprmuha.spr_u00AE_[0] = sprmuha.spr_u203C_;
            sprmuha.spr_u00AE_[1] = sprmuha.spr_u2122_;
            return true;
         }

         j1 = ++i;
      }

      sprmuha.spr_u2022_ = true;
      return false;
   }
}
