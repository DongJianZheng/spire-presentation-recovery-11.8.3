package com.spire.presentation.packages;

import java.util.Iterator;

public final class sprinda extends sprvrx<sprsnda> {
   private int spr_u2031_;

   public sprdz<String> spr_u2542__u2019_/* $VF was: spr╂’ */() {
      sprvrx sprvrx = new sprvrx(this.size());
      Iterator iterator;
      Iterator iterator1 = iterator = this.iterator();

      while (iterator1.hasNext()) {
         sprsnda sprsnda = (sprsnda)iterator.next();
         iterator1 = iterator;
         sprvrx.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprsnda.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
      }

      return sprvrx;
   }

   public int spr_u2586__u2521_/* $VF was: spr▆┡ */(String s) {
      int i = 0;

      Iterator iterator;
      for (Iterator iterator1 = iterator = this.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         sprsnda sprsnda = (sprsnda)iterator.next();
         if (sprraia.spr_u2589__u222B__uFEFF__u2014_/* $VF was: spr▉∫﻿— */(s, sprsnda.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()) == 0) {
            return i;
         }

         i++;
      }

      return -1;
   }

   public sprsnda spr_u2595__u215C_/* $VF was: spr▕⅜ */(short i) {
      int j;
      return (j = this.spr_u252A__u215D_/* $VF was: spr┪⅝ */((short)i)) == -1 ? null : this.spr_u232C__u00A9_/* $VF was: spr⌬© */(j);
   }

   public sprsnda spr_u2243__u253B_/* $VF was: spr≃┻ */(String s) {
      int i;
      return (i = this.spr_u2586__u2521_/* $VF was: spr▆┡ */(s)) == -1 ? null : this.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
   }

   public sprinda(int i) {
      switch (i) {
         case -1073741824:
         case 48:
         case 192:

            this.spr_u2031_ = i;
            return;
         case 12:
         default:
            throw new sprmmia(sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("n5H.K+T)O>_{H>X.I2O\"\u001b+I4O4X4W{O\"K>\u0015"));
      }
   }

   public int spr_u252A__u215D_/* $VF was: spr┪⅝ */(short i) {
      int j = 0;

      Iterator iterator;
      for (Iterator iterator1 = iterator = this.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         if (((sprsnda)iterator.next()).spr_u2539__u2531_/* $VF was: spr┹┱ */() == i) {
            return j;
         }

         j++;
      }

      return -1;
   }

   public void spr_u322B__u20E1__u215D_/* $VF was: spr㈫⃡⅝ */(short i, String s, int j, int k, int l, boolean i1, boolean j1, byte k1, byte l1, short i2, byte j2, byte k2) {
      switch (this.spr_u2031_) {
         case -1073741824:
         case 192:

            this.spr_u3028__u00AC_/* $VF was: spr〨¬ */(new sprfmda((short)i, s, j, k, l, (boolean)i1, (boolean)j1, (byte)k1, (byte)l1, (short)i2, (byte)j2, (byte)k2));
            return;
         case 48:
            this.spr_u3028__u00AC_/* $VF was: spr〨¬ */(new sprtgda((short)i, s, j, k, l, (boolean)i1, (boolean)j1, (byte)k1, (byte)l1, (short)i2, (byte)j2, (byte)k2));
      }
   }
}
