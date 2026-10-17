package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprdsd implements sprmn {
   private int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   @Override
   public void spr_u322F__u20E0_/* $VF was: spr㈯⃠ */(sprcud sprcud, sprcyd sprcyd) throws sprrrd {
      sprcud.spr_u246B__u21A0_/* $VF was: spr⑫↠ */(sprtie.spr_u2022_);
      sprcud.spr_u246B__u21A0_/* $VF was: spr⑫↠ */(sprtie.spr_u232C_);
      if (!sprcud.spr_u2102__u21A1_/* $VF was: sprℂ↡ */() && !sprvsd.spr_u2555__u21A0_/* $VF was: spr╕↠ */(sprcyd)) {
         this.spr_u203C_ = this.spr_u2545__u21A1_/* $VF was: spr╅↡ */(this.spr_u203C_);
         this.spr_u201D_ = this.spr_u2545__u21A1_/* $VF was: spr╅↡ */(this.spr_u201D_);
         this.spr_u2031_ = this.spr_u2545__u21A1_/* $VF was: spr╅↡ */(this.spr_u2031_);
         sprtje sprtje;
         if ((sprtje = com.spire.presentation.packages.sprtje.spr_u2521__u201C_/* $VF was: spr┡“ */(sprcyd.spr_u25A1__u201D_/* $VF was: spr□” */())) != null) {
            BigInteger biginteger;
            if ((biginteger = sprtje.spr_u2592__u21AE_/* $VF was: spr▒↮ */()) != null && biginteger.intValue() < this.spr_u203C_) {
               this.spr_u203C_ = biginteger.intValue();
            }

            BigInteger biginteger1;
            if ((biginteger1 = sprtje.spr_u2590__u21AE_/* $VF was: spr▐↮ */()) != null && biginteger1.intValue() < this.spr_u201D_) {
               this.spr_u201D_ = biginteger1.intValue();
            }
         }

         sprtie sprtie;
         int i;
         if ((sprtie = sprcyd.spr_u2530__u201D_/* $VF was: spr┰” */(com.spire.presentation.packages.sprtie.spr_u232C_)) != null
            && (i = sprooe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprtie.spr_u251E__u21AE_/* $VF was: spr┞↮ */()).spr_u2540_/* $VF was: spr╀ */().intValue()) < this.spr_u2031_) {
            this.spr_u2031_ = i;
         }
      }
   }

   @Override
   public void spr_u2579_/* $VF was: spr╹ */(sprrj sprrj) {
      sprdsd sprdsd = (sprdsd)sprrj;
   }

   public sprdsd(int i, boolean j, boolean k, boolean l) {
      boolean flag;
      if (j) {
         flag = (boolean)k;
         this.spr_u203C_ = 0;
      } else {
         this.spr_u203C_ = i + 1;
         flag = (boolean)k;
      }

      if (flag) {
         flag = (boolean)l;
         this.spr_u2031_ = 0;
      } else {
         this.spr_u2031_ = i + 1;
         flag = (boolean)l;
      }

      if (flag) {
         this.spr_u201D_ = 0;
      } else {
         this.spr_u201D_ = i + 1;
      }
   }

   @Override
   public sprrj spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return new sprdsd(0);
   }

   public sprdsd(int i) {
      this(i, false, false, false);
   }

   private int spr_u2545__u21A1_(int arg0) {
      return arg0 != 0 ? arg0 - 1 : 0;
   }
}
