package com.spire.presentation.packages;

public class sprmfka {
   private sproxja spr_u203C_;
   private String spr_u201D_;
   private String spr_u2031_;

   public void spr_u2503__u00AC_/* $VF was: spr┃¬ */(String s) {
      this.spr_u201D_ = s;
   }

   public String spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2031_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   public sproxja spr_u2542__u2449__uFEFF__u2014_/* $VF was: spr╂⑉﻿— */() {
      return this.spr_u203C_;
   }

   public void spr_u254B__u250E_/* $VF was: spr╋┎ */(String s) {
      this.spr_u2031_ = s;
   }

   public void spr_u258B__u2449__uFEFF__u2014_/* $VF was: spr▋⑉﻿— */(sproxja sproxja) {
      this.spr_u203C_ = sproxja;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 3;
      int k1 = (3 ^ 5) << 3 ^ 5;
      int l1 = (2 ^ 5) << 3 ^ 2;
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
}
