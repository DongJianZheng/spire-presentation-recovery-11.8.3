package com.spire.presentation.packages;

public class sprcmfa {
   private double spr_u201D_;
   private double spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 3 << 1;
      int k1 = (2 ^ 5) << 4 ^ 5;
      int l1 = 3 ^ 5;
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

   public void spr_u258E__u2122__uFEFF__u2014_/* $VF was: spr▎™﻿— */(double d0) {
      this.spr_u2031_ = d0;
   }

   public double spr_u2026__u2513_/* $VF was: spr…┓ */() {
      return this.spr_u201D_;
   }

   public void spr_u257C__u00A7__uFEFF__u2014_/* $VF was: spr╼§﻿— */(double d0) {
      this.spr_u201D_ = d0;
   }

   public double spr_u2544__u250F_/* $VF was: spr╄┏ */() {
      return this.spr_u2031_;
   }

   public sprcmfa() {
   }

   public sprcmfa(double d0, double d1) {
      this.spr_u201D_ = d0;
      this.spr_u2031_ = d1;
   }
}
