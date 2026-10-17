package com.spire.presentation.packages;

import java.security.spec.AlgorithmParameterSpec;

public class sprtci implements AlgorithmParameterSpec {
   private byte[] spr_u2031_;

   public sprtci(byte[] abyte) {
      if (abyte == null) {
         throw new NullPointerException(sprkxy.spr_u2156__u201C_/* $VF was: spr⅖“ */(" Hi_=^ B.\f*M'B&XiN,\f'Y%@"));
      }

      this.spr_u2031_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 2 << 1;
      int k1 = (2 ^ 5) << 3 ^ 2;
      int l1 = 5 << 4 ^ (2 ^ 5) << 1;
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

   public byte[] spr_u2544__u00B6_/* $VF was: spr╄¶ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }
}
