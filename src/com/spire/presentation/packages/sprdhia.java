package com.spire.presentation.packages;


import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.sprgmia;
import com.spire.presentation.packages.sprhcia;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprszca;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprww;
public class sprdhia {
   private spreen spr_u2031_;

   public sprdhia(spreen spreen) {
      this.spr_u2031_ = spreen;
   }

   public sprww spr_u2595__u222F__uFEFF__u2014_/* $VF was: spr▕∯﻿— */() {
      sprwvn sprwvn = new sprwvn();
      sprdhia sprdhia = this;

      while (sprdhia.spr_u2514__u222F__uFEFF__u2014_/* $VF was: spr└∯﻿— */()) {
         int i;
         if ((i = this.spr_u253A__u222F__uFEFF__u2014_/* $VF was: spr┺∯﻿— */()) == -1) {
            return sprwvn;
         }

         this.spr_u253A__u222F__uFEFF__u2014_/* $VF was: spr┺∯﻿— */();
         sprhcia sprhciax = this.spr_u2582__u222E__uFEFF__u2014_/* $VF was: spr▂∮﻿— */();
         sprhcia sprhciax__local22_18 = this.spr_u2582__u222E__uFEFF__u2014_/* $VF was: spr▂∮﻿— */();
         if (!this.spr_u2514__u222F__uFEFF__u2014_/* $VF was: spr└∯﻿— */()) {
            return sprwvn;
         }

         this.spr_u253A__u222F__uFEFF__u2014_/* $VF was: spr┺∯﻿— */();
         this.spr_u258D__u222F__uFEFF__u2014_/* $VF was: spr▍∯﻿— */();
         int j = this.spr_u258D__u222F__uFEFF__u2014_/* $VF was: spr▍∯﻿— */();
         this.spr_u253A__u222F__uFEFF__u2014_/* $VF was: spr┺∯﻿— */();
         this.spr_u253A__u222F__uFEFF__u2014_/* $VF was: spr┺∯﻿— */();
         if (i == 0) {
            sprdhia = this;
         } else {
            byte[] abyte1 = new byte[i];
            boolean flag = true;
            byte[] abyte = abyte1;
            if (this.spr_u2031_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, i) != i) {
               return sprwvn;
            }

            sprwvn.spr_u3028__u00AC_/* $VF was: spr〨¬ */(new sprgmia(sprhciax__local22_18, sprhciax__local22_18, j, abyte));
            sprdhia = this;
         }
      }

      return sprwvn;
   }

   private int spr_u253A__u222F__uFEFF__u2014_() {
      int var1;
      if ((var1 = this.spr_u258D__u222F__uFEFF__u2014_()) == -1) {
         return -1;
      } else {
         int var2;
         return (var2 = this.spr_u258D__u222F__uFEFF__u2014_()) == -1 ? -1 : var1 | var2 << 16;
      }
   }

   private int spr_u258D__u222F__uFEFF__u2014_() {
      int var1;
      if ((var1 = this.spr_u2031_.spr_u2501__u00A9_()) == -1) {
         return -1;
      } else {
         int var2;
         return (var2 = this.spr_u2031_.spr_u2501__u00A9_()) == -1 ? -1 : var1 | var2 << 8;
      }
   }

   private /* synthetic */ sprhcia spr_u2582__u222E__uFEFF__u2014_() {
        int n;
        if ((this.spr_u258D__u222F__uFEFF__u2014_() & 0xFFFF) != 0) {
            int n2 = this.spr_u258D__u222F__uFEFF__u2014_();
            return new sprhcia(n2);
        }
        byte[] byArray = new byte[16];
        int n3 = 0;
        sprdhia sprdhia2 = this;
        while ((n = sprdhia2.spr_u258D__u222F__uFEFF__u2014_()) != 0) {
            if (n3 == byArray.length) {
                byte[] byArray2 = new byte[byArray.length * 2];
                sprvvja.spr_u2026__u2449__uFEFF__u2014_((sprvvja)sprvvja.spr_u2243__u2158_((Object)byArray), (int)0, (sprvvja)sprvvja.spr_u2243__u2158_((Object)byArray2), (int)0, (int)byArray.length);
                byArray = byArray2;
            }
            int n4 = n3;
            byArray[n4] = (byte)(n >> 8);
            n3 += 2;
            byArray[n4 + 1] = (byte)(n & 0xFF);
            sprdhia2 = this;
        }
        return new sprhcia(sprraia.spr_u2159__u21C6__uFEFF__u2014_((char[])sprszca.spr_u2542__u00A9_().spr_u25A5__u215B_(byArray, 0, n3)));
    }

   private boolean spr_u2514__u222F__uFEFF__u2014_() {
      looprecoveredValue0: while (true) {
         com.spire.presentation.packages.spreen recoveredValue1 = ((com.spire.presentation.packages.sprdhia)(this)).spr_u2031_;
         long recoveredValue2 = ((com.spire.presentation.packages.spreen)(recoveredValue1)).spr_u25A6_();
         long recoveredValue3 = (recoveredValue2 % 4L);
         int recoveredValue4 = (recoveredValue3 > 0L ? 1 : recoveredValue3 == 0L ? 0 : -1);
         if (recoveredValue4 == 0) {
            return ((1 & 1) != 0);
         } else {
            int recoveredValue5 = this.spr_u258D__u222F__uFEFF__u2014_();
            if (recoveredValue5 != -1) {
               continue looprecoveredValue0;
            } else {
               return ((0 & 1) != 0);
            }
         }
      }
   }
}
