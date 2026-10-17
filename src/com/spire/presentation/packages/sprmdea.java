package com.spire.presentation.packages;

import java.awt.image.WritableRaster;

public final class sprmdea implements sprpca {
   @Override
   public void spr_u253B__u2018_/* $VF was: spr┻‘ */(WritableRaster writableraster) {
      int i = writableraster.getWidth();
      int j = writableraster.getHeight();
      byte[] abyte1 = new byte[4];
      int k1 = 1;
      byte[] abyte = abyte1;

      int k;
      int l;
      for (int i1 = k = 0; i1 < j; i1 = ++k) {
         for (int j1 = l = 0; j1 < i; j1 = l) {
            writableraster.getDataElements(l, k, abyte);
            k1 = l;
            spr_u2242__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr≂﻿—﻿— */(abyte);
            l++;
            writableraster.setDataElements(k1, k, abyte);
         }
      }
   }

   private static void spr_u2242__uFEFF__u2014__uFEFF__u2014_(byte[] arg0) {
      byte recoveredValue0 = arg0[0];
      byte recoveredValue1 = arg0[1];
      int recoveredValue2 = (recoveredValue0 + recoveredValue1);
      int recoveredValue3 = (recoveredValue2 & 255);
      byte recoveredValue4 = (byte)(recoveredValue3);
      arg0[0] = recoveredValue4;
      byte recoveredValue6 = arg0[2];
      byte recoveredValue7 = arg0[1];
      int recoveredValue8 = (recoveredValue6 + recoveredValue7);
      int recoveredValue9 = (recoveredValue8 & 255);
      byte recoveredValue10 = (byte)(recoveredValue9);
      arg0[2] = recoveredValue10;
      return;
   }
}
