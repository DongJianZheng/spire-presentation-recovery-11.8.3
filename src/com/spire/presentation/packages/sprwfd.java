package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprwfd implements sprmf {
   @Override
   public int spr_u253B__uFEFF__u2014_/* $VF was: spr┻﻿— */(byte[] abyte, int i) {
      byte b0 = (byte)(abyte.length - i);

      for (int j = i; j < abyte.length; j = i) {
         abyte[i++] = b0;
      }

      return b0;
   }

   @Override
   public String spr_u2544_/* $VF was: spr╄ */() {
      return "PKCS7";
   }

   @Override
   public void spr_u2578_/* $VF was: spr╸ */(SecureRandom securerandom) throws IllegalArgumentException {
   }

   @Override
   public int spr_u2581_/* $VF was: spr▁ */(byte[] abyte) throws sprpjd {
      int i;
      if ((i = abyte[abyte.length - 1] & 255) <= abyte.length && i != 0) {
         int j;
         for (int k = j = 1; k <= i; k = ++j) {
            if (abyte[abyte.length - j] != i) {
               throw new sprpjd(sprqufa.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\r;L=\u00000\u000f4L<\u0003-\u001e*\u001c+\t;"));
            }
         }

         return i;
      } else {
         throw new sprpjd(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\u0014&U \u0019-\u0016)U!\u001a0\u00077\u00056\u0010&"));
      }
   }
}
