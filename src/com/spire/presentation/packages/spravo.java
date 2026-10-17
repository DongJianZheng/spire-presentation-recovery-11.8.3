package com.spire.presentation.packages;

@sprtea
public abstract class spravo {
   private sprajp spr_u2031_;

   public abstract String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();

   @sprtea
   public void spr_u222C__u251E_/* $VF was: spr∬┞ */(sprujo sprujo) {
      sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2509__u2502_/* $VF was: spr┉│ */(this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u257B__u00A7_/* $VF was: spr╻§ */() & 4294967295L, 0);
      this.spr_u25A5__u2525_/* $VF was: spr▥┥ */(sprujo);
   }

   public abstract void spr_u25A5__u2525_/* $VF was: spr▥┥ */(sprujo sprujo);

   public long spr_u222E__u251E_/* $VF was: spr∮┞ */() {
      return this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 1;
      int l1 = 4 << 4 ^ 3 << 2 ^ 1;
      int i2 = 4 << 4 ^ 2 << 2 ^ 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   @sprtea
   public void spr_u251C__u2525_/* $VF was: spr├┥ */(sprajp sprajp) {
      this.spr_u2031_ = sprajp;
   }

   @sprtea
   public sprajp spr_u2530__u2122_/* $VF was: spr┰™ */() {
      return this.spr_u2031_;
   }
}
