package com.spire.presentation.packages;

@sprrra
public final class sprldha {
   private int spr_u201D_;
   private int spr_u2031_ = 0;

   public int spr_u21A0__uFE3B__uFEFF__u2014_/* $VF was: spr↠︻﻿— */() {
      return this.spr_u2031_;
   }

   public sprysga spr_u2505__uFE34__uFEFF__u2014_/* $VF was: spr┅︴﻿— */(sprlnga sprlnga) {
      return this.spr_u00A9__uFE34__uFEFF__u2014_/* $VF was: spr©︴﻿— */(sprlnga, new sprysga());
   }

   public void spr_u2531__uFE34__uFEFF__u2014_/* $VF was: spr┱︴﻿— */(int i) {
      this.spr_u201D_ = i;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 1;
      int k1 = (3 ^ 5) << 4 ^ 3;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      int i1 = k;
      byte b0 = 5;

      while (i1 >= 0) {
         j1 = i;
         int l = s.charAt(i);
         i--;
         achar[j1] = (char)(l ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }

   public void spr_u2595__uFE34__uFEFF__u2014_/* $VF was: spr▕︴﻿— */(int i) {
      this.spr_u2031_ = i;
   }

   public int spr_u25CD__uFE34__uFEFF__u2014_/* $VF was: spr◍︴﻿— */() {
      return this.spr_u201D_;
   }

   public sprldha() {
      this.spr_u201D_ = 0;
   }

   public sprysga spr_u00A9__uFE34__uFEFF__u2014_/* $VF was: spr©︴﻿— */(sprlnga sprlnga, sprysga sprysga) {
      boolean flag;
      sprldha sprldha;
      if (this.spr_u2031_ == 1) {
         flag = true;
         sprldha = this;
      } else {
         flag = false;
         sprldha = this;
      }

      return sprwiga.spr_u3027__u2030__uFEFF__u2014_/* $VF was: spr〧‰﻿— */(sprlnga, sprysga, flag, sprldha.spr_u201D_ == 1);
   }
}
