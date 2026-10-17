package com.spire.presentation.packages;

@sprtea
public class sprbfp {
   public static byte[] spr_u00AC__u2528_/* $VF was: spr¬┨ */(sprljp sprljp, byte[] abyte) {
      return sprljp.spr_u2520_/* $VF was: spr┠ */(abyte);
   }

   public static byte[] spr_uFE3B__u2528_/* $VF was: spr︻┨ */(byte[] abyte, int i) {
      byte[] abyte2 = new byte[i];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      System.arraycopy(abyte, 0, abyte1, abyte1.length - abyte.length, abyte.length);
      return abyte1;
   }

   public static byte[] spr_u2583__u2520_/* $VF was: spr▃┠ */(byte[] abyte) {
      int i;
      int j = i = 0;

      while (j < abyte.length - 1 && abyte[i] == 0) {
         j = ++i;
      }

      if (i > 0) {
         byte[] abyte2 = new byte[abyte.length - i];
         boolean flag = true;
         byte[] abyte1 = abyte2;
         System.arraycopy(abyte, i, abyte1, 0, abyte1.length);
         return abyte1;
      } else {
         return abyte;
      }
   }
}
