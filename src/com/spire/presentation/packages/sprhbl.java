package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprhbl implements sprcs {
   @Override
   public String spr_u2544_/* $VF was: spr╄ */() {
      return sprjre.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\t\\");
   }

   @Override
   public void spr_u2578_/* $VF was: spr╸ */(SecureRandom securerandom) throws IllegalArgumentException {
   }

   @Override
   public int spr_u253B__uFEFF__u2014_/* $VF was: spr┻﻿— */(byte[] abyte, int i) {
      int j = abyte.length - i;
      byte b0;
      int k;
      if (i > 0) {
         b0 = (byte)((abyte[i - 1] & 1) == 0 ? 255 : 0);
         k = i;
      } else {
         b0 = (byte)((abyte[abyte.length - 1] & 1) == 0 ? 255 : 0);
         k = i;
      }

      while (k < abyte.length) {
         abyte[i++] = b0;
         k = i;
      }

      return j;
   }

   @Override
   public int spr_u2581_/* $VF was: spr▁ */(byte[] abyte) throws sprull {
      int i = abyte.length;
      int j = abyte[--i] & 255;
      int k = 1;

      for (int l = -1; --i >= 0; k -= l) {
         int i1 = (abyte[i] & 255 ^ j) - 1 >> 31;
         l &= i1;
      }

      return k;
   }
}
