package com.spire.presentation.packages;

public class sprumk {
   public static byte[] spr_u2526__u2444_/* $VF was: spr┦⑄ */(sprwj sprwj, int i) {
      byte[] abyte2 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte2;
      if (i * 8 <= sprwj.spr_u2243__uFEFF__u2014_/* $VF was: spr≃﻿— */()) {
         System.arraycopy(sprwj.spr_u2557_/* $VF was: spr╗ */(), 0, abyte, 0, abyte.length);
         return abyte;
      }

      int j = sprwj.spr_u2243__uFEFF__u2014_/* $VF was: spr≃﻿— */() / 8;
      int k;
      int l = k = 0;

      while (l < abyte.length) {
         byte[] abyte1;
         int i1;
         if ((abyte1 = sprwj.spr_u2557_/* $VF was: spr╗ */()).length <= abyte.length - k) {
            System.arraycopy(abyte1, 0, abyte, k, abyte1.length);
            i1 = k;
         } else {
            System.arraycopy(abyte1, 0, abyte, k, abyte.length - k);
            i1 = k;
         }

         l = k = i1 + j;
      }

      return abyte;
   }
}
