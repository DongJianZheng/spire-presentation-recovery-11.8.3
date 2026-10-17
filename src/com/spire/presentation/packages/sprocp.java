package com.spire.presentation.packages;


import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprujo;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprzhp;
import java.util.Collections;

@sprtea
public class sprocp extends sprzhp {
   @sprtea
   public int[] spr_u203C_;
   @sprtea
   public int[] spr_u201D_;
   @sprtea
   public int[] spr_u2031_;

   public static sprocp spr_u250D__u2525_/* $VF was: spr┍┥ */(sprujo sprujo) {
      int i;
      int[] aint3 = new int[i = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */()];
      int i1 = 1;
      int[] aint = aint3;
      aint3 = new int[i];
      i1 = 1;
      int[] aint1 = aint3;
      aint3 = new int[i];
      i1 = 1;
      int[] aint2 = aint3;

      int j;
      for (int k = j = 0; k < (i & 65535); k = j) {
         int l = j;
         aint[j] = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
         aint1[j] = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
         i1 = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
         j++;
         aint2[l] = i1;
      }

      sprocp sprocp = new sprocp();
      sprocp.spr_u2031_ = aint;
      sprocp.spr_u203C_ = aint1;
      sprocp.spr_u201D_ = aint2;
      return sprocp;
   }

   @Override
   public int spr_u2520__u2525_/* $VF was: spr┠┥ */(int i) {
      int j;
      j = (j = sprvvja.spr_u2504__u244A__uFEFF__u2014_/* $VF was: spr┄⑊﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u203C_), i)) < 0 ? ~j : j;
      return j < this.spr_u253B__u2525_/* $VF was: spr┻┥ */() && (i & 65535) >= (this.spr_u2031_[j] & 65535) ? (this.spr_u201D_[j] & 65535) + (i & 65535) - (this.spr_u2031_[j] & 65535) : -1;
   }

   @Override
   public Iterable spr_u2546__u2525_/* $VF was: spr╆┥ */() {
      int i;
      for (int k = i = 0; k < this.spr_u253B__u2525_/* $VF was: spr┻┥ */(); k = ++i) {
         int j;
         if (((j = this.spr_u2031_[i]) & 65535) <= (this.spr_u203C_[i] & 65535)) {
            return Collections.singleton(j);
         }
      }

      return null;
   }

   private /* synthetic */ int spr_u253B__u2525_() {
        return this.spr_u2031_.length;
    }
}
