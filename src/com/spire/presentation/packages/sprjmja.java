package com.spire.presentation.packages;

import java.awt.CompositeContext;
import java.awt.Rectangle;
import java.awt.image.ColorModel;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;

public class sprjmja implements CompositeContext {
   private ColorModel spr_u203C_;
   public final sprdsja spr_u201D_;
   private ColorModel spr_u2031_;


   public sprjmja(sprdsja owner, ColorModel source, ColorModel destination, sprsqja marker) {
      this(owner, source, destination);
   }

   private sprjmja(sprdsja owner, ColorModel source, ColorModel destination) {
      super();
      this.spr_u201D_ = owner;
      this.spr_u203C_ = source;
      this.spr_u2031_ = destination;
   }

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
      for (int i4 = k = rectangle.x; i4 < i; i4 = ++k) {
         for (int l3 = l = rectangle.y; l3 < j; l3 = l) {
            int i1;
            int j1 = (i1 = this.spr_u203C_.getRGB(raster.getDataElements(k, l, object))) >> 24 & 0xFF;
            int k1 = i1 >> 16 & 0xFF;
            int l1 = i1 >> 8 & 0xFF;
            int i2 = i1 >> 0 & 0xFF;
            int j2;
            int k2 = (j2 = this.spr_u2031_.getRGB(raster1.getDataElements(k, l, object1))) >> 24 & 0xFF;
            int l2 = j2 >> 16 & 0xFF;
            int i3 = j2 >> 8 & 0xFF;
            int j3 = j2 >> 0 & 0xFF;
            if (sprdsja.spr_u258C__u2339__uFEFF__u2014_/* $VF was: spr▌⌹﻿— */(this.spr_u201D_)) {
               k2 = this.spr_u2520__u233A__uFEFF__u2014_/* $VF was: spr┠⌺﻿— */(j1, k2);
            }

            l2 = this.spr_u2520__u233A__uFEFF__u2014_/* $VF was: spr┠⌺﻿— */(k1, l2);
            i3 = this.spr_u2520__u233A__uFEFF__u2014_/* $VF was: spr┠⌺﻿— */(l1, i3);
            j3 = this.spr_u2520__u233A__uFEFF__u2014_/* $VF was: spr┠⌺﻿— */(i2, j3);
            int k3 = (k2 << 24) + (l2 << 16) + (i3 << 8) + (j3 << 0);
            writableraster.setDataElements(k, l++, this.spr_u2031_.getDataElements(k3, object1));
         }
      }
   }

   private int spr_u2520__u233A__uFEFF__u2014_(int arg0, int arg1) {
      return (int)((float)(arg0 * arg1) / 255.0F);
   }
}
