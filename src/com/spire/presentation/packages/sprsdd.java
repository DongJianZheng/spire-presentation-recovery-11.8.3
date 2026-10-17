package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprsdd implements sprmf {
   public SecureRandom spr_u2031_;

   @Override
   public int spr_u2581_/* $VF was: spr▁ */(byte[] abyte) throws sprpjd {
      int i;
      if ((i = abyte[abyte.length - 1] & 255) > abyte.length) {
         throw new sprpjd(sprybo.spr_u2156__u201C_/* $VF was: spr⅖“ */("v<b}d1i>m}e2t/s-r8b"));
      } else {
         return i;
      }
   }

   @Override
   public String spr_u2544_/* $VF was: spr╄ */() {
      return sprtno.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003A\u0005#z#x$g ");
   }

   @Override
   public void spr_u2578_/* $VF was: spr╸ */(SecureRandom securerandom) throws IllegalArgumentException {
      if (securerandom != null) {
         this.spr_u2031_ = securerandom;
      } else {
         this.spr_u2031_ = new SecureRandom();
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
