package com.spire.presentation.packages;

import java.awt.image.ComponentColorModel;
import java.awt.image.PixelInterleavedSampleModel;
import java.util.Arrays;
import javax.imageio.ImageTypeSpecifier;

public class sprhqfa {
   public static final int spr_u201D_ = 4;
   public static final int[] spr_u2031_;

   public static ImageTypeSpecifier spr_u253B__u201D__uFEFF__u2014_/* $VF was: spr┻”﻿— */() {
      return new ImageTypeSpecifier(new spralfa(), new PixelInterleavedSampleModel(1, 1, 1, 3, 3, spralfa.spr_u2031_));
   }

   public static ImageTypeSpecifier spr_u3020__u201C__uFEFF__u2014_/* $VF was: spr〠“﻿— */(int i, int j) {
      int k;
      byte[] abyte1 = new byte[k = 1 << i];
      boolean flag = true;
      byte[] abyte = abyte1;
      Arrays.fill(abyte, 0, k, (byte)-1);
      abyte[j] = 0;
      abyte1 = spr_u25A5__u201C__uFEFF__u2014_/* $VF was: spr▥“﻿— */(i);
      return ImageTypeSpecifier.createIndexed(abyte1, abyte1, abyte1, abyte, i, i <= 8 ? 0 : 1);
   }

   static {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      spr_u2031_ = aint;
   }

   public static ImageTypeSpecifier spr_u2534__u201D__uFEFF__u2014_/* $VF was: spr┴”﻿— */() {
      return new ImageTypeSpecifier(new sprrufa(), new PixelInterleavedSampleModel(1, 1, 1, 4, 4, sprrufa.spr_u2031_));
   }

   public static ImageTypeSpecifier spr_u2519__u201D__uFEFF__u2014_/* $VF was: spr┙”﻿— */() {
      return new ImageTypeSpecifier(new sprtqfa(), new PixelInterleavedSampleModel(1, 1, 1, 4, 4, sprrufa.spr_u2031_));
   }

   public static ImageTypeSpecifier spr_u2021__u201D__uFEFF__u2014_/* $VF was: spr‡”﻿— */(int i, byte[] abyte, byte[] abyte1, byte[] abyte2) {
      if (i != 1 && i != 4 && i != 8) {
         throw new sprawja(
            new StringBuilder()
               .insert(
                  0,
                  spremo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "u/C\u0002R6C.\u0017 X4\u0017\u000fY\"R>R\"\u001a%X*X3Efg\bpf^+V!RfD.X3[\"\u0017$RfX(RfX \u0017n\u0006j\u0017r\u001bf\u000fo\u0017$B2\u0017!X2\u0017"
                  )
               )
               .append(i)
               .toString()
         );
      }

      int j = 1 << i;
      byte[] abyte3 = abyte;
      byte[] abyte4 = abyte1;
      byte[] abyte5 = abyte2;
      if (abyte3.length < j) {
         abyte3 = Arrays.copyOf(abyte3, j);
      }

      if (abyte4.length < j) {
         abyte4 = Arrays.copyOf(abyte4, j);
      }

      if (abyte5.length < j) {
         abyte5 = Arrays.copyOf(abyte5, j);
      }

      int k;
      if ((k = Math.max(Math.max(abyte3.length, abyte4.length), abyte5.length)) > j) {
         switch (k) {
            case 2:

               int arg0xxxx = 1;
               return ImageTypeSpecifier.createIndexed(abyte3, abyte4, abyte5, null, arg0xxxx, 0);
            case 4:
               int arg0x = 2;
               return ImageTypeSpecifier.createIndexed(abyte3, abyte4, abyte5, null, arg0x, 0);
            case 16:
               int arg0xx = 4;
               return ImageTypeSpecifier.createIndexed(abyte3, abyte4, abyte5, null, arg0xx, 0);
            case 256:
               int arg0xxx = 8;
               return ImageTypeSpecifier.createIndexed(abyte3, abyte4, abyte5, null, arg0xxx, 0);
            default:
               byte[] abyte6 = new byte[j];
               boolean flag = true;
               abyte3 = abyte6;
               System.arraycopy(abyte, 0, abyte3, 0, j);
               abyte6 = new byte[j];
               flag = true;
               abyte4 = abyte6;
               System.arraycopy(abyte1, 0, abyte4, 0, j);
               abyte6 = new byte[j];
               flag = true;
               abyte5 = abyte6;
               System.arraycopy(abyte2, 0, abyte5, 0, j);
         }
      }

      return ImageTypeSpecifier.createIndexed(abyte3, abyte4, abyte5, null, i, 0);
   }

   public static ImageTypeSpecifier spr_u322B__u20E1__u201C__uFEFF__u2014_/* $VF was: spr㈫⃡“﻿— */(int i) {
      byte[] abyte = spr_u25A5__u201C__uFEFF__u2014_/* $VF was: spr▥“﻿— */(i);
      return ImageTypeSpecifier.createIndexed(abyte, abyte, abyte, null, i, i <= 8 ? 0 : 1);
   }

      public static javax.imageio.ImageTypeSpecifier spr_u21A0__u2021__uFEFF__u2014_(com.spire.presentation.packages.sprbfea arg0, com.spire.presentation.packages.sprbfea arg1) {
      javax.imageio.ImageTypeSpecifier recoveredValue8 = new javax.imageio.ImageTypeSpecifier((java.awt.image.ColorModel)((new java.awt.image.ComponentColorModel((java.awt.color.ColorSpace)((new com.spire.presentation.packages.sprbvfa((com.spire.presentation.packages.sprbfea)(arg0), (com.spire.presentation.packages.sprbfea)(arg1)))), (boolean)(((0 & 1) != 0)), (boolean)(((0 & 1) != 0)), (int)(1), (int)(0)))), (java.awt.image.SampleModel)((new java.awt.image.PixelInterleavedSampleModel((int)(0), (int)(1), (int)(1), (int)(4), (int)(4), (int[])((com.spire.presentation.packages.sprhqfa.spr_u2031_))))));
      return (javax.imageio.ImageTypeSpecifier)(recoveredValue8);
   }


   public static ImageTypeSpecifier spr_u2585__u201D__uFEFF__u2014_/* $VF was: spr▅”﻿— */() {
      return new ImageTypeSpecifier(new ComponentColorModel(new spropfa(), false, false, 1, 0), new PixelInterleavedSampleModel(0, 1, 1, 4, 4, spr_u2031_));
   }

   public static byte[] spr_u25A5__u201C__uFEFF__u2014_/* $VF was: spr▥“﻿— */(int i) {
      int j;
      byte[] abyte1 = new byte[j = 1 << i];
      byte b0 = 1;
      byte[] abyte = abyte1;

      int k;
      for (int l = k = 0; l < j; l = k) {
         int i1 = k;
         b0 = (byte)(k * 255 / (j - 1));
         k++;
         abyte[i1] = b0;
      }

      return abyte;
   }
}
