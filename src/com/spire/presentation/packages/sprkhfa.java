package com.spire.presentation.packages;

public class sprkhfa {
   private final sprvsea spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_ = 0;
   private int spr_u2031_;

   public void spr_u00AE__u2503_/* $VF was: spr®┃ */(byte i) {
      this.spr_u201D_++;
      this.spr_u2026_.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)i);
   }

   public void spr_u253B__u201C__uFEFF__u2014_/* $VF was: spr┻“﻿— */(int i, int j) {
      if (j != 0) {
         if (this.spr_u203C_ > 16 - j) {
            this.spr_u2031_ = spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2031_, 8) + (i << this.spr_u203C_), 9);
            this.spr_u2022__u00AE_/* $VF was: spr•® */(this.spr_u2031_);
            this.spr_u2031_ = spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(i >> 16 - this.spr_u203C_, 9), 6);
            this.spr_u203C_ += j - 16;
         } else {
            this.spr_u2031_ = spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2031_, 8) | i << this.spr_u203C_, 9);
            this.spr_u203C_ += j;
         }
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3;
      int k1 = (2 ^ 5) << 4 ^ 5;
      int l1 = (3 ^ 5) << 3 ^ 4;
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

   public void spr_u222D__u00AE_/* $VF was: spr∭® */() {
      sprkhfa sprkhfa;
      if (this.spr_u203C_ > 8) {
         sprkhfa = this;
         this.spr_u2022__u00AE_/* $VF was: spr•® */(this.spr_u2031_);
      } else {
         if (this.spr_u203C_ > 0) {
            this.spr_u00AE__u2503_/* $VF was: spr®┃ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(this.spr_u2031_, 8));
         }

         sprkhfa = this;
      }

      sprkhfa.spr_u2031_ = 0;
      this.spr_u203C_ = 0;
   }

   public void spr_u2022__u00AE_/* $VF was: spr•® */(int i) {
      int j;
      int k = j = spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(i, 8) & spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(65535, 8), 9);
      this.spr_u00AE__u2503_/* $VF was: spr®┃ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(j, 8) & 0xFF, 9));
      this.spr_u00AE__u2503_/* $VF was: spr®┃ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(k, 8) >> 8, 9));
   }

   public sprkhfa(sprvsea sprvsea) {
      this.spr_u2026_ = sprvsea;
      this.spr_u203C_ = 0;
   }
}
