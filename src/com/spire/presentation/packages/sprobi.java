package com.spire.presentation.packages;

import java.security.spec.AlgorithmParameterSpec;

public class sprobi implements AlgorithmParameterSpec {
   private final byte[] spr_u201D_;
   private final byte[] spr_u2031_;

   public sprobi(byte[] abyte) {
      this(abyte, null);
   }

   public byte[] spr_u2578__u222B_/* $VF was: spr╸∫ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   public byte[] spr_u2501__u2031_/* $VF was: spr━‱ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 2 ^ 5;
      int l1 = (2 ^ 5) << 3 ^ 5;
      int i2 = (2 ^ 5) << 4;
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

   public sprobi(byte[] abyte, byte[] abyte1) {
      this.spr_u201D_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      this.spr_u2031_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte1);
   }
}
