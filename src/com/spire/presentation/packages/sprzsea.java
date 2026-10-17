package com.spire.presentation.packages;

public class sprzsea {
   private final sprtyo<Integer, sprjpa> spr_u2031_;

   public sprjpa spr_u2109__u00A7__uFEFF__u2014_/* $VF was: spr℉§﻿— */(sprgffa sprgffa) {
      return this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprgffa.spr_u2539__u2018_/* $VF was: spr┹‘ */() & 255);
   }

   public sprzsea(sprgffa[] asprgffa, int i, int j) {
      super();
      int l = 0;
      this.spr_u2031_ = new sprtyo<>();

      for (int k = 0; l < asprgffa.length; l = ++k) {
         sprgffa sprgffa;
         if (((sprgffa = asprgffa[k]).spr_u2507__u2046_/* $VF was: spr┇⁆ */() & 255) == i && (sprgffa.spr_u2154__u06E9_/* $VF was: spr⅔۩ */() & 255) == j) {
            this.spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprgffa.spr_u2539__u2018_/* $VF was: spr┹‘ */() & 255, new sprvvea());
         } else if ((sprgffa.spr_u2507__u2046_/* $VF was: spr┇⁆ */() & 255) * 2 == i && (sprgffa.spr_u2154__u06E9_/* $VF was: spr⅔۩ */() & 255) == j) {
            this.spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprgffa.spr_u2539__u2018_/* $VF was: spr┹‘ */() & 255, new sprrnea(sprgffa, k));
         } else if ((sprgffa.spr_u2507__u2046_/* $VF was: spr┇⁆ */() & 255) * 2 == i && (sprgffa.spr_u2154__u06E9_/* $VF was: spr⅔۩ */() & 255) * 2 == j) {
            this.spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprgffa.spr_u2539__u2018_/* $VF was: spr┹‘ */() & 255, new sprhqea(sprgffa, k));
         } else if (i % (sprgffa.spr_u2507__u2046_/* $VF was: spr┇⁆ */() & 255) == 0 && j % (sprgffa.spr_u2154__u06E9_/* $VF was: spr⅔۩ */() & 255) == 0) {
            this.spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprgffa.spr_u2539__u2018_/* $VF was: spr┹‘ */() & 255, new sprwnea(sprgffa, k, i, j));
         }
      }
   }
}
