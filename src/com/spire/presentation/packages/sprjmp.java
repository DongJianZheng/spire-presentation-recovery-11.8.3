package com.spire.presentation.packages;

@sprtea
public class sprjmp extends sprbso {
   public sprezo[] spr_u203C_;
   private int spr_u201D_;
   public sprzhp spr_u2031_;

   @Override
   public void spr_u2103__u2525_/* $VF was: spr℃┥ */(sprur sprur, int i, int j) {
      int k = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(i + j, sprur.spr_u2593__u00AC_/* $VF was: spr▓¬ */());

      int l;
      for (int k1 = l = i; k1 < k; k1 = ++l) {
         short short1 = 0;
         short[] ashort1 = new short[1];
         boolean flag = true;
         ashort1[0] = short1;
         short[] ashort = ashort1;
         int i1 = sprur.spr_u2521__u00A9_/* $VF was: spr┡© */(l, ashort);
         short1 = ashort[0];
         int j1;
         if ((j1 = this.spr_u2031_.spr_u2520__u2525_/* $VF was: spr┠┥ */(i1)) > -1) {
            sprezo sprezo = this.spr_u203C_[this.spr_u2440__u00AC_/* $VF was: spr⑀¬ */() == 1 ? 0 : j1];
            sprur.spr_u2120__u00AC_/* $VF was: spr℠¬ */(l, sprezo.spr_u2021_, sprezo.spr_u201C_);
            sprur.spr_u2517__u00AC_/* $VF was: spr┗¬ */(l, sprezo.spr_u2022_, (short)0);
         }
      }
   }

   public sprjmp(sprzhp sprzhp, sprezo sprezo) {
      this.spr_u2328__u251E_/* $VF was: spr⌨┞ */(1);
      this.spr_u2031_ = sprzhp;
      sprezo[] asprezo = new sprezo[1];
      boolean flag = true;
      asprezo[0] = sprezo;
      this.spr_u203C_ = asprezo;
   }

   public int spr_u2440__u00AC_/* $VF was: spr⑀¬ */() {
      return this.spr_u201D_;
   }

   public sprjmp(sprzhp sprzhp, sprezo[] asprezo) {
      this.spr_u2328__u251E_/* $VF was: spr⌨┞ */(2);
      this.spr_u2031_ = sprzhp;
      this.spr_u203C_ = asprezo;
   }

   public void spr_u2328__u251E_/* $VF was: spr⌨┞ */(int i) {
      this.spr_u201D_ = i;
   }
}
