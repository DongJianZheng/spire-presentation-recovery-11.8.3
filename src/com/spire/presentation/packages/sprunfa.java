package com.spire.presentation.packages;

import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;

public class sprunfa {
   private sprflfa spr_u201D_;
   private AffineTransformOp spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 2 << 1;
      int l1 = 5 << 4 ^ 2 ^ 5;
      int i2 = (3 ^ 5) << 3 ^ 4;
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

   public sprunfa(AffineTransform affinetransform, RenderingHints renderinghints) {
      this.spr_u2031_ = new AffineTransformOp(affinetransform, renderinghints);
      this.spr_u201D_ = new sprflfa(affinetransform, renderinghints);
   }

   public BufferedImage spr_u2504__u201D__uFEFF__u2014_/* $VF was: spr┄”﻿— */(BufferedImage bufferedimage, BufferedImage bufferedimage1) {
      if (this.spr_u25A4__u201D__uFEFF__u2014_/* $VF was: spr▤”﻿— */(bufferedimage)) {
         return this.spr_u201D_.filter(bufferedimage, bufferedimage1);
      }

      try {
         return this.spr_u2031_.filter(bufferedimage, bufferedimage1);
      } catch (Throwable throwable) {
         return this.spr_u201D_.filter(bufferedimage, bufferedimage1);
      }
   }

   public sprunfa(AffineTransform affinetransform, int i) {
      this.spr_u2031_ = new AffineTransformOp(affinetransform, i);
      this.spr_u201D_ = new sprflfa(affinetransform, i);
   }

   public WritableRaster spr_u25CF__u201D__uFEFF__u2014_/* $VF was: spr●”﻿— */(Raster raster, WritableRaster writableraster) {
      try {
         return this.spr_u2031_.filter(raster, writableraster);
      } catch (Throwable throwable) {
         return this.spr_u201D_.filter(raster, writableraster);
      }
   }

   private boolean spr_u25A4__u201D__uFEFF__u2014_(java.awt.image.BufferedImage arg0) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprdvfa.spr_u25A4__u201D__uFEFF__u2014_((java.awt.image.BufferedImage)(arg0));
      return recoveredValue0;
   }
}
