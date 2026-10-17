package com.spire.presentation.packages;

import java.awt.color.ColorSpace;
import java.awt.image.ColorModel;
import java.awt.image.Raster;

public class sprmqfa extends ColorModel {
   private static final byte spr_u2020_ = 1;
   private static final int spr_u2026_ = 255;
   private static final byte spr_u203C_ = 0;
   private static final int spr_u201D_ = 0;
   private static final int spr_u2031_ = 127;

   @Override
   public int getBlue(int i) {
      return this.spr_u00B6__u2121_/* $VF was: spr¶℡ */(i);
   }

   @Override
   public boolean isCompatibleRaster(Raster raster) {
      return true;
   }

   @Override
   public int getRed(int i) {
      return this.spr_u00B6__u2121_/* $VF was: spr¶℡ */(i);
   }

   @Override
   public Object getDataElements(int i, Object object) {
      Object object1 = null;
      byte[] abyte;
      if (object == null) {
         abyte = new byte[1];
         boolean flag = true;
         object1 = abyte;
      } else {
         abyte = (byte[])(object1 = (byte[])object);
      }

      abyte[0] = (byte)(this.spr_u2022__u2120_/* $VF was: spr•℠ */(i) > 127.0F ? 1 : 0);
      return object1;
   }

   @Override
   public int getGreen(Object object) {
      return this.spr_u2520__u201D__uFEFF__u2014_/* $VF was: spr┠”﻿— */(object);
   }

   @Override
   public int getRed(Object object) {
      return this.spr_u2520__u201D__uFEFF__u2014_/* $VF was: spr┠”﻿— */(object);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 ^ 5;
      int l1 = 4 << 3 ^ 4;
      int i2 = (2 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   @Override
   public int getGreen(int i) {
      return this.spr_u00B6__u2121_/* $VF was: spr¶℡ */(i);
   }

   @Override
   public int getAlpha(Object object) {
      return 255;
   }

   public sprmqfa() {
      super(1, new int[]{1, 1, 1, 1}, ColorSpace.getInstance(1000), false, false, 1, 0);
   }

   @Override
   public int getBlue(Object object) {
      return this.spr_u2520__u201D__uFEFF__u2014_/* $VF was: spr┠”﻿— */(object);
   }

   @Override
   public int getAlpha(int i) {
      return 255;
   }

   private int spr_u00B6__u2121_(int arg0) {
      return arg0 == 0 ? 0 : 255;
   }

   private int spr_u2520__u201D__uFEFF__u2014_(Object arg0) {
      byte[] var2 = (byte[])arg0;
      return this.spr_u00B6__u2121_(var2[0]);
   }

   private float spr_u2022__u2120_(int arg0) {
      int recoveredValue0 = (arg0 >> 16);
      int recoveredValue1 = (recoveredValue0 & 255);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (arg0 >> 8);
      int recoveredValue4 = (recoveredValue3 & 255);
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (arg0 & 255);
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = (recoveredValue2 + recoveredValue5);
      int recoveredValue9 = (recoveredValue8 + recoveredValue7);
      float recoveredValue10 = (float)(recoveredValue9);
      float recoveredValue11 = (recoveredValue10 / 3.0F);
      return (float)(recoveredValue11);
   }
}
