package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprmwk implements sprcs {
   @Override
   public void spr_u2578_/* $VF was: spr╸ */(SecureRandom securerandom) throws IllegalArgumentException {
   }

   @Override
   public int spr_u2581_/* $VF was: spr▁ */(byte[] abyte) throws sprull {
      int i = 0;
      int j = -1;

      for (int k = abyte.length; --k >= 0; i -= j) {
         int l = (abyte[k] & 255 ^ 0) - 1 >> 31;
         j &= l;
      }

      return i;
   }

   @Override
   public String spr_u2544_/* $VF was: spr╄ */() {
      return sprnjb.spr_u2156__u201C_/* $VF was: spr⅖“ */(":8\u00122\"$\u00148");
   }

   @Override
   public int spr_u253B__uFEFF__u2014_/* $VF was: spr┻﻿— */(byte[] abyte, int i) {
      int j = abyte.length - i;

      for (int k = i; k < abyte.length; k = i) {
         abyte[i++] = 0;
      }

      return j;
   }
}
