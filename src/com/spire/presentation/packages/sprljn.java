package com.spire.presentation.packages;

@sprtea
public class sprljn {
   private sprphja spr_u201D_;
   private sprgeja spr_u2031_;

   public sprphja spr_u2517__u2508_/* $VF was: spr┗┈ */() {
      return this.spr_u201D_;
   }

   public sprljn(sprgeja sprgeja, sprphja sprphja) {
      this.spr_u2031_ = sprgeja;
      this.spr_u201D_ = sprphja;
   }

   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      return this.spr_u2031_.spr_u250A__u2013_/* $VF was: spr┊– */();
   }

   public sprgeja spr_u2122__u2508_/* $VF was: spr™┈ */() {
      float f = this.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - this.spr_u215B__u2508_/* $VF was: spr⅛┈ */().spr_u2518__u250A_/* $VF was: spr┘┊ */();
      return new sprgeja(this.spr_u2031_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), f, this.spr_u2031_.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u2031_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ (3 ^ 5) << 1;
      int k1 = (2 ^ 5) << 4;
      int l1 = (3 ^ 5) << 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public sprgeja spr_u215B__u2508_/* $VF was: spr⅛┈ */() {
      return this.spr_u2031_;
   }
}
