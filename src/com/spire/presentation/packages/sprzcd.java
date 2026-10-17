package com.spire.presentation.packages;

import com.spire.presentation.TextHighLightingOptions;
import java.security.SecureRandom;

public class sprzcd implements sprmf {
   @Override
   public int spr_u253B__uFEFF__u2014_/* $VF was: spr┻﻿— */(byte[] abyte, int i) {
      int j = abyte.length - i;

      for (int k = i; k < abyte.length; k = i) {
         abyte[i++] = 0;
      }

      return j;
   }

   @Override
   public String spr_u2544_/* $VF was: spr╄ */() {
      return TextHighLightingOptions.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\u0002\u0015\b%\u001e\u0013\u0002");
   }

   @Override
   public int spr_u2581_/* $VF was: spr▁ */(byte[] abyte) throws sprpjd {
      int i;
      int j = i = abyte.length;

      while (true) {
         if (j <= 0) {
            break;
         }

         if (abyte[i - 1] != 0) {
            break;
         }

         j = --i;
      }

      return abyte.length - i;
   }

   @Override
   public void spr_u2578_/* $VF was: spr╸ */(SecureRandom securerandom) throws IllegalArgumentException {
   }
}
