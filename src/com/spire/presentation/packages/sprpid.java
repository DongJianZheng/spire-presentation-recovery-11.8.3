package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprpid implements sprmf {
   public SecureRandom spr_u2031_ = null;

   @Override
   public String spr_u2544_/* $VF was: spr╄ */() {
      return sprogb.spr_u2156__u201C_/* $VF was: spr⅖“ */("Mh;c&");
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
   public void spr_u2578_/* $VF was: spr╸ */(SecureRandom securerandom) throws IllegalArgumentException {
      this.spr_u2031_ = securerandom;
   }

   @Override
   public int spr_u2581_/* $VF was: spr▁ */(byte[] abyte) throws sprpjd {
      int i;
      if ((i = abyte[abyte.length - 1] & 255) > abyte.length) {
         throw new sprpjd(sprnwj.spr_u2156__u201C_/* $VF was: spr⅖“ */("c,wmq!|.xmp\"a?f=g(w"));
      } else {
         return i;
      }
   }
}
