package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprqjm {
   public int spr_u21C6__u2501_/* $VF was: spr⇆━ */(sprlsh sprlsh) {
      return (sprlsh.spr_u2588_/* $VF was: spr█ */() + 7) / 8;
   }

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

   public int spr_u254B__u2500_/* $VF was: spr╋─ */(sprgxh sprgxh) {
      return (sprgxh.spr_u2588_/* $VF was: spr█ */() + 7) / 8;
   }
}
