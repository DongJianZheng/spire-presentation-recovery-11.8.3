package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprwqk implements sprcs {
   public SecureRandom spr_u2031_ = null;

   @Override
   public int spr_u2581_/* $VF was: spr▁ */(byte[] abyte) throws sprull {
      int i = abyte[abyte.length - 1] & 255;
      if ((abyte.length - i | i - 1) >> 31 != 0) {
         throw new sprull(sprmcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("kA\u007f\u0000yLtCp\u0000xOiRnPoE\u007f"));
      } else {
         return i;
      }
   }

   @Override
   public int spr_u253B__uFEFF__u2014_/* $VF was: spr┻﻿— */(byte[] abyte, int i) {
      byte b0 = (byte)(abyte.length - i);

      for (int j = i; j < abyte.length - 1; j = ++i) {
         if (this.spr_u2031_ == null) {
            abyte[i] = 0;
         } else {
            abyte[i] = (byte)this.spr_u2031_.nextInt();
         }
      }

      abyte[i] = b0;
      return b0;
   }

   @Override
   public String spr_u2544_/* $VF was: spr╄ */() {
      return sprrzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\u001fl\u0014q");
   }

   @Override
   public void spr_u2578_/* $VF was: spr╸ */(SecureRandom securerandom) throws IllegalArgumentException {
      this.spr_u2031_ = securerandom;
   }
}
