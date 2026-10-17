package com.spire.presentation.packages;

import java.awt.color.ColorSpace;
import java.awt.image.ColorModel;
import java.awt.image.DataBufferUShort;
import java.awt.image.PixelInterleavedSampleModel;
import java.awt.image.Raster;
import java.awt.image.SampleModel;
import java.awt.image.WritableRaster;

public class spralfa extends ColorModel {
   public static final int spr_u201D_ = 3;
   public static final int[] spr_u2031_;

   public spralfa() {
      super(48, new int[]{16, 16, 16, 0}, ColorSpace.getInstance(1000), false, false, 1, 1);
   }

   @Override
   public int getAlpha(Object object) {
      return 255;
   }

   @Override
   public int getBlue(Object object) {
      return sprpdga.spr_u2019__u00A9__uFEFF__u2014_/* $VF was: spr’©﻿— */(((short[])object)[2] & 65535) & 0xFF;
   }

   @Override
   public int getBlue(int i) {
      return 0;
   }

   @Override
   public WritableRaster createCompatibleWritableRaster(int i, int j) {
      PixelInterleavedSampleModel pixelinterleavedsamplemodel = new PixelInterleavedSampleModel(1, i, j, 3, 3 * i, spr_u2031_);
      DataBufferUShort databufferushort = new DataBufferUShort(i * j * 3);
      return Raster.createWritableRaster(pixelinterleavedsamplemodel, databufferushort, null);
   }

   @Override
   public boolean isCompatibleSampleModel(SampleModel samplemodel) {
      return samplemodel instanceof PixelInterleavedSampleModel && samplemodel.getNumBands() == 3;
   }

   @Override
   public int getGreen(Object object) {
      return sprpdga.spr_u2019__u00A9__uFEFF__u2014_/* $VF was: spr’©﻿— */(((short[])object)[1] & 65535) & 0xFF;
   }

   @Override
   public int getRed(int i) {
      return 0;
   }

   @Override
   public int getRed(Object object) {
      return sprpdga.spr_u2019__u00A9__uFEFF__u2014_/* $VF was: spr’©﻿— */(((short[])object)[0] & 65535) & 0xFF;
   }

   @Override
   public int getAlpha(int i) {
      return 255;
   }

   static {
      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      spr_u2031_ = aint;
   }

   @Override
   public boolean isCompatibleRaster(Raster raster) {
      return true;
   }

   @Override
   public int getGreen(int i) {
      return 0;
   }

   @Override
   public Object getDataElements(int i, Object object) {
      Object object1 = null;
      int j;
      if (object == null) {
         short[] ashort = new short[3];
         boolean flag = true;
         object1 = ashort;
         j = i;
      } else {
         object1 = (short[])object;
         j = i;
      }

      byte b0 = (byte)(j >> 16 & 0xFF);
      byte b1 = (byte)(i >> 8 & 0xFF);
      byte b2 = (byte)(i & 0xFF);
      ((Object[])object1)[0] = this.spr_u246B__u2121_/* $VF was: spr⑫℡ */(b0);
      ((Object[])object1)[1] = this.spr_u246B__u2121_/* $VF was: spr⑫℡ */(b1);
      ((Object[])object1)[2] = this.spr_u246B__u2121_/* $VF was: spr⑫℡ */(b2);
      return object1;
   }

   private short spr_u246B__u2121_(byte arg0) {
      return (short)(sprpdga.spr_u215B__u00AC__uFEFF__u2014_((byte)arg0) & '\uffff');
   }
}
