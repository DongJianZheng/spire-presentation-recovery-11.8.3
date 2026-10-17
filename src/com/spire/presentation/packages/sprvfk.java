package com.spire.presentation.packages;

public class sprvfk {
   private final spryfk spr_u201D_;
   private final sprhp spr_u2031_;

   public sprvfk(spryfk spryfk, sprhp sprhp) {
      this.spr_u201D_ = spryfk;
      this.spr_u2031_ = sprhp;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 << 3 ^ 3 ^ 5;
      int l1 = (3 ^ 5) << 3 ^ 4;
      int i2 = 4 << 3 ^ 3 ^ 5;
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

   public boolean spr_u2523__u2446_/* $VF was: spr┣⑆ */() {
      return this.spr_u201D_ != null;
   }

   public Object spr_u3020__uFEFF__u2014_/* $VF was: spr〠﻿— */() {
      return this.spr_u2031_.spr_u3020__uFEFF__u2014_/* $VF was: spr〠﻿— */();
   }

   public spryfk spr_u252E__u2444_/* $VF was: spr┮⑄ */() {
      if (this.spr_u201D_ == null) {
         throw new IllegalStateException(sprrpk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018b9w%i9bjo+tji%'\tT\u0018F>s8n(r>b9U/t:h$t/)"));
      } else {
         return this.spr_u201D_;
      }
   }

   public sprhp spr_u257A__u2444_/* $VF was: spr╺⑄ */() {
      return this.spr_u2031_;
   }
}
