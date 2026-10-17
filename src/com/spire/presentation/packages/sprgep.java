package com.spire.presentation.packages;

@sprtea
public class sprgep {
   private sprgep spr_u201D_;
   private int spr_u2031_;

   @sprtea
   public sprgep spr_u215A__u2506_/* $VF was: spr⅚┆ */() {
      return this.spr_u201D_;
   }

   @sprtea
   public sprgep(int i, sprgep sprgep) {
      this.spr_u2031_ = i;
      this.spr_u201D_ = sprgep;
   }

   @sprtea
   public int spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() {
      return this.spr_u2031_;
   }

   @sprtea
   public void spr_u2557__u2526_/* $VF was: spr╗┦ */(sprgep sprgep) {
      this.spr_u201D_ = sprgep;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int l1 = 5 << 4 ^ (2 ^ 5) << 1;
      int i2 = 3 << 3;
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
   public void spr_u2512__u222F_/* $VF was: spr┒∯ */(int i) {
      this.spr_u2031_ = i;
   }
}
