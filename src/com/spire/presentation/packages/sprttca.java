package com.spire.presentation.packages;

public class sprttca extends sprytca {
   private boolean spr_u2031_;

   @Override
   public void spr_u250C__u215C_/* $VF was: spr┌⅜ */(sprtuca sprtuca, char i, char j) {
      this.spr_u203C__u215C_/* $VF was: spr‼⅜ */(sprtuca, Character.toCodePoint((char)i, (char)j));
   }

   @Override
   public void spr_u203C__u215C_/* $VF was: spr‼⅜ */(sprtuca sprtuca, int i) {
      if (this.spr_u2031_) {
         sprtuca.spr_u25A0__u215B_/* $VF was: spr■⅛ */((byte)(i >> 24));
         sprtuca.spr_u25A0__u215B_/* $VF was: spr■⅛ */((byte)(i >> 16));
         sprtuca.spr_u25A0__u215B_/* $VF was: spr■⅛ */((byte)(i >> 8));
         sprtuca.spr_u25A0__u215B_/* $VF was: spr■⅛ */((byte)i);
      } else {
         sprtuca.spr_u25A0__u215B_/* $VF was: spr■⅛ */((byte)i);
         sprtuca.spr_u25A0__u215B_/* $VF was: spr■⅛ */((byte)(i >> 8));
         sprtuca.spr_u25A0__u215B_/* $VF was: spr■⅛ */((byte)(i >> 16));
         sprtuca.spr_u25A0__u215B_/* $VF was: spr■⅛ */((byte)(i >> 24));
      }
   }

   @Override
   public int spr_u21A1__u215B_/* $VF was: spr↡⅛ */(int i) {
      return (i + 1) * 4;
   }

   public sprttca(boolean i, sprwko sprwko) {
      super(sprwko);
      this.spr_u2031_ = (boolean)i;
   }

   @Override
   public int spr_u251D__u2018_/* $VF was: spr┝‘ */(char[] achar, int i, int j, boolean k) {
      byte b0 = 0;
      int l = i + j;

      int i1;
      for (int j1 = i1 = i; j1 < l; j1 = ++i1) {
         if (sprmbka.spr_u2109__u252A_/* $VF was: spr℉┪ */(achar[i1])
            && i1 + 1 < achar.length
            && sprmbka.spr_u2522__u2447__uFEFF__u2014_/* $VF was: spr┢⑇﻿— */(achar[i1])
            && sprmbka.spr_u2578__u2446__uFEFF__u2014_/* $VF was: spr╸⑆﻿— */(achar[i1 + 1])) {
            i1++;
         }

         b0 += 4;
      }

      return b0;
   }
}
