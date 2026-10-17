package com.spire.presentation.packages;

@sprtea
public class sprfym {
   private static final int spr_u203C_ = 76;
   private int spr_u201D_;
   private String spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 3 ^ 2;
      int l1 = (3 ^ 5) << 4 ^ 5;
      int i2 = (2 ^ 5) << 4 ^ 2 << 2 ^ 3;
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

   public boolean spr_u21A0__u2507_/* $VF was: spr↠┇ */() {
      return this.spr_u201D_ >= this.spr_u2031_.length();
   }

   public static String spr_u21A1__u2507_/* $VF was: spr↡┇ */(byte[] abyte, String s) {
      sprfym sprfym = new sprfym(abyte, 0, abyte.length);
      StringBuilder stringbuilder;
      StringBuilder stringbuilder1 = stringbuilder = new StringBuilder();

      while (true) {
         sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder1, sprfym.spr_u215A__u2506_/* $VF was: spr⅚┆ */());
         if (sprfym.spr_u21A0__u2507_/* $VF was: spr↠┇ */()) {
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, s);
            return stringbuilder.toString();
         }

         stringbuilder1 = stringbuilder;
         sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, s);
      }
   }

   public sprfym(byte[] abyte, int i, int j) {
      this.spr_u2031_ = sprpkja.spr_uFE3C__u2021_/* $VF was: spr︼‡ */(abyte, i, j);
   }

   public String spr_u215A__u2506_/* $VF was: spr⅚┆ */() {
      int i = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(76, this.spr_u2031_.length() - this.spr_u201D_);
      String s = this.spr_u2031_.substring(this.spr_u201D_, this.spr_u201D_ + i);
      this.spr_u201D_ += i;
      return s;
   }
}
