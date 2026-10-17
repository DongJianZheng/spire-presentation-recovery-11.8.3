package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprizd {
   public byte[] spr_u250D__u21AE_/* $VF was: spr┍↮ */(BigInteger biginteger, int i) {
      byte[] abyte = biginteger.toByteArray();
      if (i < abyte.length) {
         byte[] abyte3 = new byte[i];
         boolean flag = true;
         byte[] abyte2 = abyte3;
         System.arraycopy(abyte, abyte.length - abyte2.length, abyte2, 0, abyte2.length);
         return abyte2;
      } else if (i > abyte.length) {
         byte[] abyte4 = new byte[i];
         boolean flag1 = true;
         byte[] abyte1 = abyte4;
         System.arraycopy(abyte, 0, abyte1, abyte1.length - abyte.length, abyte.length);
         return abyte1;
      } else {
         return abyte;
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 2 ^ 5;
      int l1 = (2 ^ 5) << 3 ^ 1;
      int i2 = (2 ^ 5) << 3 ^ 5;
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

   public int spr_u2243__u21C7_/* $VF was: spr≃⇇ */(sprpib sprpib) {
      return (sprpib.spr_u2588_/* $VF was: spr█ */() + 7) / 8;
   }

   public int spr_u2326__u21AE_/* $VF was: spr⌦↮ */(sprwtb sprwtb) {
      return (sprwtb.spr_u2588_/* $VF was: spr█ */() + 7) / 8;
   }
}
