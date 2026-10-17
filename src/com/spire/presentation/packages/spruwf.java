package com.spire.presentation.packages;

import java.security.SecureRandom;

public class spruwf {
   public final sprepk spr_u203C_;
   public boolean spr_u201D_ = false;
   public final SecureRandom spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 4;
      int k1 = 4 << 4 ^ (3 ^ 5) << 1;
      int l1 = 5 << 3 ^ 2 ^ 5;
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

   public spruwf(sprddm sprddm, byte[] abyte, byte[] abyte1, SecureRandom securerandom) {
      this.spr_u203C_ = new sprepk(sprddm, abyte, abyte1);
      this.spr_u2031_ = securerandom;
   }

   public static com.spire.presentation.packages.spryye spr_u215B__u222E_(byte[] arg0) throws java.io.IOException {
      com.spire.presentation.packages.spryye recoveredValue0 = com.spire.presentation.packages.spruwf.spr_u2157__u222F_((byte[])(arg0));
      return recoveredValue0;
   }

   public static byte[] spr_u2581__u222F_(com.spire.presentation.packages.spryye arg0) {
      byte[] recoveredValue0 = com.spire.presentation.packages.spruwf.spr_u2594__u2013_((com.spire.presentation.packages.spryye)(arg0));
      return recoveredValue0;
   }

   private static com.spire.presentation.packages.spryye spr_u2157__u222F_(byte[] arg0) throws java.io.IOException {
      com.spire.presentation.packages.spryye recoveredValue0 = com.spire.presentation.packages.sprhyf.spr_u222D__uFE34_((byte[])(arg0));
      return recoveredValue0;
   }

   private static byte[] spr_u2594__u2013_(com.spire.presentation.packages.spryye arg0) {
      try {
         com.spire.presentation.packages.sprvhm recoveredValue0 = com.spire.presentation.packages.sprrif.spr_u2535__u222F_((com.spire.presentation.packages.spryye)(arg0));
         byte[] recoveredValue1 = ((com.spire.presentation.packages.sprvhm)(recoveredValue0)).spr_u2018_();
         return (byte[])(recoveredValue1);
      } catch (java.io.IOException recoveredValue2) {
         return (byte[])(null);
      }
   }
}
