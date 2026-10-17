package com.spire.presentation.packages;

import java.security.spec.AlgorithmParameterSpec;

/** @deprecated */
public class sprwbf implements AlgorithmParameterSpec {
   private final sprsuf spr_u201D_;
   private final sprgzf spr_u2031_;

   public sprsuf spr_u257B__u222F_/* $VF was: spr╻∯ */() {
      return this.spr_u201D_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 3 ^ 2 ^ 5;
      int l1 = 5 << 4 ^ 3 << 2 ^ 1;
      int i2 = 4 << 4 ^ 1;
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

   public sprgzf spr_u258E__u222F_/* $VF was: spr▎∯ */() {
      return this.spr_u2031_;
   }

   public sprwbf(sprgzf sprgzf, sprsuf sprsuf) {
      this.spr_u2031_ = sprgzf;
      this.spr_u201D_ = sprsuf;
   }
}
