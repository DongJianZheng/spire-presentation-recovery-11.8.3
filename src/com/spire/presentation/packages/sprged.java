package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprged {
   private final int spr_u201C_;
   public static final int spr_u2018_ = 2;
   private final SecureRandom spr_u2020_;
   private final int spr_u2026_;
   public static final int spr_u203C_ = 1;
   private final int spr_u201D_;
   private final int spr_u2031_;

   public sprged(int i, int j, int k, SecureRandom securerandom) {
      this(i, j, k, securerandom, -1);
   }

   public int spr_u2328__uFE3B_/* $VF was: spr⌨︻ */() {
      return this.spr_u201D_;
   }

   public sprged(int i, int j, int k, SecureRandom securerandom, int l) {
      this.spr_u2026_ = i;
      this.spr_u2031_ = j;
      this.spr_u201D_ = k;
      this.spr_u201C_ = l;
      this.spr_u2020_ = securerandom;
   }

   public int spr_u2535__uFE3C_/* $VF was: spr┵︼ */() {
      return this.spr_u2026_;
   }

   public int spr_u2444__u00AC_/* $VF was: spr⑄¬ */() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 1;
      int k1 = 3 << 3 ^ 3;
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

   public int spr_u257D__uFE3C_/* $VF was: spr╽︼ */() {
      return this.spr_u201C_;
   }

   public SecureRandom spr_u257D__u2046_/* $VF was: spr╽⁆ */() {
      return this.spr_u2020_;
   }
}
