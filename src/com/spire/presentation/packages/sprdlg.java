package com.spire.presentation.packages;

public class sprdlg {
   private final sprtpl[] spr_u201D_;
   private final sprcom spr_u2031_;

   public sprtpl spr_u2023__uFEFF__u2014_/* $VF was: spr‣﻿— */() {
      return this.spr_u201D_[0];
   }

   public sprdlg(sprcom sprcom, sprtpl sprtpl) {
this(sprcom, new sprtpl[]{sprtpl});
   }

   public sprcom spr_u2508__u203B_/* $VF was: spr┈※ */() {
      return this.spr_u2031_;
   }

   public sprdlg(sprcom sprcom, sprtpl[] asprtpl) {
      this.spr_u2031_ = sprcom;
      sprtpl[] asprtpl1 = new sprtpl[asprtpl.length];
      boolean flag = true;
      this.spr_u201D_ = asprtpl1;
      System.arraycopy(asprtpl, 0, this.spr_u201D_, 0, asprtpl.length);
   }

   public sprtpl[] spr_u2586__u2031_/* $VF was: spr▆‱ */() {
      sprtpl[] asprtpl1 = new sprtpl[this.spr_u201D_.length];
      boolean flag = true;
      sprtpl[] asprtpl = asprtpl1;
      System.arraycopy(this.spr_u201D_, 0, asprtpl, 0, asprtpl.length);
      return asprtpl;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 ^ 5;
      int l1 = (2 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int i2 = 2 << 3 ^ 2;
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

   public spryil spr_u3004__u2327_/* $VF was: spr〄⌧ */() {
      return new sprdjl(this.spr_u201D_[0].spr_u2022_/* $VF was: spr• */(), this.spr_u201D_[0].spr_u00AC_/* $VF was: spr¬ */(), this.spr_u2509__u21A0_/* $VF was: spr┉↠ */());
   }

   private byte[] spr_u2509__u21A0_() {
      com.spire.presentation.packages.sprtpl[] recoveredValue0 = this.spr_u201D_;
      com.spire.presentation.packages.sprtpl recoveredValue1 = recoveredValue0[0];
      com.spire.presentation.packages.sprhgm recoveredValue2 = ((com.spire.presentation.packages.sprtpl)(recoveredValue1)).spr_u25A1__u201D_();
      com.spire.presentation.packages.sprvim recoveredValue3 = com.spire.presentation.packages.sprvim.spr_u2122__u222C_((com.spire.presentation.packages.sprhgm)(recoveredValue2));
      com.spire.presentation.packages.sprvim recoveredValue4 = recoveredValue3;
      if (recoveredValue3 != null) {
         byte[] recoveredValue5 = ((com.spire.presentation.packages.sprvim)(recoveredValue4)).spr_u2589__u201C_();
         return (byte[])(recoveredValue5);
      } else {
         return (byte[])(null);
      }
   }
}
