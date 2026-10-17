package com.spire.presentation.packages;

public abstract class sprzbda extends spreen {
   private boolean spr_u2031_;

   @Override
   public final long spr_u2031__u2013_/* $VF was: spr‱– */() {
      throw new sprmmia();
   }

   @Override
   public final void spr_u25CF__u2501_/* $VF was: spr●━ */(long i) {
      throw new sprmmia();
   }

   @Override
   public final boolean spr_u2046__u2502_/* $VF was: spr⁆│ */() {
      return false;
   }

   @Override
   public final void spr_u215F__u00A9_/* $VF was: spr⅟© */(byte[] abyte, int i, int j) {
      throw new sprmmia();
   }

   @Override
   public final void spr_u222D__u00AE_/* $VF was: spr∭® */() {
   }

   @Override
   public final long spr_u2509__u2502_/* $VF was: spr┉│ */(long i, int j) {
      throw new sprmmia();
   }

   @Override
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      this.spr_u2031_ = true;
   }

   @Override
   public final void spr_u215C__u2501_/* $VF was: spr⅜━ */(long i) {
      throw new sprmmia();
   }

   @Override
   public final boolean spr_u201D__u2502_/* $VF was: spr”│ */() {
      return false;
   }

   @Override
   public final long spr_u25A6_/* $VF was: spr▦ */() {
      throw new sprmmia();
   }

   @Override
   public int spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) {
      int k = i;

      try {
         int l = i + j;

         int i1;
         while (k < l && (i1 = this.spr_u2501__u00A9_/* $VF was: spr━© */()) != -1) {
            int j1 = k;
            Integer integer = i1;
            k++;
            abyte[j1] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(integer, 9);
         }
      } catch (sprwdda sprwdda) {
         if (k == i) {
            throw sprwdda;
         }
      }

      return k - i;
   }

   @Override
   public final boolean spr_u251D__u2502_/* $VF was: spr┝│ */() {
      return !this.spr_u2031_;
   }
}
