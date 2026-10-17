package com.spire.presentation.packages;

import java.io.IOException;

public class sprjvm {
   private sprlem spr_u201D_;
   private sprju spr_u2031_;

   public sprjvm(sprqp sprqp) throws IOException {
      this.spr_u201D_ = (sprlem)sprqp.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
      this.spr_u2031_ = (sprju)sprqp.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 3 << 1;
      int l1 = 5 << 3 ^ 5;
      int i2 = 4 << 3 ^ 2;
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

   public sprco spr_u2591__u222B_/* $VF was: spr░∫ */(int i) throws IOException {
      return this.spr_u2031_ != null ? sprvan.spr_u2554__u2502_/* $VF was: spr╔│ */(this.spr_u2031_, 0) : null;
   }

   public sprlem spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() {
      return this.spr_u201D_;
   }
}
