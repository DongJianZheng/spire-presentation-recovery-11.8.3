package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprlfd implements sprmf {
   @Override
   public String spr_u2544_/* $VF was: spr╄ */() {
      return sprwmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("QpF");
   }

   @Override
   public int spr_u2581_/* $VF was: spr▁ */(byte[] abyte) throws sprpjd {
      byte b0 = abyte[abyte.length - 1];
      int i;
      int j = i = abyte.length - 1;

      while (j > 0 && abyte[i - 1] == b0) {
         j = --i;
      }

      return abyte.length - i;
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
}
