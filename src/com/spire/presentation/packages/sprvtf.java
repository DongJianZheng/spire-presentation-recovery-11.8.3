package com.spire.presentation.packages;

public class sprvtf {
   public static void spr_u257F__u2242_/* $VF was: spr╿≂ */(byte[] abyte, int i, long j, byte[] abyte1, int k) {
      byte[] abyte3 = new byte[8];
      boolean flag = true;
      byte[] abyte2 = abyte3;
      sprwfl sprwfl = new sprwfl(12);
      boolean flag1 = true;
      sprwfl.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, new sprkpk(new sprtpk(abyte1, k, 32), abyte2));
      sprwfl.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, (int)j, abyte, i);
   }

   public static void spr_uFE3C__u2243_/* $VF was: spr︼≃ */(sprptf sprptf, byte[] abyte, int i, byte[] abyte1, sprkyf sprkyf) {
      byte[] abyte3 = new byte[40];
      byte b0 = 1;
      byte[] abyte2 = abyte3;

      int k;
      for (int l = k = 0; l < 32; l = k) {
         int i1 = k;
         b0 = abyte1[k];
         k++;
         abyte2[i1] = b0;
      }

      long j;
      sprpxe.spr_u233E__u2021_/* $VF was: spr⌾‡ */((j = sprkyf.spr_u203C_) | sprkyf.spr_u201D_ << 4 | sprkyf.spr_u2031_ << 59, abyte2, 32);
      sprptf.spr_u2591__u2242_/* $VF was: spr░≂ */(abyte, i, abyte2, abyte2.length);
   }
}
