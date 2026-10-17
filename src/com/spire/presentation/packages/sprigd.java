package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprigd implements sprmf {
   @Override
   public String spr_u2544_/* $VF was: spr╄ */() {
      return spramk.spr_u2156__u201C_/* $VF was: spr⅖“ */("dzb\u001e\u0015\u0018\u001b\u0004\u0019");
   }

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
   public int spr_u2581_/* $VF was: spr▁ */(byte[] abyte) throws sprpjd {
      int i;
      int j = i = abyte.length - 1;

      while (j > 0 && abyte[i] == 0) {
         j = --i;
      }

      if (abyte[i] != -128) {
         throw new sprpjd(sprfql.spr_u2156__u201C_/* $VF was: spr⅖“ */("Iw]6[zVuR6ZyKdLfMs]"));
      } else {
         return abyte.length - i;
      }
   }

   @Override
   public void spr_u2578_/* $VF was: spr╸ */(SecureRandom securerandom) throws IllegalArgumentException {
   }
}
