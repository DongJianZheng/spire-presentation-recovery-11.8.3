package com.spire.presentation.packages;

import java.security.PrivateKey;
import java.security.spec.AlgorithmParameterSpec;

public class spriai implements AlgorithmParameterSpec {
   private final PrivateKey spr_u203C_;
   private final String spr_u201D_;
   private final byte[] spr_u2031_;

   public PrivateKey spr_u25D1__u2042_/* $VF was: spr◑⁂ */() {
      return this.spr_u203C_;
   }

   public String spr_u2593__u233C_/* $VF was: spr▓⌼ */() {
      return this.spr_u201D_;
   }

   public spriai(PrivateKey privatekey, byte[] abyte, String s) {
      this.spr_u203C_ = privatekey;
      this.spr_u2031_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      this.spr_u201D_ = s;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int l1 = 5 << 4 ^ 3 << 2 ^ 1;
      int i2 = 1 << 3 ^ 3;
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

   public byte[] spr_u2525__u2013_/* $VF was: spr┥– */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }
}
