package com.spire.presentation.packages;

import java.awt.image.BufferedImage;
import java.awt.image.ColorConvertOp;
import java.awt.image.IndexColorModel;

public class sprxmea {
   public static BufferedImage spr_u224B__u00AC__uFEFF__u2014_/* $VF was: spr≋¬﻿— */(BufferedImage bufferedimage) {
      BufferedImage bufferedimage1 = new BufferedImage(bufferedimage.getWidth(), bufferedimage.getHeight(), 2);
      new ColorConvertOp(bufferedimage.getColorModel().getColorSpace(), bufferedimage1.getColorModel().getColorSpace(), null)
         .filter(bufferedimage, bufferedimage1);
      return bufferedimage1;
   }

   public static BufferedImage spr_u2153__u00AC__uFEFF__u2014_/* $VF was: spr⅓¬﻿— */(BufferedImage bufferedimage) {
      BufferedImage bufferedimage1 = new BufferedImage(bufferedimage.getWidth(), bufferedimage.getHeight(), 1);
      new ColorConvertOp(bufferedimage.getColorModel().getColorSpace(), bufferedimage1.getColorModel().getColorSpace(), null)
         .filter(bufferedimage, bufferedimage1);
      return bufferedimage1;
   }

   public static BufferedImage spr_u2031__u00A9__uFEFF__u2014_/* $VF was: spr‱©﻿— */(BufferedImage bufferedimage) {
      byte[] abyte1 = new byte[2];
      boolean flag = true;
      abyte1[0] = 0;
      abyte1[1] = -1;
      byte[] abyte2 = new byte[2];
      boolean flag1 = true;
      abyte2[0] = 0;
      abyte2[1] = -1;
      byte[] abyte = new byte[2];
      boolean flag2 = true;
      abyte[0] = 0;
      abyte[1] = -1;
      IndexColorModel indexcolormodel = new IndexColorModel(1, 2, abyte1, abyte2, abyte);
      BufferedImage bufferedimage1 = new BufferedImage(bufferedimage.getWidth(), bufferedimage.getHeight(), 12, indexcolormodel);
      new ColorConvertOp(bufferedimage.getColorModel().getColorSpace(), bufferedimage1.getColorModel().getColorSpace(), null)
         .filter(bufferedimage, bufferedimage1);
      return bufferedimage1;
   }

   public static BufferedImage spr_u2517__u00A9__uFEFF__u2014_/* $VF was: spr┗©﻿— */(BufferedImage bufferedimage) {
      BufferedImage bufferedimage1 = new BufferedImage(bufferedimage.getWidth(), bufferedimage.getHeight(), 13);
      new ColorConvertOp(bufferedimage.getColorModel().getColorSpace(), bufferedimage1.getColorModel().getColorSpace(), null)
         .filter(bufferedimage, bufferedimage1);
      return bufferedimage1;
   }

   public static BufferedImage spr_u2584__u00AC__uFEFF__u2014_/* $VF was: spr▄¬﻿— */(BufferedImage bufferedimage, int[] aint) {
      IndexColorModel indexcolormodel = new IndexColorModel(4, aint.length, aint, 0, false, 1, 0);
      BufferedImage bufferedimage1 = new BufferedImage(bufferedimage.getWidth(), bufferedimage.getHeight(), 12, indexcolormodel);
      new ColorConvertOp(bufferedimage.getColorModel().getColorSpace(), bufferedimage1.getColorModel().getColorSpace(), null)
         .filter(bufferedimage, bufferedimage1);
      return bufferedimage1;
   }

   public static BufferedImage spr_u2020__u00A9__uFEFF__u2014_/* $VF was: spr†©﻿— */(BufferedImage bufferedimage) {
      int[] aint1 = new int[16];
      boolean flag = true;
      aint1[0] = 0;
      aint1[1] = 8388608;
      aint1[2] = 32768;
      aint1[3] = 8421376;
      aint1[4] = 128;
      aint1[5] = 8388736;
      aint1[6] = 32896;
      aint1[7] = 8421504;
      aint1[8] = 12632256;
      aint1[9] = 16711680;
      aint1[10] = 65280;
      aint1[11] = 16776960;
      aint1[12] = 255;
      aint1[13] = 16711935;
      aint1[14] = 65535;
      aint1[15] = 16777215;
      int[] aint = aint1;
      return spr_u2584__u00AC__uFEFF__u2014_/* $VF was: spr▄¬﻿— */(bufferedimage, aint);
   }
}
