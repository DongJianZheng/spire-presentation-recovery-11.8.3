package com.spire.presentation.packages;

public final class sprsmea {
   private final int[] spr_u203C_;
   private static final long spr_u201D_ = 506832829L;
   private final int spr_u2031_;

   public int spr_u2501__u2013_/* $VF was: spr━– */(int i) {
      return this.spr_u203C_[i];
   }

   public sprsmea(int i) {
      sprdhea.spr_u322D__u20DF__u2122_/* $VF was: spr㈭⃟™ */(i > 0, sprftfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("`?{\u001ca*{~e+{*(`(n"));
      int j = 1 << i;
      int[] aint = new int[j];
      boolean flag = true;
      this.spr_u203C_ = aint;
      this.spr_u2031_ = 32 - i;
   }

   public int spr_u25A0__u2120_/* $VF was: spr■℠ */(int i) {
      return spr_u257A__u2120_/* $VF was: spr╺℠ */(i, this.spr_u2031_);
   }

   public void spr_u21C7__u2522_/* $VF was: spr⇇┢ */(int i, int j) {
      this.spr_u203C_[i] = j;
   }

   public void spr_u2543__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr╃﻿—﻿— */(int i) {
      this.spr_u203C_[this.spr_u25A0__u2120_/* $VF was: spr■℠ */(i)] = i;
   }

   private static int spr_u257A__u2120_(int arg0, int arg1) {
      long recoveredValue0 = (long)(arg0);
      long recoveredValue1 = (recoveredValue0 * 506832829L);
      long recoveredValue2 = (recoveredValue1 & 4294967295L);
      long recoveredValue3 = (recoveredValue2 >> arg1);
      int recoveredValue4 = (int)(recoveredValue3);
      return (int)(recoveredValue4);
   }
}
