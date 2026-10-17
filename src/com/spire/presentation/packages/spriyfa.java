package com.spire.presentation.packages;

import java.awt.CompositeContext;
import java.awt.Rectangle;
import java.awt.image.ColorModel;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;

public class spriyfa implements CompositeContext {
   private ColorModel spr_u203C_;
   public final sprwaga spr_u2031_;
   private ColorModel spr_u201D_;


   public spriyfa(sprwaga owner, ColorModel source, ColorModel destination, sprygga marker) {
      this(owner, source, destination);
   }

   private spriyfa(sprwaga owner, ColorModel source, ColorModel destination) {
      super();
      this.spr_u2031_ = owner;
      this.spr_u201D_ = source;
      this.spr_u203C_ = destination;
   }

   @Override
   public void dispose() {
   }

   @Override
   public void compose(Raster raster, Raster raster1, WritableRaster writableraster) {
      Rectangle rectangle = raster.getBounds().intersection(raster1.getBounds());
      Object object = this.spr_u201D_.getDataElements(0, null);
      Object object1 = this.spr_u203C_.getDataElements(0, null);
      int i = rectangle.x + rectangle.width;
      int j = rectangle.y + rectangle.height;
      int k = sprwaga.spr_u2582__u2046__uFEFF__u2014_/* $VF was: spr▂⁆﻿— */(this.spr_u2031_).spr_u00B6__uFEFF__u2014_ & 255;

      int l;
      int i1;
      for (int i4 = l = rectangle.x; i4 < i; i4 = ++l) {
         for (i4 = i1 = rectangle.y; i4 < j; i4 = i1) {
            int j1;
            int k1 = (j1 = this.spr_u201D_.getRGB(raster.getDataElements(l, i1, object))) >> 24 & 0xFF;
            int l1 = j1 >> 16 & 0xFF;
            int i2 = j1 >> 8 & 0xFF;
            int j2 = j1 >> 0 & 0xFF;
            int k2;
            int l2 = (k2 = this.spr_u203C_.getRGB(raster1.getDataElements(l, i1, object1))) >> 24 & 0xFF;
            int i3 = k2 >> 16 & 0xFF;
            int j3 = k2 >> 8 & 0xFF;
            int k3 = k2 >> 0 & 0xFF;
            if (sprwaga.spr_u2582__u2046__uFEFF__u2014_/* $VF was: spr▂⁆﻿— */(this.spr_u2031_).spr_u201D_ == 0) {
               i3 = this.spr_u2579__u2020__uFEFF__u2014_/* $VF was: spr╹†﻿— */(l1, i3, k);
               j3 = this.spr_u2579__u2020__uFEFF__u2014_/* $VF was: spr╹†﻿— */(i2, j3, k);
               k3 = this.spr_u2579__u2020__uFEFF__u2014_/* $VF was: spr╹†﻿— */(j2, k3, k);
               i4 = this.spr_u2579__u2020__uFEFF__u2014_/* $VF was: spr╹†﻿— */(k1, l2, k);
            } else {
               i3 = this.spr_u2242__u2046__uFEFF__u2014_/* $VF was: spr≂⁆﻿— */(l1, i3, k, k1);
               j3 = this.spr_u2242__u2046__uFEFF__u2014_/* $VF was: spr≂⁆﻿— */(i2, j3, k, k1);
               k3 = this.spr_u2242__u2046__uFEFF__u2014_/* $VF was: spr≂⁆﻿— */(j2, k3, k, k1);
               i4 = this.spr_u2242__u2046__uFEFF__u2014_/* $VF was: spr≂⁆﻿— */(k1, l2, k, k1);
            }

            int l3 = (i4 << 24) + (i3 << 16) + (j3 << 8) + (k3 << 0);
            writableraster.setDataElements(l, i1++, this.spr_u203C_.getDataElements(l3, object1));
         }
      }
   }

   private int spr_u2579__u2020__uFEFF__u2014_(int arg0, int arg1, int arg2) {
      return (int)((float)arg0 * ((float)arg2 / 255.0F) + (float)arg1 * (1.0F - (float)arg2 / 255.0F));
   }

   private int spr_u2242__u2046__uFEFF__u2014_(int arg0, int arg1, int arg2, int arg3) {
      return (int)((float)arg0 * ((float)arg2 / 255.0F) + (float)arg1 * (1.0F - (float)arg3 / 255.0F));
   }
}
