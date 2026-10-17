package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprerk implements sprcs {
   @Override
   public int spr_u253B__uFEFF__u2014_/* $VF was: spr┻﻿— */(byte[] abyte, int i) {
      int j = abyte.length - i;
      abyte[i++] = -128;

      for (int k = i; k < abyte.length; k = i) {
         abyte[i++] = 0;
      }

      return j;
   }

   @Override
   public void spr_u2578_/* $VF was: spr╸ */(SecureRandom securerandom) throws IllegalArgumentException {
   }

   @Override
   public int spr_u2581_/* $VF was: spr▁ */(byte[] abyte) throws sprull {
      int i = -1;
      int j = -1;
      int k = abyte.length;

      while (--k >= 0) {
         int l;
         int i1 = ((l = abyte[k] & 255) ^ 0) - 1 >> 31;
         int j1 = (l ^ 128) - 1 >> 31;
         i ^= (k ^ i) & j & j1;
         j &= i1;
      }

      if (i < 0) {
         throw new sprull(sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000Q\u0014\u0010\u0012\\\u001fS\u001b\u0010\u0013_\u0002B\u0005@\u0004U\u0014"));
      } else {
         return abyte.length - i;
      }
   }

   @Override
   public String spr_u2544_/* $VF was: spr╄ */() {
      return sprkki.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a<\u001cXk^eBg");
   }
}
