package com.spire.presentation.packages;

import java.awt.color.ColorSpace;
import java.awt.image.ColorModel;
import java.awt.image.DataBufferUShort;
import java.awt.image.PixelInterleavedSampleModel;
import java.awt.image.Raster;
import java.awt.image.SampleModel;
import java.awt.image.WritableRaster;

public class sprrufa extends ColorModel {
   public static final int spr_u201D_ = 4;
   public static final int[] spr_u2031_;

   @Override
   public int getAlpha(Object object) {
      short[] ashort = (short[])object;
      return this.spr_u2018__u2021__uFEFF__u2014_/* $VF was: spr‘‡﻿— */(ashort[3]);
   }

   @Override
   public int getGreen(Object object) {
      return sprpdga.spr_u2019__u00A9__uFEFF__u2014_/* $VF was: spr’©﻿— */(((short[])object)[1] & 65535) & 0xFF;
   }

   @Override
   public boolean isCompatibleRaster(Raster raster) {
      return true;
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

   @Override
   public int getRed(int i) {
      return 0;
   }

   @Override
   public int getBlue(Object object) {
      return sprpdga.spr_u2019__u00A9__uFEFF__u2014_/* $VF was: spr’©﻿— */(((short[])object)[2] & 65535) & 0xFF;
   }

   @Override
   public int getGreen(int i) {
      return 0;
   }

   @Override
   public boolean isCompatibleSampleModel(SampleModel samplemodel) {
      return samplemodel instanceof PixelInterleavedSampleModel && samplemodel.getNumBands() == 4;
   }

   @Override
   public int getRed(Object object) {
      return sprpdga.spr_u2019__u00A9__uFEFF__u2014_/* $VF was: spr’©﻿— */(((short[])object)[0] & 65535) & 0xFF;
   }

   public sprrufa(boolean i) {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 16;
      aint[1] = 16;
      aint[2] = 16;
      aint[3] = 16;
      super(64, aint, ColorSpace.getInstance(1000), true, (boolean)i, 1, 1);
   }

   @Override
   public WritableRaster createCompatibleWritableRaster(int i, int j) {
      PixelInterleavedSampleModel pixelinterleavedsamplemodel = new PixelInterleavedSampleModel(1, i, j, 4, 4 * i, spr_u2031_);
      DataBufferUShort databufferushort = new DataBufferUShort(i * j * 4);
      return Raster.createWritableRaster(pixelinterleavedsamplemodel, databufferushort, null);
   }

   public sprrufa() {
      this(false);
   }

   @Override
   public WritableRaster getAlphaRaster(WritableRaster writableraster) {
      int i = writableraster.getMinX();
      int j = writableraster.getMinY();
      int[] aint1 = new int[1];
      boolean flag = true;
      int[] aint = aint1;
      aint[0] = writableraster.getNumBands() - 1;
      return writableraster.createWritableChild(i, j, writableraster.getWidth(), writableraster.getHeight(), i, j, aint);
   }

   @Override
   public int getAlpha(int i) {
      return 255;
   }

   @Override
   public Object getDataElements(int i, Object object) {
      Object object1 = null;
      int j;
      if (object == null) {
         short[] ashort = new short[4];
         boolean flag = true;
         object1 = ashort;
         j = i;
      } else {
         object1 = (short[])object;
         j = i;
      }

      byte b0 = (byte)(j >> 24 & 0xFF);
      byte b1 = (byte)(i >> 16 & 0xFF);
      byte b2 = (byte)(i >> 8 & 0xFF);
      byte b3 = (byte)(i & 0xFF);
      ((Object[])object1)[0] = this.spr_u2026__u2021__uFEFF__u2014_/* $VF was: spr…‡﻿— */(b1);
      ((Object[])object1)[1] = this.spr_u2026__u2021__uFEFF__u2014_/* $VF was: spr…‡﻿— */(b2);
      ((Object[])object1)[2] = this.spr_u2026__u2021__uFEFF__u2014_/* $VF was: spr…‡﻿— */(b3);
      ((Object[])object1)[3] = this.spr_u2512__u201D__uFEFF__u2014_/* $VF was: spr┒”﻿— */(b0);
      return object1;
   }

   @Override
   public int getBlue(int i) {
      return 0;
   }

   private short spr_u2026__u2021__uFEFF__u2014_(byte arg0) {
      return (short)(sprpdga.spr_u215B__u00AC__uFEFF__u2014_((byte)arg0) & '\uffff');
   }

   private short spr_u2512__u201D__uFEFF__u2014_(byte arg0) {
      int recoveredValue0 = (arg0 & 255);
      int recoveredValue1 = (recoveredValue0 << 5);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (recoveredValue1 / 255);
      int recoveredValue4 = (recoveredValue3 & 255);
      int recoveredValue5 = (recoveredValue4 << 8);
      int recoveredValue6 = (recoveredValue2 % 255);
      int recoveredValue7 = (recoveredValue6 & 255);
      int recoveredValue8 = (recoveredValue5 | recoveredValue7);
      short recoveredValue9 = (short)(recoveredValue8);
      return (short)(recoveredValue9);
   }

   private int spr_u2018__u2021__uFEFF__u2014_(short arg0) {
      int recoveredValue0 = (arg0 >> 8);
      int recoveredValue1 = (recoveredValue0 & 255);
      byte recoveredValue2 = (byte)(recoveredValue1);
      int recoveredValue3 = (arg0 & 255);
      byte recoveredValue4 = (byte)(recoveredValue3);
      int recoveredValue5 = this.spr_u2122__u201C__uFEFF__u2014_((byte)(recoveredValue2), (byte)(recoveredValue4));
      return (int)(recoveredValue5);
   }

   private int spr_u2122__u201C__uFEFF__u2014_(byte arg0, byte arg1) {
      int recoveredValue0 = (arg0 & 255);
      int recoveredValue1 = (recoveredValue0 * 255);
      int recoveredValue2 = (arg1 & 255);
      int recoveredValue3 = (recoveredValue1 + recoveredValue2);
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 0;
      int recoveredValue6 = (recoveredValue4 >> 5);
      if (recoveredValue6 <= 255) {
         int recoveredValue7 = (recoveredValue4 >> 5);
         int recoveredValue8 = (recoveredValue7 & 255);
         int recoveredValue9 = recoveredValue8;
         return (int)(recoveredValue8);
      } else {
         byte recoveredValue10 = com.spire.presentation.packages.sprpdga.spr_u2019__u00A9__uFEFF__u2014_((int)(recoveredValue4));
         int recoveredValue11 = (recoveredValue10 & 255);
         int recoveredValue12 = recoveredValue11;
         return (int)(recoveredValue11);
      }
   }
}
