package com.spire.presentation.packages;

import java.awt.CompositeContext;
import java.awt.Rectangle;
import java.awt.image.ColorModel;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;

public class sprfnja implements CompositeContext {
   private ColorModel spr_u203C_;
   private ColorModel spr_u2031_;

   @Override
   public void dispose() {
   }

   @Override
   public void compose(Raster raster, Raster raster1, WritableRaster writableraster) {
      Rectangle rectangle = raster.getBounds().intersection(raster1.getBounds());
      Object object = this.spr_u203C_.getDataElements(0, null);
      Object object1 = this.spr_u2031_.getDataElements(0, null);
      int i = rectangle.x + rectangle.width;
      int j = rectangle.y + rectangle.height;

      int k;
      int l;
      for (int k1 = k = rectangle.x; k1 < i; k1 = ++k) {
         for (int j1 = l = rectangle.y; j1 < j; j1 = l) {
            int i1 = this.spr_u251D__u233E__uFEFF__u2014_/* $VF was: spr┝⌾﻿— */(this.spr_u203C_.getRGB(raster.getDataElements(k, l, object)));
            writableraster.setDataElements(k, l++, this.spr_u2031_.getDataElements(i1, object1));
         }
      }
   }

   public final com.spire.presentation.packages.sprzrja spr_u201D_;
   public sprfnja(com.spire.presentation.packages.sprzrja arg0, java.awt.image.ColorModel arg1, java.awt.image.ColorModel arg2, com.spire.presentation.packages.sprasja arg3) {
      this((com.spire.presentation.packages.sprzrja)(arg0), (java.awt.image.ColorModel)(arg1), (java.awt.image.ColorModel)(arg2));
   }

   private sprfnja(com.spire.presentation.packages.sprzrja arg0, java.awt.image.ColorModel arg1, java.awt.image.ColorModel arg2) {
      this.spr_u201D_ = arg0;
      super();
      this.spr_u203C_ = arg1;
      this.spr_u2031_ = arg2;
   }

   private int spr_u251D__u233E__uFEFF__u2014_(int arg0) {
      int recoveredValue0 = arg0;
      com.spire.presentation.packages.sprzrja recoveredValue1 = this.spr_u201D_;
      java.util.Hashtable recoveredValue2 = com.spire.presentation.packages.sprzrja.spr_u2530__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprzrja)(recoveredValue1));
      java.lang.Integer recoveredValue3 = java.lang.Integer.valueOf((int)(arg0));
      boolean recoveredValue4 = ((java.util.Hashtable)(recoveredValue2)).containsKey((java.lang.Object)(recoveredValue3));
      if ((recoveredValue4 ? 1 : 0) == 0) {
         return (int)(recoveredValue0);
      } else {
         com.spire.presentation.packages.sprzrja recoveredValue5 = this.spr_u201D_;
         java.util.Hashtable recoveredValue6 = com.spire.presentation.packages.sprzrja.spr_u2530__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprzrja)(recoveredValue5));
         java.lang.Integer recoveredValue7 = java.lang.Integer.valueOf((int)(arg0));
         java.lang.Object recoveredValue8 = ((java.util.Hashtable)(recoveredValue6)).get((java.lang.Object)(recoveredValue7));
         java.lang.Integer recoveredValue9 = (java.lang.Integer)(recoveredValue8);
         int recoveredValue10 = ((java.lang.Integer)(recoveredValue9)).intValue();
         int recoveredValue11 = recoveredValue10;
         return (int)(recoveredValue11);
      }
   }
}
