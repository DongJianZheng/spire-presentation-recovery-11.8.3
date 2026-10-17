package com.spire.presentation.packages;

public class sprrsq {
   private String spr_u203C_;
   private Object spr_u201D_;
   private sprjkq spr_u2031_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u203C_;
   }

   public sprjkq spr_u2585__u252F_/* $VF was: spr▅┯ */() {
      return this.spr_u2031_;
   }

   public void spr_u25CF__u252F_/* $VF was: spr●┯ */(Object object) {
      this.spr_u201D_ = object;
   }

   public void spr_u257B__u252F_/* $VF was: spr╻┯ */(sprjkq sprjkq) {
      this.spr_u2031_ = sprjkq;
   }

   public Object spr_u201D__u252F_/* $VF was: spr”┯ */() {
      return this.spr_u201D_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 3 ^ 1;
      int k1 = 5 << 4 ^ 2 ^ 5;
      int l1 = 2 << 3 ^ 4;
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

   public void spr_u2503__u00AC_/* $VF was: spr┃¬ */(String s) {
      this.spr_u203C_ = s;
   }
}
