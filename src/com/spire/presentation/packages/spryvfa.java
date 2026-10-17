package com.spire.presentation.packages;

public final class spryvfa extends sprshfa {
   private final boolean spr_u2031_ = this.spr_u2026_ == this.spr_u00A9_;

   @Override
   public void spr_u250B__u201C__uFEFF__u2014_/* $VF was: spr┋“﻿— */(byte[] abyte, int i, int j, int k, int l, byte[] abyte1, int i1, int j1) {
      int k1 = (j + k * this.spr_u2018_ - 1) / 8;
      int l1 = j / 8;
      boolean flag = this.spr_u2031_ && l > 1 && l1 == 0 && k1 == this.spr_u203C_;
      if (flag) {
         System.arraycopy(abyte, i, abyte1, i1, j1 * l);
      } else {
         int i2 = k1 - l1 + 1;
         int j2 = i;

         int k2;
         for (int l2 = k2 = 0; l2 < l; l2 = k2) {
            System.arraycopy(abyte, j2, abyte1, k2 * j1 + i1, i2);
            k2++;
            j2 += this.spr_u00A9_;
         }
      }
   }

   public spryvfa(int i, int j, int k, sprcrfa sprcrfa, int l, sprkmfa sprkmfa) {
      super(i, j, k, sprkmfa, sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), sprkmfa, l);
   }
}
