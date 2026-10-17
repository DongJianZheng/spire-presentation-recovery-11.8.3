package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprjuk implements sprcs {
   public SecureRandom spr_u2031_;

   @Override
   public String spr_u2544_/* $VF was: spr╄ */() {
      return sprfbp.spr_u2156__u201C_/* $VF was: spr⅖“ */("TLR.-./)0-");
   }

   @Override
   public void spr_u2578_/* $VF was: spr╸ */(SecureRandom securerandom) throws IllegalArgumentException {
      this.spr_u2031_ = sprybl.spr_u2554__u244A_/* $VF was: spr╔⑊ */(securerandom);
   }

   @Override
   public int spr_u2581_/* $VF was: spr▁ */(byte[] abyte) throws sprull {
      int i = abyte[abyte.length - 1] & 255;
      if ((abyte.length - i | i - 1) >> 31 != 0) {
         throw new sprull(sprlik.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n:\u001e{\u00187\u00158\u0011{\u00194\b)\u000f+\u000e>\u001e"));
      } else {
         return i;
      }
   }

   @Override
   public int spr_u253B__uFEFF__u2014_/* $VF was: spr┻﻿— */(byte[] abyte, int i) {
      byte b0 = (byte)(abyte.length - i);

      for (int j = i; j < abyte.length - 1; j = i) {
         int k = i;
         byte b1 = (byte)this.spr_u2031_.nextInt();
         i++;
         abyte[k] = b1;
      }

      abyte[i] = b0;
      return b0;
   }
}
