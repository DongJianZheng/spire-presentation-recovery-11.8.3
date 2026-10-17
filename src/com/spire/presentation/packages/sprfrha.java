package com.spire.presentation.packages;

public class sprfrha extends sprcpha {
   public sprfrha(int[] aint) {
      super(aint);
   }

   public int spr_u2529__u21C7__uFEFF__u2014_/* $VF was: spr┩⇇﻿— */(int i) {
      return sprzwha.spr_u2529__u21C7__uFEFF__u2014_/* $VF was: spr┩⇇﻿— */(i);
   }

   @Override
   public boolean spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha sprmuha, int i, CharSequence charsequence) {
      int[] aint = this.spr_u2031_;
      int j = i;
      int[] aint1 = aint;
      int k = aint.length;

      int l;
      for (int k1 = l = 0; k1 < k; k1 = ++l) {
         int i1 = aint1[l];
         if (j >= sprmuha.spr_u00A7_) {
            sprmuha.spr_u2022_ = true;
            return false;
         }

         int j1 = Character.codePointAt(charsequence, j);
         if (i1 != j1 && i1 != this.spr_u2529__u21C7__uFEFF__u2014_/* $VF was: spr┩⇇﻿— */(j1)) {
            return false;
         }

         if ((j += Character.charCount(j1)) > sprmuha.spr_u00A7_) {
            sprmuha.spr_u2022_ = true;
            return false;
         }
      }

      return ((sprboha)this).spr_u2031_.spr_u201D__u21C6__uFEFF__u2014_/* $VF was: spr”⇆﻿— */(sprmuha, j, charsequence);
   }
}
