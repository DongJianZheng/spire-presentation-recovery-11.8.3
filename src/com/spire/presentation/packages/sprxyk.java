package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprxyk implements sprcs {
   @Override
   public void spr_u2578_/* $VF was: spr╸ */(SecureRandom securerandom) throws IllegalArgumentException {
   }

   @Override
   public String spr_u2544_/* $VF was: spr╄ */() {
      return "PKCS7";
   }

   @Override
   public int spr_u2581_/* $VF was: spr▁ */(byte[] abyte) throws sprull {
      byte b0;
      int i = (b0 = abyte[abyte.length - 1]) & 255;
      int j;
      int k = ((j = abyte.length - i) | i - 1) >> 31;

      int l;
      for (int i1 = l = 0; i1 < abyte.length; i1 = l) {
         int j1 = abyte[l] ^ b0;
         int k1 = ~(l - j >> 31);
         l++;
         k |= j1 & k1;
      }

      if (k != 0) {
         throw new sprull(sprdqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("blv-pa}ny-qb`\u007fg}fhv"));
      } else {
         return i;
      }
   }

   @Override
   public int spr_u253B__uFEFF__u2014_/* $VF was: spr┻﻿— */(byte[] abyte, int i) {
      byte b0 = (byte)(abyte.length - i);

      for (int j = i; j < abyte.length; j = i) {
         abyte[i++] = b0;
      }

      return b0;
   }
}
