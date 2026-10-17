package com.spire.presentation.packages;

public class sprsjfa {
   private final sprvffa spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 3;
      int k1 = 4 << 4 ^ 2 << 1;
      int l1 = 4 << 4 ^ (3 ^ 5) << 1;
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

   public void spr_u2507__u00B6__uFEFF__u2014_/* $VF was: spr┇¶﻿— */(int i, int j) {
      if (j == 0) {
         throw new sprcqq(sproci.spr_u2156__u201C_/* $VF was: spr⅖“ */("#{\u0016j\u000f\u007f\u0016/\u0016`Bx\u0010f\u0016jB?Bm\u000b{\u0011"));
      }

      int k = i;
      int l = this.spr_u201D_;
      k &= (1 << j) - 1;
      l += j;
      int j1;
      k = (j1 = k << 24 - l) | this.spr_u2031_;

      for (int k1 = l; k1 >= 8; k1 = l) {
         int i1 = k >> 16 & 0xFF;
         this.spr_u201C__u00B6__uFEFF__u2014_/* $VF was: spr“¶﻿— */((byte)i1);
         if (i1 == 255) {
            this.spr_u201C__u00B6__uFEFF__u2014_/* $VF was: spr“¶﻿— */((byte)0);
         }

         l -= 8;
         k <<= 8;
      }

      this.spr_u2031_ = k;
      this.spr_u201D_ = l;
   }

   public sprvffa spr_u2514__u232C_/* $VF was: spr└⌬ */() {
      return this.spr_u203C_;
   }

   public void spr_u222D__u00AE_/* $VF was: spr∭® */() {
      this.spr_u2507__u00B6__uFEFF__u2014_/* $VF was: spr┇¶﻿— */(127, 7);
      this.spr_u2031_ = 0;
      this.spr_u201D_ = 0;
   }

   public sprsjfa(sprvffa sprvffa) {
      this.spr_u203C_ = sprvffa;
      this.spr_u201D_ = 0;
      this.spr_u2031_ = 0;
   }

   public void spr_u201C__u00B6__uFEFF__u2014_/* $VF was: spr“¶﻿— */(byte i) {
      this.spr_u203C_.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)i);
   }
}
