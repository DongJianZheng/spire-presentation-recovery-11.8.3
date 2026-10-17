package com.spire.presentation.packages;

import java.awt.image.Raster;
import java.awt.image.WritableRaster;

public final class sproiea implements sprpca {
   private final byte spr_u201D_;
   private final Raster spr_u2031_;

   @Override
   public void spr_u253B__u2018_/* $VF was: spr┻‘ */(WritableRaster writableraster) {
      int i = writableraster.getWidth();
      int j = writableraster.getHeight();
      byte[] abyte4 = new byte[4];
      int j3 = 1;
      byte[] abyte = abyte4;
      writableraster.getDataElements(0, 0, abyte);
      abyte[3] += -1;
      writableraster.setDataElements(0, 0, abyte);
      abyte4 = new byte[4];
      j3 = 1;
      byte[] abyte1 = abyte4;
      abyte4 = new byte[4];
      j3 = 1;
      byte[] abyte2 = abyte4;
      abyte4 = new byte[4];
      j3 = 1;
      byte[] abyte3 = abyte4;
      int k = 1;

      for (int i3 = k; i3 < i; i3 = k) {
         writableraster.getDataElements(k, 0, abyte);
         writableraster.getDataElements(k - 1, 0, abyte1);
         j3 = k;
         spr_u2500__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr─﻿—﻿— */(abyte, abyte1);
         k++;
         writableraster.setDataElements(j3, 0, abyte);
      }

      for (int j2 = k = 1; j2 < j; j2 = k) {
         writableraster.getDataElements(0, k, abyte);
         writableraster.getDataElements(0, k - 1, abyte1);
         spr_u2500__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr─﻿—﻿— */(abyte, abyte1);
         writableraster.setDataElements(0, k++, abyte);
      }

      int l;
      for (int k2 = k = 1; k2 < j; k2 = ++k) {
         for (int l2 = l = 1; l2 < i; l2 = l) {
            int i1 = this.spr_u2031_.getSample(l >> this.spr_u201D_, k >> this.spr_u201D_, 1);
            writableraster.getDataElements(l, k, abyte);
            int j1 = l - 1;
            int k1 = k - 1;
            int l1 = l == i - 1 ? 0 : l + 1;
            int i2 = l == i - 1 ? k : k1;
            WritableRaster writableraster1;
            switch (i1) {
               case 0:

                  abyte[3] += -1;
                  writableraster1 = writableraster;
                  break;
               case 1:
                  writableraster1 = writableraster;
                  writableraster.getDataElements(j1, k, abyte1);
                  spr_u2500__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr─﻿—﻿— */(abyte, abyte1);
                  break;
               case 2:
                  writableraster1 = writableraster;
                  writableraster.getDataElements(l, k1, abyte1);
                  spr_u2500__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr─﻿—﻿— */(abyte, abyte1);
                  break;
               case 3:
                  writableraster1 = writableraster;
                  writableraster.getDataElements(l1, i2, abyte1);
                  spr_u2500__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr─﻿—﻿— */(abyte, abyte1);
                  break;
               case 4:
                  writableraster1 = writableraster;
                  writableraster.getDataElements(j1, k1, abyte1);
                  spr_u2500__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr─﻿—﻿— */(abyte, abyte1);
                  break;
               case 5:
                  writableraster1 = writableraster;
                  writableraster.getDataElements(j1, k, abyte1);
                  writableraster.getDataElements(l1, i2, abyte2);
                  spr_u222C__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr∬﻿—﻿— */(abyte1, abyte2);
                  writableraster.getDataElements(l, k1, abyte2);
                  spr_u222C__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr∬﻿—﻿— */(abyte1, abyte2);
                  spr_u2500__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr─﻿—﻿— */(abyte, abyte1);
                  break;
               case 6:
                  writableraster1 = writableraster;
                  writableraster.getDataElements(j1, k, abyte1);
                  writableraster.getDataElements(j1, k1, abyte2);
                  spr_u222C__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr∬﻿—﻿— */(abyte1, abyte2);
                  spr_u2500__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr─﻿—﻿— */(abyte, abyte1);
                  break;
               case 7:
                  writableraster1 = writableraster;
                  writableraster.getDataElements(j1, k, abyte1);
                  writableraster.getDataElements(l, k1, abyte2);
                  spr_u222C__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr∬﻿—﻿— */(abyte1, abyte2);
                  spr_u2500__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr─﻿—﻿— */(abyte, abyte1);
                  break;
               case 8:
                  writableraster1 = writableraster;
                  writableraster.getDataElements(j1, k1, abyte1);
                  writableraster.getDataElements(l, k1, abyte2);
                  spr_u222C__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr∬﻿—﻿— */(abyte1, abyte2);
                  spr_u2500__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr─﻿—﻿— */(abyte, abyte1);
                  break;
               case 9:
                  writableraster1 = writableraster;
                  writableraster.getDataElements(l, k1, abyte1);
                  writableraster.getDataElements(l1, i2, abyte2);
                  spr_u222C__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr∬﻿—﻿— */(abyte1, abyte2);
                  spr_u2500__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr─﻿—﻿— */(abyte, abyte1);
                  break;
               case 10:
                  writableraster1 = writableraster;
                  writableraster.getDataElements(j1, k, abyte1);
                  writableraster.getDataElements(j1, k1, abyte2);
                  spr_u222C__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr∬﻿—﻿— */(abyte1, abyte2);
                  writableraster.getDataElements(l, k1, abyte2);
                  writableraster.getDataElements(l1, i2, abyte3);
                  spr_u222C__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr∬﻿—﻿— */(abyte2, abyte3);
                  spr_u222C__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr∬﻿—﻿— */(abyte1, abyte2);
                  spr_u2500__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr─﻿—﻿— */(abyte, abyte1);
                  break;
               case 11:
                  writableraster1 = writableraster;
                  writableraster.getDataElements(j1, k, abyte1);
                  writableraster.getDataElements(l, k1, abyte2);
                  writableraster.getDataElements(j1, k1, abyte3);
                  spr_u2500__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr─﻿—﻿— */(abyte, spr_u253E__u2120_/* $VF was: spr┾℠ */(abyte1, abyte2, abyte3));
                  break;
               case 12:
                  writableraster1 = writableraster;
                  writableraster.getDataElements(j1, k, abyte1);
                  writableraster.getDataElements(l, k1, abyte2);
                  writableraster.getDataElements(j1, k1, abyte3);
                  spr_u233C__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌼﻿—﻿— */(abyte1, abyte2, abyte3);
                  spr_u2500__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr─﻿—﻿— */(abyte, abyte1);
                  break;
               case 13:
                  writableraster.getDataElements(j1, k, abyte1);
                  writableraster.getDataElements(l, k1, abyte2);
                  spr_u222C__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr∬﻿—﻿— */(abyte1, abyte2);
                  writableraster.getDataElements(j1, k1, abyte2);
                  spr_u2506__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┆﻿—﻿— */(abyte1, abyte2);
                  spr_u2500__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr─﻿—﻿— */(abyte, abyte1);
               default:
                  writableraster1 = writableraster;
            }

            writableraster1.setDataElements(l++, k, abyte);
         }
      }
   }

   public sproiea(Raster raster, byte i) {
      this.spr_u2031_ = raster;
      this.spr_u201D_ = (byte)i;
   }

   private static void spr_u2500__uFEFF__u2014__uFEFF__u2014_(byte[] arg0, byte[] arg1) {
      arg0[0] += arg1[0];
      arg0[1] += arg1[1];
      arg0[2] += arg1[2];
      arg0[3] += arg1[3];
   }

   private static void spr_u222C__uFEFF__u2014__uFEFF__u2014_(byte[] arg0, byte[] arg1) {
      arg0[0] = (byte)(((arg0[0] & 255) + (arg1[0] & 255)) / 2);
      arg0[1] = (byte)(((arg0[1] & 255) + (arg1[1] & 255)) / 2);
      arg0[2] = (byte)(((arg0[2] & 255) + (arg1[2] & 255)) / 2);
      arg0[3] = (byte)(((arg0[3] & 255) + (arg1[3] & 255)) / 2);
   }

   private static void spr_u233C__uFEFF__u2014__uFEFF__u2014_(byte[] arg0, byte[] arg1, byte[] arg2) {
      byte recoveredValue0 = arg0[0];
      byte recoveredValue1 = arg1[0];
      byte recoveredValue2 = arg2[0];
      int recoveredValue3 = com.spire.presentation.packages.sproiea.spr_u251E__uFEFF__u2014__uFEFF__u2014_((byte)(recoveredValue0), (byte)(recoveredValue1), (byte)(recoveredValue2));
      int recoveredValue4 = com.spire.presentation.packages.sproiea.spr_u2579__u2120_((int)(recoveredValue3));
      byte recoveredValue5 = (byte)(recoveredValue4);
      arg0[0] = recoveredValue5;
      byte recoveredValue7 = arg0[1];
      byte recoveredValue8 = arg1[1];
      byte recoveredValue9 = arg2[1];
      int recoveredValue10 = com.spire.presentation.packages.sproiea.spr_u251E__uFEFF__u2014__uFEFF__u2014_((byte)(recoveredValue7), (byte)(recoveredValue8), (byte)(recoveredValue9));
      int recoveredValue11 = com.spire.presentation.packages.sproiea.spr_u2579__u2120_((int)(recoveredValue10));
      byte recoveredValue12 = (byte)(recoveredValue11);
      arg0[1] = recoveredValue12;
      byte recoveredValue14 = arg0[2];
      byte recoveredValue15 = arg1[2];
      byte recoveredValue16 = arg2[2];
      int recoveredValue17 = com.spire.presentation.packages.sproiea.spr_u251E__uFEFF__u2014__uFEFF__u2014_((byte)(recoveredValue14), (byte)(recoveredValue15), (byte)(recoveredValue16));
      int recoveredValue18 = com.spire.presentation.packages.sproiea.spr_u2579__u2120_((int)(recoveredValue17));
      byte recoveredValue19 = (byte)(recoveredValue18);
      arg0[2] = recoveredValue19;
      byte recoveredValue21 = arg0[3];
      byte recoveredValue22 = arg1[3];
      byte recoveredValue23 = arg2[3];
      int recoveredValue24 = com.spire.presentation.packages.sproiea.spr_u251E__uFEFF__u2014__uFEFF__u2014_((byte)(recoveredValue21), (byte)(recoveredValue22), (byte)(recoveredValue23));
      int recoveredValue25 = com.spire.presentation.packages.sproiea.spr_u2579__u2120_((int)(recoveredValue24));
      byte recoveredValue26 = (byte)(recoveredValue25);
      arg0[3] = recoveredValue26;
      return;
   }

   private static void spr_u2506__uFEFF__u2014__uFEFF__u2014_(byte[] arg0, byte[] arg1) {
      byte recoveredValue0 = arg0[0];
      byte recoveredValue1 = arg1[0];
      int recoveredValue2 = com.spire.presentation.packages.sproiea.spr_u2550__u2120_((byte)(recoveredValue0), (byte)(recoveredValue1));
      int recoveredValue3 = com.spire.presentation.packages.sproiea.spr_u2579__u2120_((int)(recoveredValue2));
      byte recoveredValue4 = (byte)(recoveredValue3);
      arg0[0] = recoveredValue4;
      byte recoveredValue6 = arg0[1];
      byte recoveredValue7 = arg1[1];
      int recoveredValue8 = com.spire.presentation.packages.sproiea.spr_u2550__u2120_((byte)(recoveredValue6), (byte)(recoveredValue7));
      int recoveredValue9 = com.spire.presentation.packages.sproiea.spr_u2579__u2120_((int)(recoveredValue8));
      byte recoveredValue10 = (byte)(recoveredValue9);
      arg0[1] = recoveredValue10;
      byte recoveredValue12 = arg0[2];
      byte recoveredValue13 = arg1[2];
      int recoveredValue14 = com.spire.presentation.packages.sproiea.spr_u2550__u2120_((byte)(recoveredValue12), (byte)(recoveredValue13));
      int recoveredValue15 = com.spire.presentation.packages.sproiea.spr_u2579__u2120_((int)(recoveredValue14));
      byte recoveredValue16 = (byte)(recoveredValue15);
      arg0[2] = recoveredValue16;
      byte recoveredValue18 = arg0[3];
      byte recoveredValue19 = arg1[3];
      int recoveredValue20 = com.spire.presentation.packages.sproiea.spr_u2550__u2120_((byte)(recoveredValue18), (byte)(recoveredValue19));
      int recoveredValue21 = com.spire.presentation.packages.sproiea.spr_u2579__u2120_((int)(recoveredValue20));
      byte recoveredValue22 = (byte)(recoveredValue21);
      arg0[3] = recoveredValue22;
      return;
   }

   private static int spr_u251E__uFEFF__u2014__uFEFF__u2014_(byte arg0, byte arg1, byte arg2) {
      int recoveredValue0 = (arg0 & 255);
      int recoveredValue1 = (arg1 & 255);
      int recoveredValue2 = (recoveredValue0 + recoveredValue1);
      int recoveredValue3 = (arg2 & 255);
      int recoveredValue4 = (recoveredValue2 - recoveredValue3);
      return (int)(recoveredValue4);
   }

   private static int spr_u2550__u2120_(byte arg0, byte arg1) {
      int recoveredValue0 = (arg0 & 255);
      int recoveredValue1 = (arg0 & 255);
      int recoveredValue2 = (arg1 & 255);
      int recoveredValue3 = (recoveredValue1 - recoveredValue2);
      int recoveredValue4 = (recoveredValue3 / 2);
      int recoveredValue5 = (recoveredValue0 + recoveredValue4);
      return (int)(recoveredValue5);
   }

   private static int spr_u2579__u2120_(int arg0) {
      int recoveredValue0 = java.lang.Math.min((int)(arg0), (int)(255));
      int recoveredValue1 = java.lang.Math.max((int)(0), (int)(recoveredValue0));
      return (int)(recoveredValue1);
   }

   private static byte[] spr_u253E__u2120_(byte[] arg0, byte[] arg1, byte[] arg2) {
      byte recoveredValue0 = arg0[3];
      byte recoveredValue1 = arg1[3];
      byte recoveredValue2 = arg2[3];
      int recoveredValue3 = com.spire.presentation.packages.sproiea.spr_u251E__uFEFF__u2014__uFEFF__u2014_((byte)(recoveredValue0), (byte)(recoveredValue1), (byte)(recoveredValue2));
      int recoveredValue4 = recoveredValue3;
      byte recoveredValue5 = arg0[0];
      byte recoveredValue6 = arg1[0];
      byte recoveredValue7 = arg2[0];
      int recoveredValue8 = com.spire.presentation.packages.sproiea.spr_u251E__uFEFF__u2014__uFEFF__u2014_((byte)(recoveredValue5), (byte)(recoveredValue6), (byte)(recoveredValue7));
      int recoveredValue9 = recoveredValue8;
      byte recoveredValue10 = arg0[1];
      byte recoveredValue11 = arg1[1];
      byte recoveredValue12 = arg2[1];
      int recoveredValue13 = com.spire.presentation.packages.sproiea.spr_u251E__uFEFF__u2014__uFEFF__u2014_((byte)(recoveredValue10), (byte)(recoveredValue11), (byte)(recoveredValue12));
      int recoveredValue14 = recoveredValue13;
      byte recoveredValue15 = arg0[2];
      byte recoveredValue16 = arg1[2];
      byte recoveredValue17 = arg2[2];
      int recoveredValue18 = com.spire.presentation.packages.sproiea.spr_u251E__uFEFF__u2014__uFEFF__u2014_((byte)(recoveredValue15), (byte)(recoveredValue16), (byte)(recoveredValue17));
      int recoveredValue19 = recoveredValue18;
      int recoveredValue20 = com.spire.presentation.packages.sproiea.spr_u215E__u2120_((byte[])(arg0), (int)(recoveredValue4), (int)(recoveredValue9), (int)(recoveredValue14), (int)(recoveredValue19));
      int recoveredValue21 = recoveredValue20;
      int recoveredValue22 = com.spire.presentation.packages.sproiea.spr_u215E__u2120_((byte[])(arg1), (int)(recoveredValue4), (int)(recoveredValue9), (int)(recoveredValue14), (int)(recoveredValue19));
      int recoveredValue23 = recoveredValue22;
      if (recoveredValue21 >= recoveredValue23) {
         return (byte[])(arg1);
      } else {
         return (byte[])(arg0);
      }
   }

   private static int spr_u215E__u2120_(byte[] arg0, int arg1, int arg2, int arg3, int arg4) {
      byte recoveredValue0 = arg0[3];
      int recoveredValue1 = (recoveredValue0 & 255);
      int recoveredValue2 = (arg1 - recoveredValue1);
      int recoveredValue3 = java.lang.Math.abs((int)(recoveredValue2));
      byte recoveredValue4 = arg0[0];
      int recoveredValue5 = (recoveredValue4 & 255);
      int recoveredValue6 = (arg2 - recoveredValue5);
      int recoveredValue7 = java.lang.Math.abs((int)(recoveredValue6));
      int recoveredValue8 = (recoveredValue3 + recoveredValue7);
      byte recoveredValue9 = arg0[1];
      int recoveredValue10 = (recoveredValue9 & 255);
      int recoveredValue11 = (arg3 - recoveredValue10);
      int recoveredValue12 = java.lang.Math.abs((int)(recoveredValue11));
      int recoveredValue13 = (recoveredValue8 + recoveredValue12);
      byte recoveredValue14 = arg0[2];
      int recoveredValue15 = (recoveredValue14 & 255);
      int recoveredValue16 = (arg4 - recoveredValue15);
      int recoveredValue17 = java.lang.Math.abs((int)(recoveredValue16));
      int recoveredValue18 = (recoveredValue13 + recoveredValue17);
      return (int)(recoveredValue18);
   }
}
