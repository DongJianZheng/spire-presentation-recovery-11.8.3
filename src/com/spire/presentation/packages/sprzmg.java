package com.spire.presentation.packages;

import java.io.IOException;

public class sprzmg {
   private final sprtpl spr_u201D_;
   private final sprtwg spr_u2031_;

   public sprtwg spr_u233C__u2326_/* $VF was: spr⌼⌦ */() {
      return this.spr_u2031_;
   }

   public sprzmg(byte[] abyte) throws IOException {
      sprrzm sprrzm = new sprrzm(abyte);
      this.spr_u201D_ = new sprtpl(sprrzm.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */().spr_u2018_/* $VF was: spr‘ */());
      sprxgf sprxgf;
      if ((sprxgf = sprrzm.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()) != null) {
         this.spr_u2031_ = new sprtwg(sprxgf.spr_u2018_/* $VF was: spr‘ */());
      } else {
         this.spr_u2031_ = null;
      }
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return sproze.spr_u2339__u2021_/* $VF was: spr⌹‡ */(this.spr_u201D_.spr_u2018_/* $VF was: spr‘ */(), this.spr_u2031_.spr_u2502__u232B_/* $VF was: spr│⌫ */().spr_u2018_/* $VF was: spr‘ */());
   }

   public sprtpl spr_u2551__u2326_/* $VF was: spr║⌦ */() {
      return this.spr_u201D_;
   }

   public sprzmg(sprtpl sprtpl, sprtwg sprtwg) {
      this.spr_u201D_ = sprtpl;
      this.spr_u2031_ = sprtwg;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ (3 ^ 5) << 1;
      int l1 = 1 << 3 ^ 5;
      int i2 = 5 << 4 ^ 1 << 1;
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
}
