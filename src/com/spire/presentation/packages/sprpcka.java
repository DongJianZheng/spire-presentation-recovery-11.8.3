package com.spire.presentation.packages;

public class sprpcka {
   private sprjgka spr_u203C_;
   private String spr_u201D_;
   private String spr_u2031_;

   public void spr_u224B__u244A__uFEFF__u2014_/* $VF was: spr≋⑊﻿— */(sprjgka sprjgka) {
      this.spr_u203C_ = sprjgka;
   }

   public String spr_u201D_/* $VF was: spr” */() {
      return this.spr_u201D_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }

   public void spr_u2503__u00AC_/* $VF was: spr┃¬ */(String s) {
      this.spr_u2031_ = s;
   }

   public void spr_u254B__u250E_/* $VF was: spr╋┎ */(String s) {
      this.spr_u201D_ = s;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 3 ^ 1;
      int l1 = 2 << 3 ^ 2;
      int i2 = (2 ^ 5) << 3 ^ 5;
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

   public sprjgka spr_u2542__u2449__uFEFF__u2014_/* $VF was: spr╂⑉﻿— */() {
      return this.spr_u203C_;
   }
}
